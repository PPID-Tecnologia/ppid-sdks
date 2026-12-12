using System.Text.Json;
using Ppid.Sdk;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Produtos;
using Xunit;

namespace Ppid.Sdk.E2E;

/// <summary>
/// Ambiente do e2e: lê e valida as variáveis. Faltou alguma ⇒ lança, e todos os testes da classe FALHAM
/// (nunca são ignorados). Jamais imprime a chave.
/// </summary>
public sealed class AmbienteE2E : IDisposable
{
    private static readonly string[] Obrigatorias = { "PPID_SDK_TEST_KEY", "PPID_SDK_TEST_PRODUTO", "PPID_SDK_TEST_ENTRADAS" };

    public PpidClient Cliente { get; }
    public string ProdutoId { get; }
    public Dictionary<string, object?> Entradas { get; }

    public AmbienteE2E()
    {
        var faltando = Obrigatorias.Where(n => string.IsNullOrWhiteSpace(Environment.GetEnvironmentVariable(n))).ToList();
        if (faltando.Count > 0)
        {
            throw new InvalidOperationException(
                "e2e na sandbox: faltam variáveis de ambiente: " + string.Join(", ", faltando) + ". " +
                "Defina PPID_SDK_TEST_KEY (chave sbx_key_ do tenant dedicado), PPID_SDK_TEST_PRODUTO (prd_…) e " +
                "PPID_SDK_TEST_ENTRADAS (JSON das entradas do produto). O e2e não é ignorado sem elas: falha.");
        }
        var chave = Environment.GetEnvironmentVariable("PPID_SDK_TEST_KEY")!.Trim();
        if (!chave.StartsWith("sbx_key_", StringComparison.Ordinal))
        {
            // Nunca imprime a chave. Só a sandbox é aceita.
            throw new InvalidOperationException(
                "e2e na sandbox: PPID_SDK_TEST_KEY precisa ser uma chave sbx_key_ (chaves de produção são recusadas).");
        }
        JsonElement json;
        try
        {
            json = JsonDocument.Parse(Environment.GetEnvironmentVariable("PPID_SDK_TEST_ENTRADAS")!).RootElement.Clone();
        }
        catch (JsonException)
        {
            throw new InvalidOperationException("e2e na sandbox: PPID_SDK_TEST_ENTRADAS não é um JSON válido.");
        }
        if (json.ValueKind != JsonValueKind.Object)
        {
            throw new InvalidOperationException("e2e na sandbox: PPID_SDK_TEST_ENTRADAS deve ser um objeto JSON.");
        }
        Entradas = json.EnumerateObject().ToDictionary(p => p.Name, p => (object?)p.Value.Clone());
        ProdutoId = Environment.GetEnvironmentVariable("PPID_SDK_TEST_PRODUTO")!.Trim();
        Cliente = new PpidClient(new PpidClientOptions { Chave = chave });
    }

    public void Dispose() => Cliente.Dispose();
}

/// <summary>
/// e2e na sandbox da PPID (tenant dedicado). Roda com <c>dotnet test tests/Ppid.Sdk.E2E</c>.
/// Variáveis obrigatórias: PPID_SDK_TEST_KEY, PPID_SDK_TEST_PRODUTO e PPID_SDK_TEST_ENTRADAS.
/// </summary>
public class SandboxE2E : IClassFixture<AmbienteE2E>
{
    private readonly AmbienteE2E _amb;

    public SandboxE2E(AmbienteE2E amb)
    {
        _amb = amb;
    }

    private PpidClient Cliente => _amb.Cliente;

    /// <summary>Sobe a partir do binário até achar contrato/fixtures (independe do diretório de trabalho).</summary>
    private static byte[] Fixture(string nome)
    {
        var dir = new DirectoryInfo(AppContext.BaseDirectory);
        while (dir is not null)
        {
            var caminho = Path.Combine(dir.FullName, "contrato", "fixtures", nome);
            if (File.Exists(caminho))
            {
                return File.ReadAllBytes(caminho);
            }
            dir = dir.Parent;
        }
        throw new FileNotFoundException($"fixture {nome} não encontrada: contrato/fixtures acima de {AppContext.BaseDirectory}");
    }

    private CriarDossieParametros Criar(string? chaveIdempotencia = null) => new()
    {
        ProdutoId = _amb.ProdutoId,
        Entradas = _amb.Entradas,
        CenarioSandbox = "completo",
        ChaveIdempotencia = chaveIdempotencia,
    };

