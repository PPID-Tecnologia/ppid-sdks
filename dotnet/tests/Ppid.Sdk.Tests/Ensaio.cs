using System.Collections.Concurrent;
using System.Security.Cryptography;
using System.Text;
using Microsoft.AspNetCore.Builder;
using Microsoft.AspNetCore.Hosting;
using Microsoft.AspNetCore.Http;
using Microsoft.Extensions.Hosting;
using Microsoft.Extensions.Logging;
using Ppid.Sdk.Nucleo;

namespace Ppid.Sdk.Tests;

/// <summary>Servidor de ensaio local (Kestrel em porta 0, HTTP de verdade) e utilidades dos testes do núcleo.</summary>
internal sealed class Ensaio : IAsyncDisposable
{
    public const string CaminhoToken = "/v1/oauth/token";

    /// <summary>Uma chamada recebida.</summary>
    public sealed record Chamada(string Metodo, string Caminho, IReadOnlyDictionary<string, string> Cabecalhos, string Corpo, long ChegouEm)
    {
        public string? Cabecalho(string nome) => Cabecalhos.TryGetValue(nome, out var v) ? v : null;
    }

    public enum Acao
    {
        Responder,
        Desconectar,
        SemResposta,
    }

    /// <summary>O que o servidor devolve.</summary>
    public sealed class Resposta
    {
        public int Status { get; init; } = 200;
        public string Corpo { get; init; } = "";
        public byte[]? Bytes { get; init; }
        public string ContentType { get; init; } = "application/json";
        public Dictionary<string, string> Cabecalhos { get; } = new();
        public Acao Acao { get; init; } = Acao.Responder;
        public int AtrasoMs { get; init; }
        public int AtrasoCorpoMs { get; init; }

        public Resposta Com(string nome, string valor)
        {
            Cabecalhos[nome] = valor;
            return this;
        }
    }

    /// <summary>Decide a resposta; <c>n</c> é a posição (a partir de 0) desta chamada entre as de mesmo método e caminho.</summary>
    public delegate Resposta Manipulador(Chamada chamada, int n);

    private readonly WebApplication _app;
    private readonly ConcurrentQueue<Chamada> _chamadas = new();
    private readonly Dictionary<string, int> _contagem = new();

    public string Url { get; }

    public Ensaio(Manipulador manipulador)
    {
        var b = WebApplication.CreateSlimBuilder();
        b.Logging.ClearProviders();
        b.WebHost.UseUrls("http://127.0.0.1:0");
        _app = b.Build();
        _app.Run(async ctx =>
        {
            string corpo;
            using (var leitor = new StreamReader(ctx.Request.Body, Encoding.UTF8))
            {
                corpo = await leitor.ReadToEndAsync();
            }
            var cab = ctx.Request.Headers.ToDictionary(h => h.Key, h => h.Value.ToString(), StringComparer.OrdinalIgnoreCase);
            var c = new Chamada(ctx.Request.Method, ctx.Request.Path.Value ?? "/", cab, corpo, DateTimeOffset.UtcNow.ToUnixTimeMilliseconds());
            int n;
            lock (_contagem)
            {
                _chamadas.Enqueue(c);
                var chave = c.Metodo + " " + c.Caminho;
                _contagem.TryGetValue(chave, out n);
                _contagem[chave] = n + 1;
            }
            var r = manipulador(c, n);
            if (r.AtrasoMs > 0)
            {
                await Task.Delay(r.AtrasoMs, ctx.RequestAborted);
            }
            switch (r.Acao)
            {
                case Acao.Desconectar:
                    ctx.Abort();
                    return;
                case Acao.SemResposta:
                    try
                    {
                        await Task.Delay(Timeout.Infinite, ctx.RequestAborted);
                    }
                    catch (OperationCanceledException)
                    {
                    }
                    return;
            }
            ctx.Response.StatusCode = r.Status;
            ctx.Response.ContentType = r.ContentType;
            foreach (var (k, v) in r.Cabecalhos)
            {
                ctx.Response.Headers[k] = v;
            }
            if (r.AtrasoCorpoMs > 0)
            {
                await ctx.Response.Body.FlushAsync();
                await Task.Delay(r.AtrasoCorpoMs, ctx.RequestAborted);
            }
            if (r.Bytes is not null)
            {
                await ctx.Response.Body.WriteAsync(r.Bytes);
                return;
            }
            await ctx.Response.WriteAsync(r.Corpo);
        });
        _app.Start();
        Url = _app.Urls.First();
    }

