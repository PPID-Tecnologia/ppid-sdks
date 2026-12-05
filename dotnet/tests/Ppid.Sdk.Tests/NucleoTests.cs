using System.Diagnostics;
using System.Text;
using System.Text.Json;
using System.Text.RegularExpressions;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using Xunit;
using static Ppid.Sdk.Tests.Ensaio;

namespace Ppid.Sdk.Tests;

/// <summary>Matriz de comportamento do núcleo (C01–C12, C07b, C11b, C18, C20), contra um servidor HTTP de verdade.</summary>
public sealed class NucleoTests : IAsyncLifetime
{
    private readonly List<Ensaio> _abertos = new();
    private readonly List<PpidClient> _clientes = new();

    public Task InitializeAsync() => Task.CompletedTask;

    public async Task DisposeAsync()
    {
        foreach (var c in _clientes)
        {
            c.Dispose();
        }
        foreach (var e in _abertos)
        {
            await e.DisposeAsync();
        }
    }

    private static readonly Manipulador TokenPadrao = (_, n) => TokenOk(n + 1, 60);
    private static readonly Manipulador Lista = (_, _) => Json(200, "{\"itens\":[]}");

    /// <summary>Cenário: servidor com a rota de token embutida e um cliente apontado para ele.</summary>
    private sealed class Cenario
    {
        public Ensaio Srv { get; }
        public ChaveDeTeste Chave { get; } = GerarChave("sandbox");
        public PpidClient Cliente { get; }

        public Cenario(NucleoTests dono, Manipulador api, Manipulador token, Action<PpidClientOptions> ajustes)
        {
            Srv = new Ensaio((c, n) => c.Caminho == CaminhoToken ? token(c, n) : api(c, n));
            dono._abertos.Add(Srv);
            var opcoes = new PpidClientOptions { Chave = Chave.Chave, UrlBase = Srv.Url };
            ajustes(opcoes);
            Cliente = new PpidClient(opcoes);
            dono._clientes.Add(Cliente);
        }

        public int Trocas => Srv.DoCaminho("POST", CaminhoToken).Count;

        public List<Chamada> Dossies => Srv.DoCaminho("GET", "/v1/dossies");

        public Task Listar(CancellationToken ct = default) => Cliente.Api.V1.Dossies.GetAsync(cancellationToken: ct);
    }

    private Cenario Montar(Manipulador api) => new(this, api, TokenPadrao, _ => { });

    private Cenario Montar(Manipulador api, Action<PpidClientOptions> ajustes) => new(this, api, TokenPadrao, ajustes);

    private Cenario Montar(Manipulador api, Manipulador token, Action<PpidClientOptions> ajustes) => new(this, api, token, ajustes);

    /// <summary>Executa e devolve o <see cref="PpidError"/> lançado, sem desembrulhar nada: o erro tem de chegar direto.</summary>
    private static async Task<PpidError> Falha(Func<Task> acao)
    {
        var t = await Assert.ThrowsAnyAsync<Exception>(acao);
        return Assert.IsType<PpidError>(t);
    }

    // ---- C01–C05 ----

    [Fact]
    public async Task C01_TrocaChavePorTokenESegueComBearer()
    {
        var c = Montar(Lista);
        await c.Listar();
        var trocas = c.Srv.DoCaminho("POST", CaminhoToken);
        Assert.Single(trocas);
        var esperado = "Basic " + Convert.ToBase64String(Encoding.UTF8.GetBytes(c.Chave.ClientId + ":" + c.Chave.Chave));
        Assert.Equal(esperado, trocas[0].Cabecalho("Authorization"));
        Assert.Equal("grant_type=client_credentials", trocas[0].Corpo);
        Assert.Contains("application/x-www-form-urlencoded", trocas[0].Cabecalho("Content-Type"));
        Assert.Single(c.Dossies);
        Assert.Equal("Bearer tok-1", c.Dossies[0].Cabecalho("Authorization"));
    }

