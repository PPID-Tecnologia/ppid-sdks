using System.Collections.Concurrent;
using System.Diagnostics;
using System.Numerics;
using System.Reflection;
using System.Text;
using System.Text.Json;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using Ppid.Sdk.Produtos;
using Xunit;
using static Ppid.Sdk.Tests.Ensaio;

namespace Ppid.Sdk.Tests;

/// <summary>Matriz de comportamento das fachadas de produto (C13–C15, C17, C19), contra um servidor HTTP de verdade.</summary>
public sealed class ProdutosTests : IAsyncLifetime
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

    private sealed class Logs : IPpidLogger
    {
        public ConcurrentQueue<string> Linhas { get; } = new();

        public void Log(string nivel, string evento, IReadOnlyDictionary<string, object?>? dados) =>
            Linhas.Enqueue(nivel + " " + evento + " " + JsonSerializer.Serialize(dados));
    }

    private sealed class Cenario
    {
        public Ensaio Srv { get; }
        public ChaveDeTeste Chave { get; } = GerarChave("sandbox");
        public PpidClient Cliente { get; }
        public RelogioFalso Relogio { get; } = new();
        public Logs Logger { get; } = new();

        public Cenario(ProdutosTests dono, Manipulador api, bool relogioFalso, Action<PpidClientOptions>? ajustes)
        {
            Srv = new Ensaio((c, n) => c.Caminho == CaminhoToken ? TokenOk(n + 1, 60) : api(c, n));
            dono._abertos.Add(Srv);
            var opcoes = new PpidClientOptions { Chave = Chave.Chave, UrlBase = Srv.Url, Logger = Logger };
            if (relogioFalso)
            {
                opcoes.Relogio = Relogio;
            }
            ajustes?.Invoke(opcoes);
            Cliente = new PpidClient(opcoes);
            dono._clientes.Add(Cliente);
        }

        public List<Chamada> Do(string metodo, string caminho) => Srv.DoCaminho(metodo, caminho);

        public string Tudo() => string.Join("\n", Logger.Linhas);
    }

    private Cenario Montar(Manipulador api, bool relogioFalso = true, Action<PpidClientOptions>? ajustes = null) =>
        new(this, api, relogioFalso, ajustes);

    private static string Dos(string id, string state, string? outcome = null, bool assentado = false)
    {
        var extra = (outcome is null ? "" : $",\"outcome\":\"{outcome}\"") + (assentado ? ",\"settledAt\":\"2026-12-02T12:00:00Z\"" : "");
        return $"{{\"id\":\"{id}\",\"state\":\"{state}\"{extra}}}";
    }

    private static Resposta ComRetryAfter(Resposta r, string valor) => r.Com("Retry-After", valor);

    // 1x1 sintético (nunca rosto de pessoa real).
    private static readonly byte[] ImagemA = { 0xFF, 0xD8, 0xFF, 0xE0, 1, 2, 3, 4, 5 };
    private static readonly byte[] ImagemB = { 0x89, 0x50, 0x4E, 0x47, 9, 8, 7, 6 };

    // ---- C13: dossiê ----

    [Fact]
    public async Task C13_aguardar_respeita_retry_after_e_devolve_o_settled()
    {
        var c = Montar((q, n) => q.Caminho == "/v1/dossies/dos_1"
            ? n < 2 ? ComRetryAfter(Json(200, Dos("dos_1", "admitted")), "1") : Json(200, Dos("dos_1", "settled", "complete", true))
            : Json(404, "{}"));

        var dossie = await c.Cliente.Dossies.AguardarAsync("dos_1");

        Assert.Equal(DossierDto_outcome.Complete, dossie.Outcome);
        Assert.Equal(3, c.Do("GET", "/v1/dossies/dos_1").Count);
        Assert.Equal(new long[] { 1000, 1000 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task C13_sem_retry_after_espera_2_segundos()
    {
        var c = Montar((q, n) => Json(200, n < 1 ? Dos("dos_1", "dispatched") : Dos("dos_1", "settled", "complete", true)));

        await c.Cliente.Dossies.AguardarAsync("dos_1");

        Assert.Equal(new long[] { 2000 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task C13_prazo_menor_lanca_tempo_esgotado_com_o_id_e_faz_a_leitura_final()
    {
        var c = Montar((q, n) => Json(200, Dos("dos_9", "admitted")));

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() =>
            c.Cliente.Dossies.AguardarAsync("dos_9", new OpcoesAguardar { Prazo = TimeSpan.FromSeconds(3) }));

        Assert.Equal("dos_9", erro.OperacaoId);
        Assert.Equal(new long[] { 2000, 1000 }, c.Relogio.Esperas.ToArray());
        Assert.Equal(3, c.Do("GET", "/v1/dossies/dos_9").Count);
    }

    [Fact]
    public async Task C13_cancelamento_interrompe_a_espera_entre_leituras()
    {
        var c = Montar((q, n) => ComRetryAfter(Json(200, Dos("dos_1", "admitted")), "5"), relogioFalso: false);
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(300));
        var relogio = Stopwatch.StartNew();

        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Cliente.Dossies.AguardarAsync("dos_1", ct: cts.Token));

        Assert.True(relogio.ElapsedMilliseconds < 3000);
        Assert.Single(c.Do("GET", "/v1/dossies/dos_1"));
    }

    [Fact]
    public async Task C13_cancelamento_alcanca_a_leitura_em_voo()
    {
        var c = Montar((q, n) => SemResposta(), relogioFalso: false, ajustes: o => o.Timeout = TimeSpan.FromSeconds(30));
        using var cts = new CancellationTokenSource(TimeSpan.FromMilliseconds(300));
        var relogio = Stopwatch.StartNew();

        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Cliente.Dossies.AguardarAsync("dos_1", ct: cts.Token));

        Assert.True(relogio.ElapsedMilliseconds < 3000);
        Assert.Single(c.Do("GET", "/v1/dossies/dos_1"));
    }

    [Fact]
    public async Task C13_prazo_vence_com_a_leitura_em_voo_e_vira_tempo_esgotado()
    {
        var c = Montar((q, n) => SemResposta(), relogioFalso: false, ajustes: o => o.Timeout = TimeSpan.FromSeconds(30));
        var relogio = Stopwatch.StartNew();

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() =>
            c.Cliente.Dossies.AguardarAsync("dos_7", new OpcoesAguardar { Prazo = TimeSpan.FromMilliseconds(300) }));

        Assert.Equal("dos_7", erro.OperacaoId);
        Assert.True(relogio.ElapsedMilliseconds < 3000);
        Assert.Single(c.Do("GET", "/v1/dossies/dos_7"));
    }

    [Fact]
    public async Task C13_outcome_desconhecido_com_settledAt_conta_como_assentado()
    {
        var c = Montar((q, n) => Json(200, Dos("dos_1", "settled", "valor_novo", true)));

        var dossie = await c.Cliente.Dossies.AguardarAsync("dos_1");

        Assert.Null(dossie.Outcome);
        Assert.NotNull(dossie.SettledAt);
        Assert.Single(c.Do("GET", "/v1/dossies/dos_1"));
    }

    [Fact]
    public async Task C13_criar_e_aguardar_resultado_com_chave_automatica()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/dossies") => Json(201, Dos("dos_1", "admitted")),
            ("GET", "/v1/dossies/dos_1") => Json(200, Dos("dos_1", "settled", "complete", true)),
            ("GET", "/v1/dossie-resultados/dos_1") => Json(200, "{\"outcome\":\"complete\"}"),
            _ => Json(404, "{}"),
        });

        var r = await c.Cliente.Dossies.CriarEAguardarResultadoAsync(new CriarDossieParametros
        {
            ProdutoId = "prd_1",
            Entradas = new Dictionary<string, object?> { ["cpf"] = "12345678900" },
            CenarioSandbox = "completo",
        });

        Assert.Equal(DossierDto_outcome.Complete, r.Dossie.Outcome);
        Assert.Equal(DossierResultDto_outcome.Complete, r.Resultado.Outcome);
        var post = Assert.Single(c.Do("POST", "/v1/dossies"));
        Assert.True(Guid.TryParse(post.Cabecalho("Idempotency-Key"), out _));
        Assert.Equal("completo", post.Cabecalho("X-Sandbox-Scenario"));
    }

    [Fact]
    public async Task C13_chave_de_idempotencia_informada_e_respeitada()
    {
        var c = Montar((q, n) => Json(201, Dos("dos_1", "admitted")));

        await c.Cliente.Dossies.CriarAsync(new CriarDossieParametros
        {
            ProdutoId = "prd_1",
            Entradas = new Dictionary<string, object?>(),
            ChaveIdempotencia = "minha-chave-1",
        });

        Assert.Equal("minha-chave-1", Assert.Single(c.Do("POST", "/v1/dossies")).Cabecalho("Idempotency-Key"));
    }

    [Fact]
    public async Task C13_entradas_de_todos_os_tipos_sao_serializadas_sem_perda()
    {
        var c = Montar((q, n) => Json(201, Dos("dos_1", "admitted")));
        var entradas = new Dictionary<string, object?>
        {
            ["texto"] = "ação — ✓",
            ["inteiro"] = 42,
            ["longo"] = long.MaxValue,
            ["negativo"] = long.MinValue,
            ["decimal"] = 12345678901234567.8901234567m,
            ["duplo"] = 1.5,
            ["verdadeiro"] = true,
            ["falso"] = false,
            ["nulo"] = null,
            ["lista"] = new List<object?> { 1, "dois", 3.25m, null, new List<object?> { true } },
            ["vetor"] = new[] { "a", "b" },
            ["objeto"] = new Dictionary<string, object?>
            {
                ["aninhado"] = new Dictionary<string, object?> { ["valor"] = 9007199254740993L, ["preco"] = 0.1m },
                ["lista"] = new List<object?> { new Dictionary<string, object?> { ["k"] = "v" } },
            },
            ["enorme"] = BigInteger.Parse("123456789012345678901234567890"),
            ["json"] = JsonDocument.Parse("{\"x\":[1,2.50,\"y\"],\"n\":null}").RootElement,
            ["data"] = new DateTimeOffset(2026, 12, 2, 12, 0, 0, TimeSpan.Zero),
        };

        await c.Cliente.Dossies.CriarAsync(new CriarDossieParametros { ProdutoId = "prd_1", Entradas = entradas });

        var corpo = Assert.Single(c.Do("POST", "/v1/dossies")).Corpo;
        using var doc = JsonDocument.Parse(corpo);
        Assert.Equal("prd_1", doc.RootElement.GetProperty("productId").GetString());
        var i = doc.RootElement.GetProperty("inputs");
        Assert.Equal("ação — ✓", i.GetProperty("texto").GetString());
        Assert.Equal("42", i.GetProperty("inteiro").GetRawText());
        Assert.Equal("9223372036854775807", i.GetProperty("longo").GetRawText());
        Assert.Equal("-9223372036854775808", i.GetProperty("negativo").GetRawText());
        Assert.Equal("12345678901234567.8901234567", i.GetProperty("decimal").GetRawText());
        Assert.Equal("1.5", i.GetProperty("duplo").GetRawText());
        Assert.Equal(JsonValueKind.True, i.GetProperty("verdadeiro").ValueKind);
        Assert.Equal(JsonValueKind.False, i.GetProperty("falso").ValueKind);
        Assert.Equal(JsonValueKind.Null, i.GetProperty("nulo").ValueKind);
        Assert.Equal("[1,\"dois\",3.25,null,[true]]", i.GetProperty("lista").GetRawText());
        Assert.Equal("[\"a\",\"b\"]", i.GetProperty("vetor").GetRawText());
        var aninhado = i.GetProperty("objeto").GetProperty("aninhado");
        Assert.Equal("9007199254740993", aninhado.GetProperty("valor").GetRawText());
        Assert.Equal("0.1", aninhado.GetProperty("preco").GetRawText());
        Assert.Equal("v", i.GetProperty("objeto").GetProperty("lista")[0].GetProperty("k").GetString());
        Assert.Equal("123456789012345678901234567890", i.GetProperty("enorme").GetString());
        Assert.Equal("[1,2.50,\"y\"]", i.GetProperty("json").GetProperty("x").GetRawText());
        Assert.Equal(JsonValueKind.Null, i.GetProperty("json").GetProperty("n").ValueKind);
        Assert.Equal("2026-12-02T12:00:00.0000000+00:00", i.GetProperty("data").GetString());
    }

    [Fact]
    public async Task C13_cancelar_dossie_repete_com_seguranca_no_503()
    {
        var c = Montar((q, n) => n < 1 ? Problema(503) : Json(200, Dos("dos_1", "settled", "cancelled_before_dispatch", true)));

        var d = await c.Cliente.Dossies.CancelarAsync("dos_1");

        Assert.Equal(DossierDto_outcome.Cancelled_before_dispatch, d.Outcome);
        Assert.Equal(2, c.Do("POST", "/v1/dossies/dos_1/cancel").Count);
    }

    // ---- C14: FaceMatch ----

    private const string TokenDeEnvio = "UPLOAD-TOKEN-SECRETO-123";

    private static string Aberto(string id = "fm_1") =>
        $"{{\"id\":\"{id}\",\"uploadToken\":\"{TokenDeEnvio}\",\"expiraEm\":\"2026-12-02T13:00:00Z\"}}";

    private static string Estado(string id, string estado) => $"{{\"id\":\"{id}\",\"estado\":\"{estado}\",\"cenario\":\"match\"}}";

    [Fact]
    public async Task C14_verificar_cria_envia_com_o_token_de_envio_e_aguarda_a_conclusao()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Json(202, "{\"estado\":\"processando\"}"),
            ("GET", "/v1/facematch/fm_1") => Json(200, Estado("fm_1", n < 1 ? "processando" : "concluida")),
            _ => Json(404, "{}"),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = ImagemA,
            Selfie = ImagemB,
            CenarioSandbox = "match",
        });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal("match", r.Cenario);
        var criar = Assert.Single(c.Do("POST", "/v1/facematch"));
        Assert.True(Guid.TryParse(criar.Cabecalho("Idempotency-Key"), out _));
        Assert.StartsWith("Bearer tok-", criar.Cabecalho("Authorization"));
        var envio = Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens"));
        Assert.Equal("Bearer " + TokenDeEnvio, envio.Cabecalho("Authorization"));
        using var doc = JsonDocument.Parse(envio.Corpo);
        Assert.Equal(ImagemA, doc.RootElement.GetProperty("documento").GetBytesFromBase64());
        Assert.Equal(ImagemB, doc.RootElement.GetProperty("selfie").GetBytesFromBase64());
        Assert.Equal(2, c.Do("GET", "/v1/facematch/fm_1").Count);
    }

    [Fact]
    public async Task C14_imagem_em_base64_com_prefixo_de_data_url_vira_os_mesmos_bytes()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = "data:image/jpeg;base64," + Convert.ToBase64String(ImagemA),
            Selfie = Convert.ToBase64String(ImagemB),
        });

        using var doc = JsonDocument.Parse(Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens")).Corpo);
        Assert.Equal(ImagemA, doc.RootElement.GetProperty("documento").GetBytesFromBase64());
        Assert.Equal(ImagemB, doc.RootElement.GetProperty("selfie").GetBytesFromBase64());
    }

    [Fact]
    public async Task C14_liveness_session_id_vai_na_abertura_e_sem_selfie()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = ImagemA,
            LivenessSessionId = "lvs_1",
        });

        using var abrir = JsonDocument.Parse(Assert.Single(c.Do("POST", "/v1/facematch")).Corpo);
        Assert.Equal("lvs_1", abrir.RootElement.GetProperty("livenessSessionId").GetString());
        using var envio = JsonDocument.Parse(Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens")).Corpo);
        Assert.False(envio.RootElement.TryGetProperty("selfie", out _));
    }

    [Fact]
    public async Task C14_imagem_invalida_falha_antes_da_rede()
    {
        var c = Montar((q, n) => Json(500, "{}"));

        var erro = Assert.Throws<PpidError>(() => new VerificarFacematchParametros { Documento = "isto não é base64 !!", });
        Assert.Equal("IMAGEM_INVALIDA", erro.Code);
        Assert.Equal("IMAGEM_INVALIDA", Assert.Throws<PpidError>(() => (Imagem)Array.Empty<byte>()).Code);
        Assert.Equal("IMAGEM_INVALIDA", Assert.Throws<PpidError>(() => Imagem.DeBase64("A")).Code);
        var semDocumento = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.VerificarAsync(
            new VerificarFacematchParametros { Documento = null! }));
        Assert.Equal("IMAGEM_INVALIDA", semDocumento.Code);
        Assert.Empty(c.Srv.Chamadas);
    }

    [Fact]
    public async Task C14_envio_com_conexao_fechada_e_repetido_uma_vez()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => n < 1 ? Desconectar() : Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal(2, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
        Assert.Single(c.Do("POST", "/v1/facematch"));
    }

    [Fact]
    public async Task C14_envio_derrubado_duas_vezes_falha_sem_terceira_tentativa()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Desconectar(),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }));

        Assert.Equal("FALHA_DE_REDE", erro.Code);
        Assert.Equal(2, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
        Assert.DoesNotContain(TokenDeEnvio, erro.ToString());
    }

    [Fact]
    public async Task C14_409_operation_not_open_com_estado_diferente_de_aberta_segue_aguardando()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") =>
                n < 1 ? Desconectar() : Problema(409, "\"code\":\"OPERATION_NOT_OPEN\""),
            ("GET", "/v1/facematch/fm_1") => Json(200, Estado("fm_1", n < 1 ? "processando" : "concluida")),
            _ => Json(404, "{}"),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal(2, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
    }

    [Fact]
    public async Task C14_409_operation_not_open_com_estado_aberta_e_erro()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") =>
                n < 1 ? Desconectar() : Problema(409, "\"code\":\"OPERATION_NOT_OPEN\""),
            _ => Json(200, Estado("fm_1", "aberta")),
        });

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }));

        Assert.Equal(409, erro.Status);
        Assert.Equal("OPERATION_NOT_OPEN", erro.Code);
    }

    [Fact]
    public async Task C14_409_na_primeira_tentativa_de_envio_e_erro_direto()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Problema(409, "\"code\":\"OPERATION_NOT_OPEN\""),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }));

        Assert.Equal(409, erro.Status);
        Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens"));
    }

    [Fact]
    public async Task C14_envio_413_vira_ppid_error_com_o_code_do_servidor_sem_repetir()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Problema(413, "\"code\":\"PAYLOAD_TOO_LARGE\""),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }));

        Assert.Equal(413, erro.Status);
        Assert.Equal("PAYLOAD_TOO_LARGE", erro.Code);
        Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens"));
    }

    [Fact]
    public async Task C14_prazo_do_verificar_vira_tempo_esgotado_com_o_id_da_operacao()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "processando")),
        });

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.Facematch.VerificarAsync(
            new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB, Prazo = TimeSpan.FromSeconds(5) }));

        Assert.Equal("fm_1", erro.OperacaoId);
    }

    [Fact]
    public async Task C14_prazo_padrao_do_facematch_e_60_segundos()
    {
        var c = Montar((q, n) => Json(200, Estado("fm_1", "processando")));

        await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.Facematch.AguardarAsync("fm_1"));

        Assert.Equal(60_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task C14_token_de_envio_nunca_aparece_no_logger_nem_na_serializacao()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => n < 1 ? Desconectar() : Json(202, "{}"),
            ("GET", "/v1/facematch/fm_1") => n < 1 ? Problema(503) : Json(200, Estado("fm_1", "concluida")),
            _ => Json(404, "{}"),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Contains("http.retentativa", c.Tudo());
        var tudo = c.Tudo() + JsonSerializer.Serialize(c.Cliente) + c.Cliente + c.Cliente.Facematch + JsonSerializer.Serialize(r);
        Assert.DoesNotContain(TokenDeEnvio, tudo);
        Assert.DoesNotContain(c.Chave.Chave, tudo);
        Assert.DoesNotContain(c.Chave.Segredo, tudo);
        Assert.DoesNotContain("tok-", tudo);
    }

    // ---- liveness passiva ----

    [Fact]
    public async Task Liveness_passiva_verifica_com_modo_e_repete_o_envio_pelo_nucleo()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/liveness-passiva") => Json(201, Aberto("lvp_1")),
            ("POST", "/v1/liveness-passiva/lvp_1/imagem") => n < 1 ? Desconectar() : Json(202, "{\"estado\":\"processando\"}"),
            ("GET", "/v1/liveness-passiva/lvp_1") => Json(200, Estado("lvp_1", n < 1 ? "processando" : "concluida")),
            _ => Json(404, "{}"),
        });

        var r = await c.Cliente.LivenessPassiva.VerificarAsync(new VerificarLivenessPassivaParametros
        {
            Imagem = ImagemA,
            Modo = ModoLivenessPassiva.Assincrono,
            CenarioSandbox = "aprovada",
        });

        Assert.Equal(LivenessPassivaResultadoDto_estado.Concluida, r.Estado);
        var envios = c.Do("POST", "/v1/liveness-passiva/lvp_1/imagem");
        Assert.Equal(2, envios.Count);
        Assert.All(envios, e => Assert.Equal("Bearer " + TokenDeEnvio, e.Cabecalho("Authorization")));
        using var doc = JsonDocument.Parse(envios[1].Corpo);
        Assert.Equal("assincrono", doc.RootElement.GetProperty("modo").GetString());
        Assert.Equal(ImagemA, doc.RootElement.GetProperty("imagem").GetBytesFromBase64());
        Assert.Equal("aprovada", Assert.Single(c.Do("POST", "/v1/liveness-passiva")).Cabecalho("X-Sandbox-Scenario"));
        Assert.DoesNotContain(TokenDeEnvio, c.Tudo());
    }

    [Fact]
    public async Task Liveness_passiva_aguardar_tem_prazo_padrao_de_60_segundos()
    {
        var c = Montar((q, n) => Json(200, Estado("lvp_1", "processando")));

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.LivenessPassiva.AguardarAsync("lvp_1"));

        Assert.Equal("lvp_1", erro.OperacaoId);
        Assert.Equal(60_000, c.Relogio.Esperas.Sum());
    }

    // ---- liveness passiva pela página hospedada (AbrirCapturaAsync) ----

    private static string CapturaPassiva(string expira = "2026-12-02T12:10:00Z") =>
        "{\"id\":\"lvp_x\",\"uploadToken\":\"UPLOAD-TOKEN-SECRETO\",\"captureToken\":\"CAPTURE-TOKEN-SECRETO\"," +
        $"\"captureUrl\":\"https://acme.ppid.app.br/onboarding/liveness-passiva#t=CAPTURE-TOKEN-SECRETO\",\"expiraEm\":\"{expira}\"}}";

    [Fact]
    public async Task Liveness_passiva_abrir_captura_devolve_so_id_capture_url_e_expira_em_e_manda_return_url_e_estilo()
    {
        var c = Montar((q, n) => Json(201, CapturaPassiva()));

        var aberta = await c.Cliente.LivenessPassiva.AbrirCapturaAsync(new AbrirCapturaLivenessPassivaParametros
        {
            ReturnUrl = "https://cliente.exemplo/volta",
            EstiloId = "est_x",
            CenarioSandbox = "aprovada",
        });

        Assert.Equal("lvp_x", aberta.Id);
        Assert.Equal("https://acme.ppid.app.br/onboarding/liveness-passiva#t=CAPTURE-TOKEN-SECRETO", aberta.CaptureUrl);
        Assert.Equal(DateTimeOffset.Parse("2026-12-02T12:10:00Z"), aberta.ExpiraEm);
        var propriedades = typeof(CapturaLivenessPassiva).GetProperties(BindingFlags.Public | BindingFlags.Instance).Select(p => p.Name).Order();
        Assert.Equal(new[] { "CaptureUrl", "ExpiraEm", "Id" }, propriedades);
        var campos = typeof(CapturaLivenessPassiva).GetFields(BindingFlags.Public | BindingFlags.NonPublic | BindingFlags.Instance);
        Assert.DoesNotContain(campos, f => f.Name.Contains("token", StringComparison.OrdinalIgnoreCase));
        var serializado = JsonSerializer.Serialize(aberta) + aberta + c.Tudo();
        Assert.DoesNotContain("UPLOAD-TOKEN-SECRETO", serializado);
        Assert.DoesNotContain("uploadToken", serializado, StringComparison.OrdinalIgnoreCase);
        Assert.DoesNotContain("captureToken", serializado, StringComparison.OrdinalIgnoreCase);
        var chamada = Assert.Single(c.Do("POST", "/v1/liveness-passiva"));
        Assert.True(Guid.TryParse(chamada.Cabecalho("Idempotency-Key"), out _));
        Assert.Equal("aprovada", chamada.Cabecalho("X-Sandbox-Scenario"));
        using var corpo = JsonDocument.Parse(chamada.Corpo);
        Assert.Equal(2, corpo.RootElement.EnumerateObject().Count());
        Assert.Equal("https://cliente.exemplo/volta", corpo.RootElement.GetProperty("returnUrl").GetString());
        Assert.Equal("est_x", corpo.RootElement.GetProperty("estiloId").GetString());
    }

    [Fact]
    public async Task Liveness_passiva_abrir_captura_sem_parametros_manda_corpo_vazio()
    {
        var c = Montar((q, n) => Json(201, CapturaPassiva()));

        await c.Cliente.LivenessPassiva.AbrirCapturaAsync();

        using var corpo = JsonDocument.Parse(Assert.Single(c.Do("POST", "/v1/liveness-passiva")).Corpo);
        Assert.Equal(JsonValueKind.Object, corpo.RootElement.ValueKind);
        Assert.Empty(corpo.RootElement.EnumerateObject());
    }

    [Fact]
    public async Task Liveness_passiva_prazo_padrao_de_captura_aberta_e_expira_em_mais_30_segundos()
    {
        var expira = DateTimeOffset.Parse("2026-12-02T12:00:00Z").AddMilliseconds(300_000).ToString("O");
        var c = Montar((q, n) => q.Metodo == "POST"
            ? Json(201, CapturaPassiva(expira))
            : Json(200, Estado("lvp_x", "aguardando_envio")));
        await c.Cliente.LivenessPassiva.AbrirCapturaAsync();
        c.Relogio.Esperas.Clear();

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.LivenessPassiva.AguardarAsync("lvp_x"));

        Assert.Equal("lvp_x", erro.OperacaoId);
        Assert.Equal(330_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task Liveness_passiva_operacao_nao_aberta_por_este_cliente_continua_com_60_segundos()
    {
        var c = Montar((q, n) => Json(200, Estado("lvp_outra", "aguardando_envio")));

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.LivenessPassiva.AguardarAsync("lvp_outra"));

        Assert.Equal("lvp_outra", erro.OperacaoId);
        Assert.Equal(60_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task Liveness_passiva_obter_logo_depois_de_abrir_a_captura_repete_o_404()
    {
        var c = Montar((q, n) => q.Metodo == "POST" ? Json(201, CapturaPassiva())
            : n < 1 ? Problema(404, NaoEncontrada) : Json(200, Estado("lvp_x", "aguardando_envio")));

        var aberta = await c.Cliente.LivenessPassiva.AbrirCapturaAsync();
        var r = await c.Cliente.LivenessPassiva.ObterAsync(aberta.Id);

        Assert.Equal(LivenessPassivaResultadoDto_estado.Aguardando_envio, r.Estado);
        Assert.Equal(2, c.Do("GET", "/v1/liveness-passiva/lvp_x").Count);
        Assert.Equal(new long[] { 250 }, c.Relogio.Esperas.ToArray());
    }

    // ---- C15: liveness ativa ----

    private static string Sessao(string id = "lvs_1", string expira = "2026-12-02T12:10:00Z") =>
        $"{{\"id\":\"{id}\",\"captureUrl\":\"https://captura.exemplo/{id}\",\"captureToken\":\"CAPTURE-TOKEN-SECRETO\",\"expiraEm\":\"{expira}\"}}";

    [Fact]
    public async Task C15_abrir_sessao_devolve_so_id_capture_url_e_expira_em()
    {
        var c = Montar((q, n) => Json(201, Sessao()));

        var s = await c.Cliente.Liveness.AbrirSessaoAsync(new AbrirSessaoLivenessParametros
        {
            ReturnUrl = "https://app.exemplo/volta",
            EstiloId = "est_1",
            PermitirPularCores = true,
            CenarioSandbox = "aprovada",
        });

        Assert.Equal("lvs_1", s.Id);
        Assert.Equal("https://captura.exemplo/lvs_1", s.CaptureUrl);
        Assert.Equal(DateTimeOffset.Parse("2026-12-02T12:10:00Z"), s.ExpiraEm);
        var propriedades = typeof(SessaoLiveness).GetProperties(BindingFlags.Public | BindingFlags.Instance).Select(p => p.Name).Order();
        Assert.Equal(new[] { "CaptureUrl", "ExpiraEm", "Id" }, propriedades);
        var campos = typeof(SessaoLiveness).GetFields(BindingFlags.Public | BindingFlags.NonPublic | BindingFlags.Instance);
        Assert.DoesNotContain(campos, f => f.Name.Contains("token", StringComparison.OrdinalIgnoreCase));
        var serializado = JsonSerializer.Serialize(s) + s + c.Tudo();
        Assert.DoesNotContain("CAPTURE-TOKEN-SECRETO", serializado);
        Assert.DoesNotContain("captureToken", serializado, StringComparison.OrdinalIgnoreCase);
        var chamada = Assert.Single(c.Do("POST", "/v1/liveness/sessoes"));
        Assert.True(Guid.TryParse(chamada.Cabecalho("Idempotency-Key"), out _));
        Assert.Equal("aprovada", chamada.Cabecalho("X-Sandbox-Scenario"));
        using var corpo = JsonDocument.Parse(chamada.Corpo);
        Assert.Equal("https://app.exemplo/volta", corpo.RootElement.GetProperty("returnUrl").GetString());
        Assert.Equal("est_1", corpo.RootElement.GetProperty("estiloId").GetString());
        Assert.True(corpo.RootElement.GetProperty("permitirPularCores").GetBoolean());
    }

    [Fact]
    public async Task C15_abrir_sessao_sem_parametros_e_resposta_sem_expira_em_e_erro()
    {
        var c = Montar((q, n) => n < 1 ? Json(201, Sessao()) : Json(201, "{\"id\":\"lvs_2\",\"captureUrl\":\"https://x\"}"));

        await c.Cliente.Liveness.AbrirSessaoAsync();
        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Liveness.AbrirSessaoAsync());

        Assert.Equal("RESPOSTA_INVALIDA", erro.Code);
    }

    [Fact]
    public async Task C15_obter_le_a_sessao()
    {
        var c = Montar((q, n) => Json(200, "{\"id\":\"lvs_1\",\"estado\":\"em_captura\"}"));

        var r = await c.Cliente.Liveness.ObterAsync("lvs_1");

        Assert.Equal(LivenessResultDto_estado.Em_captura, r.Estado);
    }

    // ---- C19: liveness ativa ----

    [Fact]
    public async Task C19_aguardar_devolve_na_hora_o_estado_final_expirada()
    {
        var c = Montar((q, n) => Json(200, "{\"id\":\"lvs_1\",\"estado\":\"expirada\"}"));

        var r = await c.Cliente.Liveness.AguardarAsync("lvs_1");

        Assert.Equal(LivenessResultDto_estado.Expirada, r.Estado);
        Assert.Single(c.Do("GET", "/v1/liveness/sessoes/lvs_1"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Theory]
    [InlineData("aprovada")]
    [InlineData("reprovada")]
    [InlineData("inconclusiva")]
    [InlineData("cancelada")]
    [InlineData("falha_tecnica")]
    public async Task C19_todos_os_estados_finais_encerram_a_espera(string estado)
    {
        var c = Montar((q, n) => Json(200, $"{{\"id\":\"lvs_1\",\"estado\":\"{estado}\"}}"));

        await c.Cliente.Liveness.AguardarAsync("lvs_1");

        Assert.Single(c.Do("GET", "/v1/liveness/sessoes/lvs_1"));
    }

    [Fact]
    public async Task C19_prazo_padrao_de_sessao_aberta_pelo_cliente_e_expira_em_mais_30_segundos()
    {
        var c = Montar((q, n) => q.Metodo == "POST"
            ? Json(201, Sessao("lvs_1", DateTimeOffset.FromUnixTimeMilliseconds(DateTimeOffset.Parse("2026-12-02T12:00:00Z").ToUnixTimeMilliseconds() + 100_000).ToString("O")))
            : Json(200, "{\"id\":\"lvs_1\",\"estado\":\"em_captura\"}"));
        await c.Cliente.Liveness.AbrirSessaoAsync();
        c.Relogio.Esperas.Clear();

        await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.Liveness.AguardarAsync("lvs_1"));

        Assert.Equal(130_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task C19_sessao_de_outro_cliente_tem_prazo_padrao_de_10_minutos()
    {
        var c = Montar((q, n) => Json(200, "{\"id\":\"lvs_x\",\"estado\":\"em_captura\"}"));

        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() => c.Cliente.Liveness.AguardarAsync("lvs_x"));

        Assert.Equal("lvs_x", erro.OperacaoId);
        Assert.Equal(600_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task C19_prazo_informado_vale_mais_que_o_padrao()
    {
        var c = Montar((q, n) => Json(200, "{\"id\":\"lvs_x\",\"estado\":\"em_captura\"}"));

        await Assert.ThrowsAsync<PpidTempoEsgotado>(() =>
            c.Cliente.Liveness.AguardarAsync("lvs_x", new OpcoesAguardar { Prazo = TimeSpan.FromSeconds(4) }));

        Assert.Equal(4_000, c.Relogio.Esperas.Sum());
    }

    // ---- propagação ao KYC (operação admitida no Core, ainda não no KYC) ----

    private const string NaoPronta = "\"code\":\"OPERATION_NOT_READY\",\"retryable\":true";
    private const string NaoEncontrada = "\"code\":\"RESOURCE_NOT_FOUND\",\"retryable\":false";

    [Fact]
    public async Task Propagacao_envio_do_facematch_com_409_not_ready_duas_vezes_e_repetido_e_conclui()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => n < 2 ? Problema(409, NaoPronta) : Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        var envios = c.Do("POST", "/v1/facematch/fm_1/imagens");
        Assert.Equal(3, envios.Count);
        // Mesmo corpo e mesmo uploadToken em todas as tentativas.
        Assert.Single(envios.Select(e => e.Corpo).Distinct());
        Assert.All(envios, e => Assert.Equal("Bearer " + TokenDeEnvio, e.Cabecalho("Authorization")));
        Assert.Equal(new long[] { 250, 500 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task Propagacao_envio_da_liveness_passiva_com_409_not_ready_duas_vezes_e_repetido_e_conclui()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/liveness-passiva") => Json(201, Aberto("lvp_1")),
            ("POST", "/v1/liveness-passiva/lvp_1/imagem") => n < 2 ? Problema(409, NaoPronta) : Json(202, "{}"),
            _ => Json(200, Estado("lvp_1", "concluida")),
        });

        await c.Cliente.LivenessPassiva.VerificarAsync(new VerificarLivenessPassivaParametros { Imagem = ImagemA });

        Assert.Equal(3, c.Do("POST", "/v1/liveness-passiva/lvp_1/imagem").Count);
        Assert.Equal(new long[] { 250, 500 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task Propagacao_not_ready_ate_o_prazo_desiste_no_prazo_com_o_409()
    {
        var c = Montar((q, n) => q is { Metodo: "POST", Caminho: "/v1/facematch" } ? Json(201, Aberto()) : Problema(409, NaoPronta));

        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = ImagemA,
            Selfie = ImagemB,
            Prazo = TimeSpan.FromMilliseconds(3000),
        }));

        Assert.Equal(409, erro.Status);
        Assert.Equal("OPERATION_NOT_READY", erro.Code);
        // 250 + 500 + 1000 + 1250 (o que sobra do prazo); a última tentativa é no prazo.
        Assert.Equal(new long[] { 250, 500, 1000, 1250 }, c.Relogio.Esperas.ToArray());
        Assert.Equal(5, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
    }

    [Fact]
    public async Task Propagacao_not_ready_sem_prazo_informado_desiste_em_15_segundos()
    {
        var c = Montar((q, n) => q is { Metodo: "POST", Caminho: "/v1/liveness-passiva" } ? Json(201, Aberto("lvp_1")) : Problema(409, NaoPronta));

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.LivenessPassiva.VerificarAsync(new VerificarLivenessPassivaParametros { Imagem = ImagemA }));

        Assert.Equal("OPERATION_NOT_READY", erro.Code);
        Assert.Equal(15_000, c.Relogio.Esperas.Sum());
        Assert.Equal(2000, c.Relogio.Esperas.Max());
    }

    [Fact]
    public async Task Propagacao_cancelamento_interrompe_a_espera_pela_propagacao()
    {
        using var cts = new CancellationTokenSource();
        var c = Montar((q, n) =>
        {
            if (q is { Metodo: "POST", Caminho: "/v1/facematch" })
            {
                return Json(201, Aberto());
            }
            if (n == 1)
            {
                cts.Cancel();
            }
            return Problema(409, NaoPronta);
        });

        await Assert.ThrowsAnyAsync<OperationCanceledException>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }, cts.Token));

        Assert.Equal(2, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
    }

    [Fact]
    public async Task Propagacao_409_com_outro_code_nao_e_repetido()
    {
        var c = Montar((q, n) => q is { Metodo: "POST", Caminho: "/v1/facematch" }
            ? Json(201, Aberto()) : Problema(409, "\"code\":\"OPERATION_NOT_OPEN\""));

        var erro = await Assert.ThrowsAsync<PpidError>(() =>
            c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB }));

        Assert.Equal("OPERATION_NOT_OPEN", erro.Code);
        Assert.Single(c.Do("POST", "/v1/facematch/fm_1/imagens"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Fact]
    public async Task Propagacao_obter_logo_depois_de_abrir_a_sessao_repete_o_404_e_le_a_sessao()
    {
        var c = Montar((q, n) => q.Metodo == "POST" ? Json(201, Sessao())
            : n < 1 ? Problema(404, NaoEncontrada) : Json(200, "{\"id\":\"lvs_1\",\"estado\":\"criada\"}"));

        var s = await c.Cliente.Liveness.AbrirSessaoAsync();
        var r = await c.Cliente.Liveness.ObterAsync(s.Id);

        Assert.Equal(LivenessResultDto_estado.Criada, r.Estado);
        Assert.Equal(2, c.Do("GET", "/v1/liveness/sessoes/lvs_1").Count);
        Assert.Equal(new long[] { 250 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task Propagacao_aguardar_logo_depois_de_criar_repete_o_404()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => Json(202, "{}"),
            _ => n < 2 ? Problema(404, NaoEncontrada) : Json(200, Estado("fm_1", "concluida")),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal(3, c.Do("GET", "/v1/facematch/fm_1").Count);
        Assert.Equal(new long[] { 250, 500 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task Propagacao_prazo_maior_que_15_s_a_espera_no_envio_ainda_para_em_15_s()
    {
        var c = Montar((q, n) => q is { Metodo: "POST", Caminho: "/v1/facematch" } ? Json(201, Aberto()) : Problema(409, NaoPronta));

        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = ImagemA,
            Selfie = ImagemB,
            Prazo = TimeSpan.FromSeconds(120),
        }));

        Assert.Equal("OPERATION_NOT_READY", erro.Code);
        Assert.Equal(15_000, c.Relogio.Esperas.Sum());
    }

    [Fact]
    public async Task Propagacao_C14_com_not_ready_409_depois_resposta_perdida_depois_reenvio_unico_aceito()
    {
        var c = Montar((q, n) => (q.Metodo, q.Caminho) switch
        {
            ("POST", "/v1/facematch") => Json(201, Aberto()),
            ("POST", "/v1/facematch/fm_1/imagens") => n == 0 ? Problema(409, NaoPronta) : n == 1 ? Desconectar() : Json(202, "{}"),
            _ => Json(200, Estado("fm_1", "concluida")),
        });

        var r = await c.Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros { Documento = ImagemA, Selfie = ImagemB });

        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal(3, c.Do("POST", "/v1/facematch/fm_1/imagens").Count);
        Assert.Equal(new long[] { 250 }, c.Relogio.Esperas.ToArray());
    }

    [Fact]
    public async Task Propagacao_404_com_outro_code_num_id_recem_criado_nao_e_tolerado()
    {
        var c = Montar((q, n) => q.Metodo == "POST" ? Json(201, Sessao()) : Problema(404, "\"code\":\"NOT_FOUND\""));

        await c.Cliente.Liveness.AbrirSessaoAsync();
        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Liveness.ObterAsync("lvs_1"));

        Assert.Equal("NOT_FOUND", erro.Code);
        Assert.Single(c.Do("GET", "/v1/liveness/sessoes/lvs_1"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Fact]
    public async Task Propagacao_cancelamento_durante_a_espera_do_404_no_obter()
    {
        using var cts = new CancellationTokenSource();
        var c = Montar((q, n) =>
        {
            if (q.Metodo == "POST")
            {
                return Json(201, Sessao());
            }
            cts.Cancel();
            return Problema(404, NaoEncontrada);
        });

        await c.Cliente.Liveness.AbrirSessaoAsync();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Cliente.Liveness.ObterAsync("lvs_1", cts.Token));

        Assert.Single(c.Do("GET", "/v1/liveness/sessoes/lvs_1"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Fact]
    public async Task Propagacao_cancelamento_durante_a_espera_do_404_no_aguardar()
    {
        using var cts = new CancellationTokenSource();
        var c = Montar((q, n) =>
        {
            if (q.Metodo == "POST")
            {
                return Json(201, Sessao());
            }
            cts.Cancel();
            return Problema(404, NaoEncontrada);
        });

        await c.Cliente.Liveness.AbrirSessaoAsync();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Cliente.Liveness.AguardarAsync("lvs_1", ct: cts.Token));

        Assert.Single(c.Do("GET", "/v1/liveness/sessoes/lvs_1"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Fact]
    public async Task Propagacao_aguardar_com_prazo_menor_que_a_janela_da_tempo_esgotado()
    {
        var c = Montar((q, n) => q.Metodo == "POST" ? Json(201, Sessao()) : Problema(404, NaoEncontrada));

        await c.Cliente.Liveness.AbrirSessaoAsync();
        var erro = await Assert.ThrowsAsync<PpidTempoEsgotado>(() =>
            c.Cliente.Liveness.AguardarAsync("lvs_1", new OpcoesAguardar { Prazo = TimeSpan.FromMilliseconds(1000) }));

        Assert.Equal("lvs_1", erro.OperacaoId);
        Assert.Equal(new long[] { 250, 500, 250 }, c.Relogio.Esperas.ToArray());
        Assert.Equal(4, c.Do("GET", "/v1/liveness/sessoes/lvs_1").Count);
    }

    [Fact]
    public async Task Propagacao_aberturas_e_leituras_em_paralelo_toleram_o_404_de_cada_id()
    {
        var c = Montar((q, n) => q.Metodo == "POST"
            ? Json(201, Sessao($"lvs_p{n}"))
            : n < 1 ? Problema(404, NaoEncontrada) : Json(200, "{\"estado\":\"criada\"}"));

        var ids = await Task.WhenAll(Enumerable.Range(0, 16).Select(_ => Task.Run(async () =>
        {
            var s = await c.Cliente.Liveness.AbrirSessaoAsync();
            Assert.Equal(LivenessResultDto_estado.Criada, (await c.Cliente.Liveness.ObterAsync(s.Id)).Estado);
            return s.Id;
        })));

        Assert.Equal(16, ids.Distinct().Count());
        Assert.All(ids, id => Assert.Equal(2, c.Do("GET", "/v1/liveness/sessoes/" + id).Count));
    }

    [Fact]
    public void Propagacao_registro_de_ids_e_podado_fora_da_janela()
    {
        var relogio = new RelogioFalso();
        var recentes = new Propagacao.Recentes(relogio);
        for (var i = 0; i < 100; i++)
        {
            recentes.Registrar($"op_{i}");
        }
        Assert.Equal(100, recentes.Tamanho);
        relogio.Avancar(14_999);
        recentes.Registrar("op_novo");
        Assert.Equal(101, recentes.Tamanho);
        relogio.Avancar(1);
        recentes.Registrar("op_mais_novo");
        Assert.Equal(2, recentes.Tamanho);
        Assert.Null(recentes.Limite("op_0"));
        Assert.Equal(relogio.Agora() - 1 + Propagacao.JanelaMs, recentes.Limite("op_novo"));
    }

    [Fact]
    public void Propagacao_registro_de_ids_em_paralelo_nao_perde_ids_nem_cresce_sem_limite()
    {
        var relogio = new RelogioFalso();
        var recentes = new Propagacao.Recentes(relogio);

        Parallel.For(0, 4_000, new ParallelOptions { MaxDegreeOfParallelism = 8 }, i =>
        {
            recentes.Registrar($"op_{i}");
            Assert.NotNull(recentes.Limite($"op_{i}"));
        });

        Assert.Equal(4_000, recentes.Tamanho);
        relogio.Avancar(Propagacao.JanelaMs);
        recentes.Registrar("op_ultimo");
        Assert.Equal(1, recentes.Tamanho);
    }

    [Fact]
    public async Task Propagacao_obter_de_id_desconhecido_da_404_na_hora_sem_repetir()
    {
        var c = Montar((q, n) => Problema(404, NaoEncontrada));

        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Liveness.ObterAsync("lvs_outro"))).Status);
        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.ObterAsync("fm_outro"))).Status);
        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.LivenessPassiva.ObterAsync("lvp_outro"))).Status);
        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.AguardarAsync("fm_outro"))).Status);

        Assert.Equal(4, c.Srv.Chamadas.Count(q => q.Metodo == "GET"));
        Assert.Empty(c.Relogio.Esperas);
    }

    [Fact]
    public async Task Propagacao_404_que_passa_da_janela_de_15_segundos_sobe()
    {
        var c = Montar((q, n) => q.Metodo == "POST" ? Json(201, Sessao()) : Problema(404, NaoEncontrada));

        await c.Cliente.Liveness.AbrirSessaoAsync();
        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Liveness.ObterAsync("lvs_1"))).Status);
        Assert.Equal(15_000, c.Relogio.Esperas.Sum());

        // Janela vencida: a próxima leitura do mesmo id não espera mais.
        var quantas = c.Do("GET", "/v1/liveness/sessoes/lvs_1").Count;
        Assert.Equal(404, (await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Liveness.AguardarAsync("lvs_1"))).Status);
        Assert.Equal(quantas + 1, c.Do("GET", "/v1/liveness/sessoes/lvs_1").Count);
        Assert.Equal(15_000, c.Relogio.Esperas.Sum());
    }

    // ---- PpidError.Erros ----

    [Fact]
    public async Task PpidError_expoe_os_erros_por_campo_do_problem_json_400()
    {
        var c = Montar((q, n) => Problema(400, "\"code\":\"VALIDATION_FAILED\",\"correlationId\":\"cor-1\",\"errors\":["
            + "{\"pointer\":\"/inputs/cnpj\",\"code\":\"INVALID_FORMAT\",\"detail\":\"Use só dígitos.\",\"value\":\"nao-deve-aparecer\"},"
            + "{\"pointer\":\"/productId\",\"code\":\"REQUIRED\"}]"));

        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Dossies.CriarAsync(new CriarDossieParametros
        {
            ProdutoId = "prd_x",
            Entradas = new Dictionary<string, object?> { ["cnpj"] = "12.345" },
        }));

        Assert.Equal(400, erro.Status);
        Assert.Equal(new[]
        {
            new ErroCampo("/inputs/cnpj", "INVALID_FORMAT", "Use só dígitos."),
            new ErroCampo("/productId", "REQUIRED", null),
        }, erro.Erros);
        Assert.False(erro.Erros is ICollection<ErroCampo> { IsReadOnly: false });
        Assert.DoesNotContain("nao-deve-aparecer", string.Join(";", erro.Erros));
    }

    [Fact]
    public async Task PpidError_sem_errors_no_corpo_tem_erros_vazio()
    {
        var c = Montar((q, n) => Problema(404, "\"code\":\"NOT_FOUND\""));

        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Dossies.ObterAsync("dos_a"));

        Assert.Empty(erro.Erros);
        Assert.Empty(new PpidError(0, "X", null, null, false).Erros);
    }

    // ---- C17: PDF ----

    private static readonly byte[] Pdf = Enumerable.Range(0, 3000).Select(i => (byte)(i * 7 % 256)).Prepend((byte)0x25).ToArray();

    private static async Task<byte[]> Ler(Stream s)
    {
        await using (s)
        {
            using var memoria = new MemoryStream();
            await s.CopyToAsync(memoria);
            return memoria.ToArray();
        }
    }

    [Fact]
    public async Task C17_relatorio_pdf_do_facematch_devolve_os_mesmos_bytes()
    {
        var c = Montar((q, n) => q.Caminho == "/v1/facematch/fm_1/relatorio.pdf"
            ? new Resposta { Bytes = Pdf, ContentType = "application/pdf" }
            : Json(404, "{}"));

        var bytes = await Ler(await c.Cliente.Facematch.RelatorioPdfAsync("fm_1"));

        Assert.Equal(Pdf, bytes);
        var chamada = Assert.Single(c.Do("GET", "/v1/facematch/fm_1/relatorio.pdf"));
        Assert.StartsWith("Bearer tok-", chamada.Cabecalho("Authorization"));
    }

    [Fact]
    public async Task C17_relatorio_pdf_da_liveness_devolve_os_mesmos_bytes()
    {
        var c = Montar((q, n) => q.Caminho == "/v1/liveness/sessoes/lvs_1/relatorio.pdf"
            ? new Resposta { Bytes = Pdf, ContentType = "application/pdf" }
            : Json(404, "{}"));

        Assert.Equal(Pdf, await Ler(await c.Cliente.Liveness.RelatorioPdfAsync("lvs_1")));
    }

    [Fact]
    public async Task C17_corpo_lento_alem_do_timeout_nao_e_cortado_enquanto_o_chamador_le()
    {
        var c = Montar((q, n) => new Resposta { Bytes = Pdf, ContentType = "application/pdf", AtrasoCorpoMs = 700 },
            relogioFalso: false, ajustes: o => o.Timeout = TimeSpan.FromMilliseconds(250));

        var bytes = await Ler(await c.Cliente.Facematch.RelatorioPdfAsync("fm_1"));

        Assert.Equal(Pdf, bytes);
    }

    [Fact]
    public async Task C17_erro_http_do_relatorio_vira_ppid_error()
    {
        var c = Montar((q, n) => Problema(404, "\"code\":\"NOT_FOUND\""));

        var erro = await Assert.ThrowsAsync<PpidError>(() => c.Cliente.Facematch.RelatorioPdfAsync("fm_x"));

        Assert.Equal(404, erro.Status);
        Assert.Equal("NOT_FOUND", erro.Code);
    }

    [Fact]
    public async Task C17_relatorio_pdf_repete_no_503_e_respeita_o_cancelamento()
    {
        var c = Montar((q, n) => n < 1 ? Problema(503) : new Resposta { Bytes = Pdf, ContentType = "application/pdf" });
        Assert.Equal(Pdf, await Ler(await c.Cliente.Facematch.RelatorioPdfAsync("fm_1")));
        Assert.Equal(2, c.Do("GET", "/v1/facematch/fm_1/relatorio.pdf").Count);

        using var cts = new CancellationTokenSource();
        await cts.CancelAsync();
        await Assert.ThrowsAnyAsync<OperationCanceledException>(() => c.Cliente.Facematch.RelatorioPdfAsync("fm_1", cts.Token));
    }

    // ---- fachadas: sem segredo ----

    [Fact]
    public void Fachadas_nao_revelam_segredo_no_to_string()
    {
        var c = Montar((q, n) => Json(404, "{}"));

        var texto = string.Join(" ", c.Cliente.Dossies, c.Cliente.Facematch, c.Cliente.LivenessPassiva, c.Cliente.Liveness,
            new OpcoesAguardar(), Imagem.DeBytes(ImagemA), new CriarDossieParametros { ProdutoId = "p", Entradas = new Dictionary<string, object?> { ["x"] = "SEGREDO" } });

        Assert.DoesNotContain("SEGREDO", texto);
        Assert.DoesNotContain(c.Chave.Segredo, texto);
        Assert.Equal("Imagem[9 bytes]", Imagem.DeBytes(ImagemA).ToString());
    }
}