    public IReadOnlyList<Chamada> Chamadas => _chamadas.ToArray();

    public List<Chamada> DoCaminho(string metodo, string caminho) =>
        _chamadas.Where(c => c.Metodo == metodo && c.Caminho == caminho).ToList();

    public async ValueTask DisposeAsync()
    {
        await _app.StopAsync(TimeSpan.FromMilliseconds(200));
        await _app.DisposeAsync();
    }

    // ---- respostas ----

    public static Resposta Json(int status, string corpo) => new() { Status = status, Corpo = corpo };

    public static Resposta Problema(int status, string camposExtras = "")
    {
        var extras = string.IsNullOrEmpty(camposExtras) ? "" : "," + camposExtras;
        return new Resposta
        {
            Status = status,
            ContentType = "application/problem+json",
            Corpo = $"{{\"type\":\"about:blank\",\"title\":\"Erro {status}\",\"status\":{status}{extras}}}",
        };
    }

    public static Resposta TokenOk(int n, int expiresIn) =>
        Json(200, $"{{\"access_token\":\"tok-{n}\",\"token_type\":\"Bearer\",\"expires_in\":{expiresIn}}}");

    public static Resposta Desconectar() => new() { Acao = Acao.Desconectar };

    public static Resposta SemResposta() => new() { Acao = Acao.SemResposta };

    // ---- chave de teste ----

    /// <summary>Chave de teste; o <c>ToString</c> não a revela.</summary>
    public sealed class ChaveDeTeste
    {
        public required string Chave { get; init; }
        public required string ClientId { get; init; }
        public required string Segredo { get; init; }
        public override string ToString() => "ChaveDeTeste[…]";
    }

    private const string Crockford = "0123456789abcdefghjkmnpqrstvwxyz";

    private static string Aleatorio(int tamanho)
    {
        var sb = new StringBuilder();
        for (var i = 0; i < tamanho; i++)
        {
            sb.Append(Crockford[RandomNumberGenerator.GetInt32(32)]);
        }
        return sb.ToString();
    }

    private static uint Crc32(byte[] dados)
    {
        var c = 0xFFFFFFFFu;
        foreach (var b in dados)
        {
            c ^= b;
            for (var k = 0; k < 8; k++)
            {
                c = (c & 1) != 0 ? 0xEDB88320u ^ (c >> 1) : c >> 1;
            }
        }
        return c ^ 0xFFFFFFFFu;
    }

    /// <summary>Chave válida (forma e CRC32 conferidos) para os testes.</summary>
    public static ChaveDeTeste GerarChave(string ambiente)
    {
        var id = Aleatorio(26);
        var segredo = Aleatorio(52);
        var cabeca = (ambiente == "sandbox" ? "sbx" : "live") + "_key_" + id + "_" + segredo;
        var soma = Crc32(Encoding.ASCII.GetBytes(cabeca));
        var c = new char[7];
        for (var i = 6; i >= 0; i--)
        {
            c[i] = Crockford[(int)(soma % 32)];
            soma /= 32;
        }
        return new ChaveDeTeste { Chave = cabeca + "_" + new string(c), ClientId = "apk_" + id, Segredo = segredo };
    }

    // ---- relógio ----

    /// <summary>Relógio de mentira: <c>Dormir</c> só avança o tempo e anota a espera.</summary>
    public sealed class RelogioFalso : IRelogio
    {
        private long _instante = DateTimeOffset.Parse("2026-12-02T12:00:00Z").ToUnixTimeMilliseconds();
        public ConcurrentQueue<long> Esperas { get; } = new();

        public long Agora() => Interlocked.Read(ref _instante);

        public Task Dormir(long ms, CancellationToken ct)
        {
            ct.ThrowIfCancellationRequested();
            Esperas.Enqueue(ms);
            Interlocked.Add(ref _instante, ms);
            return Task.CompletedTask;
        }

        public void Avancar(long ms) => Interlocked.Add(ref _instante, ms);
    }
}