    [Fact]
    public async Task C02_DuasChamadasDentroDaValidadeFazemUmaTroca()
    {
        var c = Montar(Lista);
        await c.Listar();
        await c.Listar();
        Assert.Equal(1, c.Trocas);
    }

    [Fact]
    public async Task C03_TokenDe60sERenovadoQuandoFaltam9s()
    {
        var relogio = new RelogioFalso();
        var c = Montar(Lista, o => o.Relogio = relogio);
        await c.Listar();
        relogio.Avancar(49_000);
        await c.Listar();
        Assert.Equal(1, c.Trocas);
        relogio.Avancar(2_000); // 51 s no total
        await c.Listar();
        Assert.Equal(2, c.Trocas);
        Assert.Equal("Bearer tok-2", c.Dossies[2].Cabecalho("Authorization"));
    }

    [Fact]
    public async Task C04_UmaTrocaComChamadasConcorrentes()
    {
        var c = Montar(Lista, (_, n) => new Resposta
        {
            Corpo = $"{{\"access_token\":\"tok-{n + 1}\",\"token_type\":\"Bearer\",\"expires_in\":60}}",
            AtrasoMs = 150,
        }, _ => { });
        const int chamadas = 10;
        var largada = new TaskCompletionSource();
        var tarefas = Enumerable.Range(0, chamadas).Select(_ => Task.Run(async () =>
        {
            await largada.Task;
            await c.Listar();
        })).ToArray();
        largada.SetResult();
        await Task.WhenAll(tarefas).WaitAsync(TimeSpan.FromSeconds(20));
        Assert.Equal(1, c.Trocas);
        Assert.Equal(chamadas, c.Dossies.Count);
    }

    [Fact]
    public async Task C05_401InvalidaOTokenTrocaDeNovoERepeteUmaVez()
    {
        var c = Montar((ch, _) => ch.Cabecalho("Authorization") == "Bearer tok-1"
            ? Problema(401, "\"code\":\"UNAUTHORIZED\"")
            : Json(200, "{\"itens\":[]}"));
        await c.Listar();
        Assert.Equal(2, c.Trocas);
        Assert.Equal(new[] { "Bearer tok-1", "Bearer tok-2" }, c.Dossies.Select(x => x.Cabecalho("Authorization")));
    }

    [Fact]
    public async Task C05_Segundo401ViraPpidError401()
    {
        var c = Montar((_, _) => Problema(401, "\"code\":\"UNAUTHORIZED\""));
        var erro = await Falha(() => c.Listar());
        Assert.Equal(401, erro.Status);
        Assert.Equal(2, c.Trocas);
        Assert.Equal(2, c.Dossies.Count);
    }

    // ---- C06 ----

    [Fact]
    public async Task C06_TrocaCom401InvalidClientNaoRepete()
    {
        var c = Montar(Lista, (_, _) => Problema(401, "\"code\":\"invalid_client\""), _ => { });
        var erro = await Falha(() => c.Listar());
        Assert.Equal(401, erro.Status);
        Assert.Equal("invalid_client", erro.Code);
        Assert.Equal(1, c.Trocas);
        Assert.Empty(c.Dossies);
    }

    [Fact]
    public async Task C06_TrocaCom403EnvironmentNotAllowedNaoRepete()
    {
        var c = Montar(Lista, (_, _) => Problema(403, "\"code\":\"ENVIRONMENT_NOT_ALLOWED\""), _ => { });
        var erro = await Falha(() => c.Listar());
        Assert.Equal(403, erro.Status);
        Assert.Equal("ENVIRONMENT_NOT_ALLOWED", erro.Code);
        Assert.Equal(1, c.Trocas);
    }

