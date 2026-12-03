using System.Text.Json.Serialization;
using Microsoft.Kiota.Abstractions.Authentication;
using Microsoft.Kiota.Http.HttpClientLibrary;
using Microsoft.Kiota.Http.HttpClientLibrary.Middleware;
using Ppid.Sdk.Gerado;
using Ppid.Sdk.Nucleo;
using Ppid.Sdk.Produtos;

namespace Ppid.Sdk;

/// <summary>Opções do <see cref="PpidClient"/>.</summary>
public sealed class PpidClientOptions
{
    /// <summary>Chave de API (<c>sbx_key_…</c> ou <c>live_key_…</c>). Obrigatória.</summary>
    public string? Chave { internal get; set; }

    /// <summary>Padrão <c>https://ppid.api.br</c>.</summary>
    public string? UrlBase { get; set; }

    /// <summary>Tempo máximo de cada tentativa até os cabeçalhos da resposta. Padrão 30 s; zero ou negativo é rejeitado.</summary>
    public TimeSpan Timeout { get; set; } = TimeSpan.FromSeconds(30);

    /// <summary>Retentativas além da primeira tentativa. Padrão 3 (4 tentativas).</summary>
    public int MaxRetentativas { get; set; } = 3;

    /// <summary>Registro opcional de eventos; nunca recebe chave nem token.</summary>
    public IPpidLogger? Logger { get; set; }

    /// <summary>Relógio injetável (testes). Padrão: o relógio do sistema.</summary>
    public IRelogio? Relogio { get; set; }

    /// <summary>
    /// Handler HTTP de transporte (proxy com autenticação, CA própria, mTLS), usado na troca de token e nas chamadas
    /// à API. A cadeia do SDK (erro → idempotência → retentativa → token) e o <see cref="Timeout"/> ficam por cima
    /// dele. O <see cref="PpidClient"/> não o descarta: quem o criou continua dono. Padrão: o handler do Kiota.
    /// </summary>
    [JsonIgnore]
    public HttpMessageHandler? HandlerHttp { get; set; }

    /// <inheritdoc />
    public override string ToString() => "PpidClientOptions";
}

/// <summary>
/// Cliente da API da PPID: recebe só a chave; troca por token de 60 s, repete com segurança, põe
/// <c>Idempotency-Key</c> e devolve <see cref="PpidError"/> (a partir do <c>problem+json</c>) também nas chamadas
/// cruas por <see cref="Api"/>. Seguro para uso por várias threads.
///
/// Cadeia de handlers, de fora para dentro: erro → idempotência → retentativa → token → (padrões do Kiota, sem o
/// <c>RetryHandler</c>) → rede. O token fica dentro da retentativa, então cada tentativa reconfere a validade.
/// O cancelamento é o <see cref="CancellationToken"/> de cada chamada, que chega à requisição em voo e às esperas.
/// </summary>
public sealed class PpidClient : IDisposable
{
    /// <summary>URL base padrão.</summary>
    public const string UrlBasePadrao = "https://ppid.api.br";

    /// <summary><c>"sandbox"</c> ou <c>"producao"</c> (vem do prefixo da chave; só informativo).</summary>
    public string Ambiente { get; }

    /// <summary>Cliente Kiota gerado, já com token, idempotência e retentativa.</summary>
    [JsonIgnore]
    public PpidApi Api { get; }

    /// <summary>Dossiês: criar, esperar, ler o resultado e cancelar.</summary>
    [JsonIgnore]
    public Dossies Dossies { get; }

    /// <summary>FaceMatch: documento contra selfie.</summary>
    [JsonIgnore]
    public Facematch Facematch { get; }

    /// <summary>Liveness passiva: uma foto, um veredito.</summary>
    [JsonIgnore]
    public LivenessPassiva LivenessPassiva { get; }

    /// <summary>Liveness ativa: abre a sessão e lê o resultado.</summary>
    [JsonIgnore]
    public Liveness Liveness { get; }

