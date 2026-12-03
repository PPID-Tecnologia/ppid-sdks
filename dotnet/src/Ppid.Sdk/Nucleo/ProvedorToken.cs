using System.Net;
using System.Net.Http.Headers;
using System.Text;
using System.Text.Json;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Troca a chave de API por um token de 60 s e o guarda; uma única troca em voo atende todas as chamadas
/// concorrentes. A troca usa um <see cref="HttpClient"/> próprio, fora da cadeia de handlers.
///
/// A chave não é guardada: só o cabeçalho <c>Basic</c> já montado, em campo privado, e <see cref="ToString"/>
/// não revela nada disso.
/// </summary>
internal sealed class ProvedorToken : IDisposable
{
    /// <summary>Renova quando faltar esta folga (ms) para o fim da validade.</summary>
    private const long FolgaRenovacaoMs = 10_000L;

    private sealed class TokenEmCache
    {
        public required string Valor { get; init; }
        public required long ExpiraEm { get; init; }
        public override string ToString() => "TokenEmCache[…]";
    }

    private readonly string _urlToken;
    private readonly string _basic;
    private readonly IRelogio _relogio;
    private readonly IPpidLogger? _logger;
    private readonly TimeSpan _timeout;
    private readonly int _maxRetentativas;
    private readonly HttpClient _http;

    private readonly object _trava = new();
    private TokenEmCache? _cache;
    private TaskCompletionSource<string>? _emVoo;

    /// <param name="transporte">
    /// Handler HTTP informado pelo cliente (proxy, CA, mTLS); não é descartado aqui. Sem ele, um
    /// <see cref="SocketsHttpHandler"/> próprio, sem redirecionamento nem cookies.
    /// </param>
    public ProvedorToken(string urlBase, Chave chaveLida, string chave, IRelogio relogio, IPpidLogger? logger,
        TimeSpan timeout, int maxRetentativas, HttpMessageHandler? transporte = null)
    {
        _urlToken = urlBase + "/v1/oauth/token";
        _basic = "Basic " + Convert.ToBase64String(Encoding.UTF8.GetBytes(chaveLida.ClientId + ":" + chave));
        _relogio = relogio;
        _logger = logger;
        _timeout = timeout;
        _maxRetentativas = maxRetentativas;
        // Sem redirecionamento nem cookies (no handler próprio); o prazo de cada tentativa é do CancellationTokenSource.
        _http = transporte is null
            ? new HttpClient(new SocketsHttpHandler { AllowAutoRedirect = false, UseCookies = false })
            : new HttpClient(transporte, disposeHandler: false);
        _http.Timeout = Timeout.InfiniteTimeSpan;
    }

    private string? Valido()
    {
        TokenEmCache? c;
        lock (_trava)
        {
            c = _cache;
        }
        return c is not null && _relogio.Agora() < c.ExpiraEm - FolgaRenovacaoMs ? c.Valor : null;
    }

    /// <summary>Token válido (renovado quando faltam ≤ 10 s). Falha de troca ⇒ <see cref="PpidError"/>.</summary>
    public async Task<string> Obter(CancellationToken ct)
    {
        while (true)
        {
            ct.ThrowIfCancellationRequested();
            var ok = Valido();
            if (ok is not null)
            {
                return ok;
            }
            TaskCompletionSource<string> futuro;
            var lider = false;
            lock (_trava)
            {
                if (_emVoo is null)
                {
                    _emVoo = new TaskCompletionSource<string>(TaskCreationOptions.RunContinuationsAsynchronously);
                    lider = true;
                }
                futuro = _emVoo;
            }
            if (lider)
            {
                try
                {
                    var token = await Trocar(ct).ConfigureAwait(false);
                    lock (_trava)
                    {
                        _emVoo = null;
                    }
                    futuro.SetResult(token);
                    return token;
                }
                catch (Exception e)
                {
                    lock (_trava)
                    {
                        _emVoo = null;
                    }
                    futuro.SetException(e);
                    _ = futuro.Task.Exception; // marca como observada: pode não haver seguidores
                    throw;
                }
            }
            try
            {
                return await futuro.Task.WaitAsync(ct).ConfigureAwait(false);
            }
            catch (OperationCanceledException) when (!ct.IsCancellationRequested)
            {
                // o líder foi cancelado; este chamador tenta por conta própria
            }
        }
    }

    /// <summary>
    /// Descarta o token em cache. Com <paramref name="token"/>, só descarta se ainda for esse (várias chamadas com
    /// 401 ao mesmo tempo provocam uma só nova troca).
    /// </summary>
    public void Invalidar(string? token = null)
    {
        lock (_trava)
        {
            var c = _cache;
            if (token is null || (c is not null && c.Valor == token))
            {
                _cache = null;
            }
        }
    }