    [Fact]
    public async Task C06_TrocaCom429SlowDownERetryAfter1EsperaAoMenos1sERepete()
    {
        var relogio = new RelogioFalso();
        var c = Montar(Lista,
            (_, n) => n == 0 ? Problema(429, "\"code\":\"slow_down\"").Com("Retry-After", "1") : TokenOk(n, 60),
            o => o.Relogio = relogio);
        await c.Listar();
        Assert.Equal(2, c.Trocas);
        Assert.True(relogio.Esperas.First() >= 1000);
    }

    // ---- C07 ----

    [Fact]
    public async Task C07_503ComRetryAfter1EsperaAoMenos1sDeVerdadeETemSucesso()
    {
        var c = Montar((_, n) => n == 0 ? Problema(503).Com("Retry-After", "1") : Json(200, "{\"itens\":[]}"));
        await c.Listar();
        var l = c.Dossies;
        Assert.Equal(2, l.Count);
        var dif = l[1].ChegouEm - l[0].ChegouEm;
        Assert.True(dif >= 950, $"esperou {dif}");
    }

    private async Task Repetido(int status, bool comRetryAfter)
    {
        var relogio = new RelogioFalso();
        var c = Montar((_, n) =>
        {
            if (n != 0)
            {
                return Json(200, "{\"itens\":[]}");
            }
            var r = Problema(status);
            return comRetryAfter ? r.Com("Retry-After", "1") : r;
        }, o => o.Relogio = relogio);
        await c.Listar();
        Assert.Equal(2, c.Dossies.Count);
        var espera = relogio.Esperas.First();
        if (comRetryAfter)
        {
            Assert.Equal(1000L, espera);
        }
        else
        {
            Assert.InRange(espera, 250, 500);
        }
    }

    [Fact]
    public Task C07_429ERepetidoComRetryAfter() => Repetido(429, true);

    [Fact]
    public Task C07_502ERepetidoComBackoff() => Repetido(502, false);

    [Fact]
    public Task C07_504ERepetidoComBackoff() => Repetido(504, false);

    [Fact]
    public async Task C07_ConexaoFechadaSemRespostaERepetida()
    {
        var relogio = new RelogioFalso();
        var c = Montar((_, n) => n == 0 ? Desconectar() : Json(200, "{\"itens\":[]}"), o => o.Relogio = relogio);
        await c.Listar();
        Assert.Equal(2, c.Dossies.Count);
        Assert.Single(relogio.Esperas);
    }

    [Fact]
    public async Task C07b_RetryAfterEmDataHttp2sAFrenteEsperaAteAData()
    {
        var relogio = new RelogioFalso();
        var data = DateTimeOffset.FromUnixTimeMilliseconds(relogio.Agora() + 2000)
            .ToString("ddd, dd MMM yyyy HH:mm:ss 'GMT'", System.Globalization.CultureInfo.InvariantCulture);
        var c = Montar((_, n) => n == 0 ? Problema(503).Com("Retry-After", data) : Json(200, "{\"itens\":[]}"),
            o => o.Relogio = relogio);
        await c.Listar();
        Assert.Equal(2000L, relogio.Esperas.First());
    }

    [Fact]
    public void C07b_SoAceitaDataEmImfFixdate()
    {
        var agora = DateTimeOffset.Parse("2026-12-02T12:00:00Z").ToUnixTimeMilliseconds();
        Assert.Equal(5000L, RetryAfter.Ler("Wed, 02 Dec 2026 12:00:05 GMT", agora));
        Assert.Null(RetryAfter.Ler("Wednesday, 02-Dec-26 12:00:05 GMT", agora));
        Assert.Null(RetryAfter.Ler("2026-12-02T12:00:05Z", agora));
        Assert.Null(RetryAfter.Ler("Wed Dec  2 12:00:05 2026", agora));
        Assert.Equal(3000L, RetryAfter.Ler("3", agora));
        Assert.Equal(60_000L, RetryAfter.Ler("3600", agora));
        Assert.Equal(0L, RetryAfter.Ler("Wed, 02 Dec 2026 11:59:00 GMT", agora));
        Assert.Null(RetryAfter.Ler(null, agora));
        Assert.Null(RetryAfter.Ler("", agora));
    }

