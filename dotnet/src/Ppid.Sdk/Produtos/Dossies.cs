using System.Collections;
using System.Globalization;
using System.Numerics;
using System.Text.Json;
using Microsoft.Kiota.Abstractions.Serialization;
using Ppid.Sdk.Gerado;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using static Ppid.Sdk.Produtos.Comum;

namespace Ppid.Sdk.Produtos;

/// <summary>Parâmetros de <see cref="Dossies.CriarAsync"/>.</summary>
public sealed class CriarDossieParametros
{
    /// <summary>Id do produto de dossiê (<c>prd_…</c>).</summary>
    public required string ProdutoId { get; init; }

    /// <summary>
    /// Entradas do dossiê. Aceita texto, números (<c>decimal</c> e <c>long</c> sem perda), booleanos, nulo, listas,
    /// dicionários aninhados e <see cref="JsonElement"/>.
    /// </summary>
    public required IDictionary<string, object?> Entradas { get; init; }

    /// <summary>Chave de idempotência; ausente, o SDK gera uma.</summary>
    public string? ChaveIdempotencia { get; init; }

    /// <summary>Só sandbox (<c>X-Sandbox-Scenario</c>), ex.: <c>completo</c>.</summary>
    public string? CenarioSandbox { get; init; }

    /// <inheritdoc />
    public override string ToString() => "CriarDossieParametros";
}

/// <summary>O dossiê assentado e o resultado lido em seguida.</summary>
public sealed class DossieEResultado
{
    /// <summary>Dossiê com <c>outcome</c> definido.</summary>
    public DossierDto Dossie { get; }

    /// <summary>Resultado de <c>GET /v1/dossie-resultados/{id}</c>.</summary>
    public DossierResultDto Resultado { get; }

    /// <summary>Cria o par.</summary>
    public DossieEResultado(DossierDto dossie, DossierResultDto resultado)
    {
        Dossie = dossie;
        Resultado = resultado;
    }

    /// <inheritdoc />
    public override string ToString() => "DossieEResultado";
}

/// <summary>Dossiês: cria, consulta, espera o assentamento, lê o resultado e cancela. Seguro para várias threads.</summary>
public sealed class Dossies
{
    /// <summary>Prazo padrão do <c>AguardarAsync</c>.</summary>
    public static readonly TimeSpan PrazoPadrao = TimeSpan.FromSeconds(150);

    private readonly PpidApi _api;
    private readonly NucleoInterno _interno;

    internal Dossies(PpidApi api, NucleoInterno interno)
    {
        _api = api;
        _interno = interno;
    }

    /// <summary>Cria o dossiê (com <c>Idempotency-Key</c> automática, se não for informada).</summary>
    public async Task<DossierDto> CriarAsync(CriarDossieParametros parametros, CancellationToken ct = default)
    {
        ArgumentNullException.ThrowIfNull(parametros);
        var entradas = new AdmitDossierDto_inputs();
        var adicionais = new Dictionary<string, object>();
        foreach (var (nome, valor) in parametros.Entradas)
        {
            adicionais[nome] = ParaUntyped(valor);
        }
        entradas.AdditionalData = adicionais;
        var corpo = new AdmitDossierDto { ProductId = parametros.ProdutoId, Inputs = entradas };
        return Exigir(await _api.V1.Dossies.PostAsync(corpo,
            cfg => CabecalhosCriacao(cfg.Headers, parametros.ChaveIdempotencia, parametros.CenarioSandbox), ct)
            .ConfigureAwait(false), "a criação do dossiê");
    }

    /// <summary>Converte o valor para a árvore que o Kiota serializa sem perder precisão.</summary>
    internal static UntypedNode ParaUntyped(object? valor)
    {
        switch (valor)
        {
            case null:
                return new UntypedNull();
            case UntypedNode no:
                return no;
            case string s:
                return new UntypedString(s);
            case char c:
                return new UntypedString(c.ToString());
            case bool b:
                return new UntypedBoolean(b);
            case sbyte or byte or short or ushort or int:
                return new UntypedInteger(Convert.ToInt32(valor, CultureInfo.InvariantCulture));
            case uint ui:
                return new UntypedLong(ui);
            case long l:
                return new UntypedLong(l);
            case ulong ul:
                return ul <= long.MaxValue ? new UntypedLong((long)ul) : new UntypedString(ul.ToString(CultureInfo.InvariantCulture));
            case BigInteger bi:
                return bi >= long.MinValue && bi <= long.MaxValue
                    ? new UntypedLong((long)bi)
                    : new UntypedString(bi.ToString(CultureInfo.InvariantCulture));
            case decimal d:
                return new UntypedDecimal(d);
            case double dd:
                return new UntypedDouble(dd);
            case float f:
                return new UntypedFloat(f);
            case byte[] bytes:
                return new UntypedString(Convert.ToBase64String(bytes));
            case DateTimeOffset dto:
                return new UntypedString(dto.ToString("O", CultureInfo.InvariantCulture));
            case DateTime dt:
                return new UntypedString(dt.ToString("O", CultureInfo.InvariantCulture));
            case DateOnly date:
                return new UntypedString(date.ToString("yyyy-MM-dd", CultureInfo.InvariantCulture));
            case JsonElement json:
                return DeJson(json);
            case IDictionary mapa:
            {
                var filhos = new Dictionary<string, UntypedNode>();
                foreach (DictionaryEntry e in mapa)
                {
                    filhos[Convert.ToString(e.Key, CultureInfo.InvariantCulture) ?? ""] = ParaUntyped(e.Value);
                }
                return new UntypedObject(filhos);
            }
            case IEnumerable itens:
            {
                var filhos = new List<UntypedNode>();
                foreach (var item in itens)
                {
                    filhos.Add(ParaUntyped(item));
                }
                return new UntypedArray(filhos);
            }
            case IFormattable f:
                return new UntypedString(f.ToString(null, CultureInfo.InvariantCulture));
            default:
                return new UntypedString(valor.ToString() ?? "");
        }
    }