    private void Log(string nivel, string evento, Dictionary<string, object?> dados) =>
        Requisicao.Log(_logger, nivel, evento, dados);

    private async Task<string> Trocar(CancellationToken ct)
    {
        var timeoutMs = (long)_timeout.TotalMilliseconds;
        for (var tentativa = 0; ; tentativa++)
        {
            var podeRepetir = tentativa < _maxRetentativas;
            using var pedido = new HttpRequestMessage(HttpMethod.Post, _urlToken)
            {
                Content = new FormUrlEncodedContent(new[] { new KeyValuePair<string, string>("grant_type", "client_credentials") }),
            };
            pedido.Headers.TryAddWithoutValidation("Authorization", _basic);
            pedido.Headers.Accept.Add(new MediaTypeWithQualityHeaderValue("application/json"));

            HttpStatusCode status;
            string texto;
            string? retryAfter;
            try
            {
                using var prazo = CancellationTokenSource.CreateLinkedTokenSource(ct);
                prazo.CancelAfter(_timeout);
                using var resposta = await _http.SendAsync(pedido, HttpCompletionOption.ResponseHeadersRead, prazo.Token)
                    .ConfigureAwait(false);
                status = resposta.StatusCode;
                retryAfter = resposta.Headers.TryGetValues("Retry-After", out var v) ? v.FirstOrDefault() : null;
                texto = await resposta.Content.ReadAsStringAsync(prazo.Token).ConfigureAwait(false);
            }
            catch (OperationCanceledException) when (ct.IsCancellationRequested)
            {
                throw;
            }
            catch (Exception e) when (e is OperationCanceledException or HttpRequestException)
            {
                var tempo = e is OperationCanceledException;
                if (!podeRepetir)
                {
                    throw PpidError.DeRede(tempo, timeoutMs, e);
                }
                var espera = RetryAfter.BackoffMs(tentativa);
                Log("warn", "http.retentativa", new Dictionary<string, object?>
                {
                    ["caminho"] = "/v1/oauth/token",
                    ["tentativa"] = tentativa + 1,
                    ["motivo"] = tempo ? "tempo" : "rede",
                    ["esperaMs"] = espera,
                });
                await _relogio.Dormir(espera, ct).ConfigureAwait(false);
                continue;
            }

            var codigo = (int)status;
            if (codigo is >= 200 and < 300)
            {
                return Guardar(codigo, texto);
            }
            if (RetryAfter.EstadosRetentaveis.Contains(codigo) && podeRepetir)
            {
                var espera = RetryAfter.Ler(retryAfter, _relogio.Agora()) ?? RetryAfter.BackoffMs(tentativa);
                Log("warn", "http.retentativa", new Dictionary<string, object?>
                {
                    ["caminho"] = "/v1/oauth/token",
                    ["tentativa"] = tentativa + 1,
                    ["status"] = codigo,
                    ["esperaMs"] = espera,
                });
                await _relogio.Dormir(espera, ct).ConfigureAwait(false);
                continue;
            }
            var erro = PpidError.DeProblema(codigo, texto);
            Log("warn", "http.erro", new Dictionary<string, object?>
            {
                ["caminho"] = "/v1/oauth/token",
                ["status"] = codigo,
                ["code"] = erro.Code,
            });
            throw erro;
        }
    }

    private string Guardar(int status, string texto)
    {
        string? token = null;
        long? expiresIn = null;
        try
        {
            using var doc = JsonDocument.Parse(texto);
            if (doc.RootElement.ValueKind == JsonValueKind.Object)
            {
                var o = doc.RootElement;
                if (o.TryGetProperty("access_token", out var a) && a.ValueKind == JsonValueKind.String)
                {
                    token = a.GetString();
                }
                if (o.TryGetProperty("expires_in", out var e) && e.ValueKind == JsonValueKind.Number
                    && e.TryGetInt64(out var segundos))
                {
                    expiresIn = segundos;
                }
            }
        }
        catch (JsonException)
        {
            // tratado abaixo como resposta inválida
        }
        if (string.IsNullOrEmpty(token) || expiresIn is null)
        {
            throw new PpidError(status, "RESPOSTA_INVALIDA", "Resposta de token inválida",
                "A troca de token não devolveu access_token e expires_in.", false);
        }
        // Mesma trava do Invalidar: um 401 atrasado não apaga o token recém-trocado.
        lock (_trava)
        {
            _cache = new TokenEmCache { Valor = token, ExpiraEm = _relogio.Agora() + expiresIn.Value * 1000L };
        }
        Log("debug", "token.trocado", new Dictionary<string, object?> { ["expiraEmSegundos"] = expiresIn.Value });
        return token;
    }

    /// <inheritdoc />
    public void Dispose() => _http.Dispose();

    /// <inheritdoc />
    public override string ToString() => "ProvedorToken[…]";
}
