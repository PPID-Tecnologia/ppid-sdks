using System.Collections.Concurrent;
using Ppid.Sdk.Gerado;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using static Ppid.Sdk.Produtos.Comum;

namespace Ppid.Sdk.Produtos;

/// <summary>Sessão de liveness aberta: a pessoa abre <see cref="CaptureUrl"/> para fazer a captura. Não carrega o token de captura.</summary>
public sealed class SessaoLiveness
{
    /// <summary>Id da sessão.</summary>
    public string Id { get; }

    /// <summary>Endereço da página de captura.</summary>
    public string CaptureUrl { get; }

    /// <summary>Instante em que a sessão expira.</summary>
    public DateTimeOffset ExpiraEm { get; }

    /// <summary>Cria a sessão.</summary>
    public SessaoLiveness(string id, string captureUrl, DateTimeOffset expiraEm)
    {
        Id = id;
        CaptureUrl = captureUrl;
        ExpiraEm = expiraEm;
    }

    /// <inheritdoc />
    public override string ToString() => $"SessaoLiveness[id={Id}]";
}

/// <summary>Parâmetros de <see cref="Liveness.AbrirSessaoAsync"/>; todos opcionais.</summary>
public sealed class AbrirSessaoLivenessParametros
{
    /// <summary>Para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente).</summary>
    public string? ReturnUrl { get; init; }

    /// <summary>Estilo da página de captura criado no portal.</summary>
    public string? EstiloId { get; init; }

    /// <summary>Permite pular a etapa de cores.</summary>
    public bool? PermitirPularCores { get; init; }

    /// <summary>Chave de idempotência; ausente, o SDK gera uma.</summary>
    public string? ChaveIdempotencia { get; init; }

    /// <summary>Só sandbox (<c>X-Sandbox-Scenario</c>).</summary>
    public string? CenarioSandbox { get; init; }

    /// <inheritdoc />
    public override string ToString() => "AbrirSessaoLivenessParametros";
}

/// <summary>
/// Liveness ativa: o SDK abre a sessão e lê o resultado; a captura em si (token de captura) fica fora. Seguro para
/// várias threads.
/// </summary>
public sealed class Liveness
{
    /// <summary>Folga depois de <c>expiraEm</c> no prazo padrão do <c>AguardarAsync</c>.</summary>
    public static readonly TimeSpan FolgaExpiracao = TimeSpan.FromSeconds(30);

    /// <summary>Prazo padrão quando a sessão não foi aberta por este cliente (não se sabe quando expira).</summary>
    public static readonly TimeSpan PrazoSemExpiracao = TimeSpan.FromMinutes(10);

    private readonly PpidApi _api;
    private readonly NucleoInterno _interno;

    // id da sessão aberta por este cliente → expiraEm em ms; entradas vencidas saem a cada abertura.
    private readonly ConcurrentDictionary<string, long> _expiracoes = new();

    // Ids abertos por este cliente, para esperar a sessão chegar ao KYC logo depois da abertura.
    private readonly Propagacao.Recentes _recentes;

    internal Liveness(PpidApi api, NucleoInterno interno)
    {
        _api = api;
        _interno = interno;
        _recentes = new Propagacao.Recentes(interno.Relogio);
    }

    /// <summary>Abre a sessão e devolve só <c>Id</c>, <c>CaptureUrl</c> e <c>ExpiraEm</c> (o token de captura nunca sai do SDK).</summary>
    public async Task<SessaoLiveness> AbrirSessaoAsync(AbrirSessaoLivenessParametros? parametros = null, CancellationToken ct = default)
    {
        parametros ??= new AbrirSessaoLivenessParametros();
        var corpo = new OpenLivenessDto();
        if (parametros.ReturnUrl is not null)
        {
            corpo.ReturnUrl = parametros.ReturnUrl;
        }
        if (parametros.EstiloId is not null)
        {
            corpo.EstiloId = parametros.EstiloId;
        }
        if (parametros.PermitirPularCores is not null)
        {
            corpo.PermitirPularCores = parametros.PermitirPularCores;
        }
        var sessao = Exigir(await _api.V1.Liveness.Sessoes.PostAsync(corpo,
            cfg => CabecalhosCriacao(cfg.Headers, parametros.ChaveIdempotencia, parametros.CenarioSandbox), ct)
            .ConfigureAwait(false), "a abertura da sessão de liveness");
        var id = ExigirId(sessao.Id, "a abertura da sessão de liveness");
        var captureUrl = ExigirId(sessao.CaptureUrl, "a abertura da sessão de liveness");
        var expiraEm = sessao.ExpiraEm ?? throw new PpidError(0, "RESPOSTA_INVALIDA", "Resposta inválida",
            "A API não devolveu expiraEm na abertura da sessão de liveness.", false);
        var agora = _interno.Relogio.Agora();
        foreach (var (chave, ate) in _expiracoes)
        {
            if (ate + (long)FolgaExpiracao.TotalMilliseconds < agora)
            {
                _expiracoes.TryRemove(chave, out _);
            }
        }
        _expiracoes[id] = expiraEm.ToUnixTimeMilliseconds();
        _recentes.Registrar(id);
        return new SessaoLiveness(id, captureUrl, expiraEm);
    }

    /// <summary>
    /// Lê a sessão (<c>GET /v1/liveness/sessoes/{id}</c>). Logo depois da abertura por este cliente, espera até 15 s a
    /// sessão chegar ao KYC (404 é repetido).
    /// </summary>
    public async Task<LivenessResultDto> ObterAsync(string id, CancellationToken ct = default) =>
        Exigir(await Propagacao.Ler(() => _api.V1.Liveness.Sessoes[id].GetAsync(cancellationToken: ct), _recentes, id,
            _interno.Relogio, ct).ConfigureAwait(false), "a leitura da sessão de liveness");

    /// <summary>
    /// Espera um estado final (inclusive <c>expirada</c>, que volta na hora em que o servidor a marca). Prazo padrão:
    /// até <c>expiraEm</c> + 30 s (sessão aberta por este cliente) ou 10 min.
    /// </summary>
    public Task<LivenessResultDto> AguardarAsync(string id, OpcoesAguardar? opcoes = null, CancellationToken ct = default)
    {
        TimeSpan padrao;
        if (_expiracoes.TryGetValue(id, out var expiraEm))
        {
            padrao = TimeSpan.FromMilliseconds(Math.Max(0, expiraEm - _interno.Relogio.Agora())) + FolgaExpiracao;
        }
        else
        {
            padrao = PrazoSemExpiracao;
        }
        return Aguardar.Executar<LivenessResultDto>(
            (inspecao, token) => _api.V1.Liveness.Sessoes[id].GetAsync(cfg => cfg.Options.Add(inspecao), token),
            r => r.Estado is LivenessResultDto_estado.Aprovada or LivenessResultDto_estado.Reprovada
                or LivenessResultDto_estado.Inconclusiva or LivenessResultDto_estado.Expirada
                or LivenessResultDto_estado.Cancelada or LivenessResultDto_estado.Falha_tecnica,
            opcoes?.Prazo ?? padrao, id, _interno.Relogio, "a sessão de liveness", ct, () => _recentes.Limite(id));
    }

    /// <summary>Relatório em PDF, em stream (o prazo por tentativa vale só até os cabeçalhos). Quem chama descarta o stream.</summary>
    public Task<Stream> RelatorioPdfAsync(string id, CancellationToken ct = default) =>
        BaixarPdf(_interno, new[] { "v1", "liveness", "sessoes", id, "relatorio.pdf" }, ct);

    /// <inheritdoc />
    public override string ToString() => "Liveness";
}