    private static UntypedNode DeJson(JsonElement e)
    {
        switch (e.ValueKind)
        {
            case JsonValueKind.Object:
            {
                var filhos = new Dictionary<string, UntypedNode>();
                foreach (var p in e.EnumerateObject())
                {
                    filhos[p.Name] = DeJson(p.Value);
                }
                return new UntypedObject(filhos);
            }
            case JsonValueKind.Array:
                return new UntypedArray(e.EnumerateArray().Select(DeJson).ToList());
            case JsonValueKind.String:
                return new UntypedString(e.GetString() ?? "");
            case JsonValueKind.Number:
                if (e.TryGetInt64(out var l))
                {
                    return new UntypedLong(l);
                }
                return e.TryGetDecimal(out var d) ? new UntypedDecimal(d) : new UntypedDouble(e.GetDouble());
            case JsonValueKind.True:
                return new UntypedBoolean(true);
            case JsonValueKind.False:
                return new UntypedBoolean(false);
            default:
                return new UntypedNull();
        }
    }

    /// <summary>Lê o dossiê (<c>GET /v1/dossies/{id}</c>).</summary>
    public async Task<DossierDto> ObterAsync(string id, CancellationToken ct = default) =>
        Exigir(await _api.V1.Dossies[id].GetAsync(cancellationToken: ct).ConfigureAwait(false), "a leitura do dossiê");

    /// <summary>
    /// Espera o dossiê assentar (<c>outcome</c> ou <c>settledAt</c> presente). Prazo padrão 150 s; esgotado ⇒
    /// <see cref="PpidTempoEsgotado"/> com o id. O <paramref name="ct"/> interrompe a espera e a leitura em voo.
    /// </summary>
    public Task<DossierDto> AguardarAsync(string id, OpcoesAguardar? opcoes = null, CancellationToken ct = default) =>
        Aguardar.Executar<DossierDto>(
            (inspecao, token) => _api.V1.Dossies[id].GetAsync(cfg => cfg.Options.Add(inspecao), token),
            // settledAt cobre um outcome novo no servidor que o enum gerado não conhece (viria nulo).
            dossie => dossie.Outcome is not null || dossie.SettledAt is not null,
            opcoes?.Prazo ?? PrazoPadrao, id, _interno.Relogio, "o dossiê", ct);

    /// <summary>Lê o resultado (<c>GET /v1/dossie-resultados/{id}</c>).</summary>
    public async Task<DossierResultDto> ResultadoAsync(string id, CancellationToken ct = default) =>
        Exigir(await _api.V1.DossieResultados[id].GetAsync(cancellationToken: ct).ConfigureAwait(false), "o resultado do dossiê");

    /// <summary>Cria, espera assentar e lê o resultado.</summary>
    public async Task<DossieEResultado> CriarEAguardarResultadoAsync(CriarDossieParametros parametros,
        OpcoesAguardar? opcoes = null, CancellationToken ct = default)
    {
        var criado = await CriarAsync(parametros, ct).ConfigureAwait(false);
        var id = ExigirId(criado.Id, "a criação do dossiê");
        var dossie = await AguardarAsync(id, opcoes, ct).ConfigureAwait(false);
        var resultado = await ResultadoAsync(id, ct).ConfigureAwait(false);
        return new DossieEResultado(dossie, resultado);
    }

    /// <summary>Cancela o dossiê (repetição segura).</summary>
    public async Task<DossierDto> CancelarAsync(string id, CancellationToken ct = default) =>
        Exigir(await _api.V1.Dossies[id].Cancel.PostAsync(cancellationToken: ct).ConfigureAwait(false), "o cancelamento do dossiê");

    /// <inheritdoc />
    public override string ToString() => "Dossies";
}