    [Fact]
    public void C07_BackoffTemBase500Teto8sEJitterDe50a100PorCento()
    {
        Assert.Equal(250L, RetryAfter.BackoffMs(0, () => 0.0));
        Assert.Equal(500L, RetryAfter.BackoffMs(0, () => 1.0));
        Assert.Equal(8000L, RetryAfter.BackoffMs(10, () => 1.0));
        Assert.Equal(4000L, RetryAfter.BackoffMs(10, () => 0.0));
    }

    // ---- C08–C10 ----

    [Fact]
    public async Task C08_Quatro503ComOPadraoDe3RetentativasDaoPpidError503Apos4Tentativas()
    {
        var relogio = new RelogioFalso();
        var c = Montar((_, _) => Problema(503, "\"code\":\"SERVICE_UNAVAILABLE\""), o => o.Relogio = relogio);
        var erro = await Falha(() => c.Listar());
        Assert.Equal(503, erro.Status);
        Assert.Equal(4, c.Dossies.Count);
        Assert.Equal(3, relogio.Esperas.Count);
    }

    private static AdmitDossierDto NovoDossie() => new() { ProductId = "prd_1", Inputs = new AdmitDossierDto_inputs() };

    private static FacematchImagesDto Imagens() => new() { Documento = new byte[] { 1, 2, 3 } };

    [Fact]
    public async Task C09_PostDossiesSemChaveInformadaLevaIdempotencyKeyUuidV4IgualNasDuasTentativas()
    {
        var relogio = new RelogioFalso();
        var c = Montar((_, n) => n == 0 ? Problema(503) : Json(201, "{\"id\":\"dos_1\"}"), o => o.Relogio = relogio);
        var dossie = await c.Cliente.Api.V1.Dossies.PostAsync(NovoDossie());
        Assert.Equal("dos_1", dossie!.Id);
        var chamadas = c.Srv.DoCaminho("POST", "/v1/dossies");
        Assert.Equal(2, chamadas.Count);
        var chave = chamadas[0].Cabecalho("Idempotency-Key");
        Assert.NotNull(chave);
        Assert.Matches(new Regex("^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$"), chave);
        Assert.Equal(chave, chamadas[1].Cabecalho("Idempotency-Key"));
        // o corpo é reenviado por inteiro na segunda tentativa
        Assert.False(string.IsNullOrEmpty(chamadas[0].Corpo));
        Assert.Equal(chamadas[0].Corpo, chamadas[1].Corpo);
    }

    [Fact]
    public async Task C09_ChaveDeIdempotenciaInformadaERespeitada()
    {
        var c = Montar((_, _) => Json(201, "{\"id\":\"dos_1\"}"));
        await c.Cliente.Api.V1.Dossies.PostAsync(NovoDossie(), cfg => cfg.Headers.Add("Idempotency-Key", "minha-chave-1"));
        Assert.Equal("minha-chave-1", c.Srv.DoCaminho("POST", "/v1/dossies")[0].Cabecalho("Idempotency-Key"));
    }