    /// <summary>Uso interno das fachadas de produto; não faz parte da API estável.</summary>
    [JsonIgnore]
    internal NucleoInterno Interno { get; }

    /// <summary>Confere a chave (sem rede) e monta o cliente. Chave malformada ⇒ <see cref="PpidError"/> <c>CHAVE_INVALIDA</c>.</summary>
    public PpidClient(PpidClientOptions opcoes)
    {
        ArgumentNullException.ThrowIfNull(opcoes);
        var chave = Nucleo.Chave.Ler(opcoes.Chave);
        var urlBase = (opcoes.UrlBase ?? UrlBasePadrao).TrimEnd('/');
        var timeout = opcoes.Timeout;
        if (timeout <= TimeSpan.Zero)
        {
            throw new ArgumentOutOfRangeException(nameof(opcoes), "Timeout deve ser maior que zero.");
        }
        var maxRetentativas = opcoes.MaxRetentativas;
        if (maxRetentativas < 0)
        {
            throw new ArgumentOutOfRangeException(nameof(opcoes), "MaxRetentativas não pode ser negativo.");
        }
        var relogio = opcoes.Relogio ?? RelogioPadrao.Instancia;
        var logger = opcoes.Logger;

        var provedor = new ProvedorToken(urlBase, chave, opcoes.Chave!, relogio, logger, timeout, maxRetentativas,
            opcoes.HandlerHttp);

        var cadeia = new List<DelegatingHandler>
        {
            new ErroHandler(logger),
            new IdempotenciaHandler(),
            new RetentativaHandler(maxRetentativas, timeout, relogio, logger),
            new TokenHandler(provedor),
        };
        // Os padrões do Kiota (redirecionamento, User-Agent, inspeção de cabeçalhos etc.), menos o RetryHandler:
        // a retentativa é a nossa.
        foreach (var padrao in KiotaClientFactory.CreateDefaultHandlers())
        {
            if (padrao is RetryHandler)
            {
                padrao.Dispose();
                continue;
            }
            cadeia.Add(padrao);
        }
        // O prazo de cada tentativa é do RetentativaHandler; o HttpClient não tem prazo próprio (nem corta PDF em stream).
        // O handler informado entra embrulhado: descartar o cliente não o descarta.
        HttpMessageHandler transporte = opcoes.HandlerHttp is null
            ? KiotaClientFactory.GetDefaultHttpMessageHandler()
            : new SemDescartar(opcoes.HandlerHttp);
        var http = new HttpClient(
            KiotaClientFactory.ChainHandlersCollectionAndGetFirstLink(transporte, cadeia.ToArray())!,
            disposeHandler: true)
        {
            Timeout = System.Threading.Timeout.InfiniteTimeSpan,
        };

        var adaptador = new HttpClientRequestAdapter(new AnonymousAuthenticationProvider(), httpClient: http)
        {
            BaseUrl = urlBase,
        };

        Ambiente = chave.Ambiente;
        Api = new PpidApi(adaptador);
        Interno = new NucleoInterno(urlBase, timeout, maxRetentativas, relogio, logger, provedor, http);
        Dossies = new Dossies(Api, Interno);
        Facematch = new Facematch(Api, Interno);
        LivenessPassiva = new LivenessPassiva(Api, Interno);
        Liveness = new Liveness(Api, Interno);
    }

    /// <summary>Libera o <see cref="HttpClient"/> e o provedor de token.</summary>
    public void Dispose()
    {
        Interno.Http.Dispose();
        Interno.ProvedorToken.Dispose();
    }

    /// <inheritdoc />
    public override string ToString() => $"PpidClient[ambiente={Ambiente}]";
}

/// <summary>Repassa ao handler do cliente sem descartá-lo junto com a cadeia do SDK.</summary>
internal sealed class SemDescartar : DelegatingHandler
{
    public SemDescartar(HttpMessageHandler interno) : base(interno)
    {
    }

    protected override void Dispose(bool disposing)
    {
        // de propósito não chama base.Dispose: ela descartaria o handler interno, que é do cliente
    }
}