    [Fact]
    public async Task E1_whoami()
    {
        Assert.Equal("sandbox", Cliente.Ambiente);
        var quem = await Cliente.Api.V1.Whoami.GetAsync();
        Assert.NotNull(quem);
        Assert.Equal(WhoAmIDto_environment.Sandbox, quem.Environment);
        Assert.False(string.IsNullOrWhiteSpace(quem.TenantId));
    }

    [Fact]
    public async Task E2_dossie_completo()
    {
        var r = await Cliente.Dossies.CriarEAguardarResultadoAsync(Criar());
        Assert.Equal(DossierDto_outcome.Complete, r.Dossie.Outcome);
        Assert.NotNull(r.Resultado);
    }

    [Fact]
    public async Task E3_facematch_match()
    {
        var r = await Cliente.Facematch.VerificarAsync(new VerificarFacematchParametros
        {
            Documento = Fixture("documento-sintetico.jpg"),
            Selfie = Fixture("rosto-sintetico.jpg"),
            CenarioSandbox = "match",
        });
        Assert.Equal(FacematchResultDto_estado.Concluida, r.Estado);
        Assert.Equal("match", r.Cenario);
    }

    [Fact]
    public async Task E4_liveness_passiva_aprovada()
    {
        var r = await Cliente.LivenessPassiva.VerificarAsync(new VerificarLivenessPassivaParametros
        {
            Imagem = Fixture("rosto-sintetico.jpg"),
            CenarioSandbox = "aprovada",
        });
        Assert.Equal(LivenessPassivaResultadoDto_estado.Concluida, r.Estado);
    }

    [Fact]
    public async Task E5_liveness_ativa_abre_sessao()
    {
        var sessao = await Cliente.Liveness.AbrirSessaoAsync(new AbrirSessaoLivenessParametros { CenarioSandbox = "aprovada" });
        Assert.StartsWith("https://", sessao.CaptureUrl, StringComparison.Ordinal);
        Assert.False(string.IsNullOrWhiteSpace(sessao.Id));
        Assert.NotEqual(default, sessao.ExpiraEm);

        var lida = await Cliente.Liveness.ObterAsync(sessao.Id);
        // Estado ausente tornaria a asserção abaixo um falso positivo: exige um estado conhecido.
        Assert.NotNull(lida.Estado);
        // Ainda não foi capturada: sem estado final.
        var finais = new[]
        {
            LivenessResultDto_estado.Aprovada, LivenessResultDto_estado.Reprovada, LivenessResultDto_estado.Inconclusiva,
            LivenessResultDto_estado.Expirada, LivenessResultDto_estado.Cancelada, LivenessResultDto_estado.Falha_tecnica,
        };
        Assert.DoesNotContain(lida.Estado!.Value, finais);
    }

    [Fact]
    public async Task E7_liveness_passiva_abre_captura()
    {
        var aberta = await Cliente.LivenessPassiva.AbrirCapturaAsync(new AbrirCapturaLivenessPassivaParametros { CenarioSandbox = "aprovada" });
        // Sem imprimir a URL: o token de captura está no fragmento.
        Assert.True(aberta.CaptureUrl.StartsWith("https://", StringComparison.Ordinal), "A CaptureUrl não começa com https://.");
        Assert.True(aberta.CaptureUrl.Contains("#t=", StringComparison.Ordinal), "A CaptureUrl não traz o fragmento #t=.");
        Assert.False(string.IsNullOrWhiteSpace(aberta.Id));
        Assert.NotEqual(default, aberta.ExpiraEm);

        var lida = await Cliente.LivenessPassiva.ObterAsync(aberta.Id);
        // Ninguém capturou ainda: a operação espera o envio da página.
        Assert.Equal(LivenessPassivaResultadoDto_estado.Aguardando_envio, lida.Estado);
    }

    [Fact]
    public async Task E6_idempotencia()
    {
        var chave = Guid.NewGuid().ToString();
        var a = await Cliente.Dossies.CriarAsync(Criar(chave));
        var b = await Cliente.Dossies.CriarAsync(Criar(chave));
        Assert.False(string.IsNullOrEmpty(a.Id));
        Assert.Equal(a.Id, b.Id);
    }
}