    [Fact]
    public async Task C10_PostDeEnvioDeImagensRecebe503ENaoRepete()
    {
        var c = Montar((_, _) => Problema(503, "\"code\":\"SERVICE_UNAVAILABLE\""));
        var erro = await Falha(() => c.Cliente.Api.V1.Facematch["fcm_1"].Imagens.PostAsync(Imagens()));
        Assert.Equal(503, erro.Status);
        Assert.Single(c.Srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens"));
    }

    [Fact]
    public async Task C10_PostDeEnvioComConexaoFechadaNaoRepete()
    {
        var c = Montar((_, _) => Desconectar());
        var erro = await Falha(() => c.Cliente.Api.V1.Facematch["fcm_1"].Imagens.PostAsync(Imagens()));
        Assert.Equal("FALHA_DE_REDE", erro.Code);
        Assert.Single(c.Srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens"));
    }

    [Fact]
    public async Task C10_CorpoEmStreamSemTamanhoNuncaRepeteMesmoComIdempotencyKey()
    {
        var relogio = new RelogioFalso();
        var c = Montar((_, _) => Problema(503), o => o.Relogio = relogio);
        // fluxo que não se rebobina e não informa o tamanho: só pode ser enviado uma vez
        using var corpo = new StreamContent(new FluxoSoLeitura(Encoding.UTF8.GetBytes("{}")));
        corpo.Headers.ContentType = new("application/json");
        using var pedido = new HttpRequestMessage(HttpMethod.Post, c.Srv.Url + "/v1/dossies") { Content = corpo };
        pedido.Headers.Add("Idempotency-Key", "k-1");
        var erro = await Falha(() => c.Cliente.Interno.Http.SendAsync(pedido));
        Assert.Equal(503, erro.Status);
        Assert.Single(c.Srv.DoCaminho("POST", "/v1/dossies"));
        Assert.Empty(relogio.Esperas);
    }

    /// <summary>Fluxo de leitura sem posição nem tamanho (como um socket).</summary>
    // ---- Cliente HTTP substituível ----

    /// <summary>Handler de transporte do cliente: anota cada requisição e segue para a rede.</summary>
    private sealed class HandlerQueAnota : DelegatingHandler
    {
        public List<string> Vistos { get; } = new();
        public bool Descartado { get; private set; }

        public HandlerQueAnota() : base(new SocketsHttpHandler())
        {
        }

        protected override Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
        {
            var auth = request.Headers.Authorization;
            lock (Vistos)
            {
                Vistos.Add($"{request.Method} {request.RequestUri!.AbsolutePath} {(auth is null ? "-" : auth.Scheme == "Basic" ? "Basic" : auth.ToString())}");
            }
            return base.SendAsync(request, cancellationToken);
        }

        protected override void Dispose(bool disposing)
        {
            Descartado = true;
            base.Dispose(disposing);
        }
    }

    [Fact]
    public async Task ClienteHttp_HandlerInformadoEUsadoNaTrocaDeTokenENaChamadaAApiComACadeiaValendo()
    {
        using var meu = new HandlerQueAnota();
        var relogio = new RelogioFalso();
        var c = Montar((_, n) => n == 0 ? Problema(503).Com("Retry-After", "1") : Json(200, "{\"itens\":[]}"),
            o => { o.HandlerHttp = meu; o.Relogio = relogio; });
        await c.Listar();
        Assert.Equal(new[] { "POST /v1/oauth/token Basic", "GET /v1/dossies Bearer tok-1", "GET /v1/dossies Bearer tok-1" }, meu.Vistos);
        Assert.Equal(2, c.Dossies.Count);
        c.Cliente.Dispose();
        Assert.False(meu.Descartado);
    }

    private sealed class FluxoSoLeitura(byte[] dados) : Stream
    {
        private readonly MemoryStream _ms = new(dados);
        public override bool CanRead => true;
        public override bool CanSeek => false;
        public override bool CanWrite => false;
        public override long Length => throw new NotSupportedException();
        public override long Position { get => throw new NotSupportedException(); set => throw new NotSupportedException(); }
        public override void Flush() { }
        public override int Read(byte[] buffer, int offset, int count) => _ms.Read(buffer, offset, count);
        public override long Seek(long offset, SeekOrigin origin) => throw new NotSupportedException();
        public override void SetLength(long value) => throw new NotSupportedException();
        public override void Write(byte[] buffer, int offset, int count) => throw new NotSupportedException();
    }

    // ---- C11 ----

    [Fact]
    public async Task C11_ProblemJsonViraPpidErrorComTodosOsCamposESemChaveNemTokenNoTexto()
    {
        var c = Montar((_, _) => Problema(404,
                "\"code\":\"NOT_FOUND\",\"title\":\"Não encontrado\",\"detail\":\"O dossiê não existe.\","
                + "\"retryable\":false,\"correlationId\":\"cor_123\"")
            .Com("X-Teste", "1"));
        var erro = await Falha(() => c.Cliente.Api.V1.Dossies["dos_x"].GetAsync());
        Assert.Equal(404, erro.Status);
        Assert.Equal("NOT_FOUND", erro.Code);
        Assert.Equal("Não encontrado", erro.Title);
        Assert.Equal("O dossiê não existe.", erro.Detail);
        Assert.False(erro.Retryable);
        Assert.Equal("cor_123", erro.CorrelationId);
        var texto = erro.Message + " " + erro + " " + erro.StackTrace;
        Assert.DoesNotContain(c.Chave.Chave, texto);
        Assert.DoesNotContain(c.Chave.Segredo, texto);
        Assert.DoesNotContain("tok-1", texto);
    }

    [Fact]
    public async Task C11b_413ComPayloadTooLargeViraPpidError413SemRetentativa()
    {
        var c = Montar((_, _) => Problema(413, "\"code\":\"PAYLOAD_TOO_LARGE\",\"title\":\"Imagem grande demais\""));
        var erro = await Falha(() => c.Cliente.Api.V1.Facematch["fcm_1"].Imagens.PostAsync(Imagens()));
        Assert.Equal(413, erro.Status);
        Assert.Equal("PAYLOAD_TOO_LARGE", erro.Code);
        Assert.Single(c.Srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens"));
    }

    // ---- C12 ----

    [Fact]
    public void C12_ChaveMalformadaFalhaNaConstrucaoSemRedeESemAChaveNaMensagem()
    {
        var boa = GerarChave("sandbox").Chave;
        var ultimo = boa[^1..];
        var ruins = new[]
        {
            "abc",
            boa.Replace("sbx_key_", ""),
            boa[..^1], // CRC curto
            boa[..^1] + (ultimo == "0" ? "1" : "0"), // CRC errado
            boa.Replace("sbx_key_", "xyz_key_"),
            boa + "\n",
        };
        foreach (var ruim in ruins)
        {
            var erro = Assert.Throws<PpidError>(() => new PpidClient(new PpidClientOptions { Chave = ruim, UrlBase = "http://127.0.0.1:1" }));
            Assert.Equal("CHAVE_INVALIDA", erro.Code);
            Assert.DoesNotContain(ruim, erro.Message);
        }
        Assert.Throws<PpidError>(() => new PpidClient(new PpidClientOptions()));
    }

    [Fact]
    public void C12_ChaveValidaInformaOAmbiente()
    {
        using var sbx = new PpidClient(new PpidClientOptions { Chave = GerarChave("sandbox").Chave });
        using var prod = new PpidClient(new PpidClientOptions { Chave = GerarChave("producao").Chave });
        Assert.Equal("sandbox", sbx.Ambiente);
        Assert.Equal("producao", prod.Ambiente);
    }

    [Fact]
    public void C12_TimeoutZeroOuNegativoEMaxRetentativasNegativoSaoRejeitados()
    {
        var chave = GerarChave("sandbox").Chave;
        Assert.Throws<ArgumentOutOfRangeException>(() => new PpidClient(new PpidClientOptions { Chave = chave, Timeout = TimeSpan.Zero }));
        Assert.Throws<ArgumentOutOfRangeException>(() => new PpidClient(new PpidClientOptions { Chave = chave, Timeout = TimeSpan.FromSeconds(-1) }));
        Assert.Throws<ArgumentOutOfRangeException>(() => new PpidClient(new PpidClientOptions { Chave = chave, MaxRetentativas = -1 }));
    }

    // ---- C18 ----

    private sealed class LoggerDeTeste : IPpidLogger
    {
        public System.Collections.Concurrent.ConcurrentQueue<string> Linhas { get; } = new();

        public void Log(string nivel, string evento, IReadOnlyDictionary<string, object?>? dados) =>
            Linhas.Enqueue(nivel + " " + evento + " " + JsonSerializer.Serialize(dados));
    }

    [Fact]
    public async Task C18_OLoggerNuncaRecebeChaveSegredoAccessTokenNemUploadToken()
    {
        var logger = new LoggerDeTeste();
        var relogio = new RelogioFalso();
        var c = Montar((ch, n) =>
        {
            if (ch.Metodo == "POST" && ch.Caminho == "/v1/dossies")
            {
                return n == 0 ? Problema(503) : Json(201, "{\"id\":\"dos_1\"}");
            }
            if (ch.Caminho == "/v1/facematch")
            {
                return Json(201, "{\"id\":\"fcm_1\",\"uploadToken\":\"upl-super-secreto\"}");
            }
            if (ch.Caminho == "/v1/dossies/dos_x")
            {
                return Problema(404, "\"code\":\"NOT_FOUND\"");
            }
            return n == 0 ? Problema(401) : Problema(503);
        }, o =>
        {
            o.Relogio = relogio;
            o.Logger = logger;
        });
        await c.Cliente.Api.V1.Dossies.PostAsync(NovoDossie());
        await Falha(() => c.Cliente.Api.V1.Dossies["dos_x"].GetAsync());
        await Falha(() => c.Listar());
        var tudo = string.Join("\n", logger.Linhas);
        Assert.NotEmpty(logger.Linhas);
        Assert.Contains("http.retentativa", tudo);
        Assert.Contains("http.erro", tudo);
        Assert.Contains("token.trocado", tudo);
        foreach (var segredo in new[] { c.Chave.Chave, c.Chave.Segredo, "tok-", "upl-super-secreto", "Bearer", "Basic" })
        {
            Assert.DoesNotContain(segredo, tudo);
        }
    }

    [Fact]
    public async Task C18_ChaveETokenNaoAparecemNoToStringNemNaSerializacaoDoClienteEDosInternos()
    {
        var c = Montar(Lista);
        await c.Listar(); // deixa um token em cache
        var basic = Convert.ToBase64String(Encoding.UTF8.GetBytes(c.Chave.ClientId + ":" + c.Chave.Chave));
        var saidas = new List<string>
        {
            c.Cliente.ToString(),
            c.Cliente.Interno.ToString(),
            c.Cliente.Interno.ProvedorToken.ToString(),
            c.Cliente.Interno.Relogio.ToString()!,
            c.Cliente.Api.ToString()!,
            new PpidClientOptions { Chave = c.Chave.Chave }.ToString(),
            JsonSerializer.Serialize(c.Cliente),
            JsonSerializer.Serialize(new PpidClientOptions { Chave = c.Chave.Chave }),
            JsonSerializer.Serialize(c.Cliente.Interno),
            JsonSerializer.Serialize<object>(c.Cliente.Interno.ProvedorToken),
        };
        foreach (var saida in saidas)
        {
            Assert.DoesNotContain(c.Chave.Chave, saida);
            Assert.DoesNotContain(c.Chave.Segredo, saida);
            Assert.DoesNotContain("tok-1", saida);
            Assert.DoesNotContain(basic, saida);
        }
    }

    // ---- C20 ----

    [Fact]
    public async Task C20_ServidorQueAceitaENaoRespondeComTimeout200RepeteETerminaComPpidErrorDeTempoEmMenosDe4s()
    {
        var relogio = new RelogioFalso(); // as esperas do backoff não são o que se mede aqui
        // As tentativas são contadas no lado do cliente: com timeout de 200 ms, a última requisição pode ser
        // cancelada antes de o servidor de teste registrá-la (runner carregado), e a contagem no servidor oscila.
        using var contador = new ContadorDeEnvios("/v1/dossies");
        var c = Montar((_, _) => SemResposta(), o =>
        {
            o.Relogio = relogio;
            o.Timeout = TimeSpan.FromMilliseconds(200);
            o.HandlerHttp = contador;
        });
        var cronometro = Stopwatch.StartNew();
        var erro = await Falha(() => c.Listar());
        Assert.True(cronometro.ElapsedMilliseconds < 4000, $"demorou {cronometro.ElapsedMilliseconds} ms");
        Assert.Equal("TEMPO_ESGOTADO", erro.Code);
        Assert.Equal(0, erro.Status);
        Assert.True(erro.Retryable);
        Assert.NotNull(erro.InnerException);
        Assert.Equal(4, contador.Envios);
    }

    /// <summary>Transporte que conta os envios para um caminho antes de repassá-los à rede.</summary>
    private sealed class ContadorDeEnvios(string caminho) : DelegatingHandler(new SocketsHttpHandler())
    {
        private int _envios;

        public int Envios => Volatile.Read(ref _envios);

        protected override Task<HttpResponseMessage> SendAsync(HttpRequestMessage requisicao, CancellationToken ct)
        {
            if (requisicao.RequestUri?.AbsolutePath == caminho)
            {
                Interlocked.Increment(ref _envios);
            }
            return base.SendAsync(requisicao, ct);
        }
    }

    // ---- cancelamento e prazo por tentativa ----

    [Fact]
    public async Task Cancelamento_ChegaARequisicaoEmVooESaiComoOperationCanceled()
    {
        var c = Montar((_, _) => SemResposta());
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(300));
        var cronometro = Stopwatch.StartNew();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Listar(cts.Token));
        Assert.True(cronometro.ElapsedMilliseconds < 5000, $"demorou {cronometro.ElapsedMilliseconds} ms");
        Assert.Single(c.Dossies);
    }

    [Fact]
    public async Task Cancelamento_ChegaAEsperaDeBackoff()
    {
        // 503 com Retry-After de 60 s e relógio de verdade: só o cancelamento tira o chamador da espera
        var c = Montar((_, _) => Problema(503).Com("Retry-After", "60"));
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(400));
        var cronometro = Stopwatch.StartNew();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Listar(cts.Token));
        Assert.True(cronometro.ElapsedMilliseconds < 5000, $"demorou {cronometro.ElapsedMilliseconds} ms");
        Assert.Single(c.Dossies);
    }

    [Fact]
    public async Task Cancelamento_ChegaATrocaDeToken()
    {
        var c = Montar(Lista, (_, _) => SemResposta(), _ => { });
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(300));
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Listar(cts.Token));
    }

    [Fact]
    public async Task Prazo_ValeSoAteOsCabecalhosECorpoLentoNaoECortado()
    {
        var c = Montar((_, _) => new Resposta { Corpo = "PDF-LENTO", AtrasoCorpoMs = 700 }, o => o.Timeout = TimeSpan.FromMilliseconds(300));
        // chamada crua pelo cliente HTTP da cadeia, como as fachadas fazem com os PDFs
        using var resposta = await c.Cliente.Interno.Http.GetAsync(c.Srv.Url + "/v1/facematch/fcm_1/relatorio.pdf",
            HttpCompletionOption.ResponseHeadersRead);
        Assert.Equal("PDF-LENTO", await resposta.Content.ReadAsStringAsync());
    }

    [Fact]
    public async Task C04_LiderCanceladoNaoDerrubaOsSeguidores()
    {
        var c = Montar(Lista, (_, n) => n == 0
            ? new Resposta { Corpo = "{\"access_token\":\"tok-1\",\"expires_in\":60}", AtrasoMs = 400 }
            : TokenOk(n + 1, 60), _ => { });
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(100));
        var lider = c.Listar(cts.Token);
        await Task.Delay(30);
        var seguidor = c.Listar();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => lider);
        await seguidor.WaitAsync(TimeSpan.FromSeconds(10));
        Assert.Single(c.Dossies);
    }
}
