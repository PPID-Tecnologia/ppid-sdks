namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Repete falha de rede, tempo esgotado e 429/502/503/504, respeitando <c>Retry-After</c> (segundos ou data HTTP)
/// ou, sem ele, backoff exponencial com jitter. POST só repete com <c>Idempotency-Key</c> ou na lista de repetição
/// segura; corpo de uma só vez (stream) nunca repete.
///
/// O prazo de cada tentativa vale até os cabeçalhos da resposta: o <see cref="CancellationTokenSource"/> da tentativa
/// é descartado assim que eles chegam, então um PDF que chega aos poucos não é cortado.
/// </summary>
internal sealed class RetentativaHandler : DelegatingHandler
{
    private readonly int _maxRetentativas;
    private readonly TimeSpan _timeout;
    private readonly IRelogio _relogio;
    private readonly IPpidLogger? _logger;

    public RetentativaHandler(int maxRetentativas, TimeSpan timeout, IRelogio relogio, IPpidLogger? logger)
    {
        _maxRetentativas = maxRetentativas;
        _timeout = timeout;
        _relogio = relogio;
        _logger = logger;
    }

    protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
    {
        var metodo = request.Method.Method;
        var caminho = Requisicao.Caminho(request);
        var naoIdempotente = metodo is "POST" or "PATCH";
        var umaVez = Requisicao.CorpoDeUmaVez(request);
        var repetivel = !umaVez
            && (!naoIdempotente || request.Headers.Contains("Idempotency-Key")
                || Operacoes.RepeticaoSeguraDe(metodo, caminho));
        var limite = repetivel ? _maxRetentativas : 0;
        // Corpo lido uma vez; cada tentativa sai de uma cópia, porque o .NET não reenvia a mesma mensagem.
        var corpo = repetivel ? await Requisicao.LerCorpo(request, cancellationToken).ConfigureAwait(false) : null;
        var timeoutMs = (long)_timeout.TotalMilliseconds;

        for (var tentativa = 0; ; tentativa++)
        {
            HttpResponseMessage resposta;
            var mensagem = repetivel ? Requisicao.Clonar(request, corpo) : request;
            try
            {
                using var prazo = CancellationTokenSource.CreateLinkedTokenSource(cancellationToken);
                prazo.CancelAfter(_timeout);
                resposta = await base.SendAsync(mensagem, prazo.Token).ConfigureAwait(false);
            }
            catch (OperationCanceledException) when (cancellationToken.IsCancellationRequested)
            {
                throw;
            }
            catch (Exception e) when (e is OperationCanceledException or HttpRequestException)
            {
                var tempo = e is OperationCanceledException;
                if (tentativa >= limite)
                {
                    throw PpidError.DeRede(tempo, timeoutMs, e);
                }
                var espera = RetryAfter.BackoffMs(tentativa);
                Registrar(metodo, caminho, tentativa, espera, "motivo", tempo ? "tempo" : "rede");
                await _relogio.Dormir(espera, cancellationToken).ConfigureAwait(false);
                continue;
            }
            var status = (int)resposta.StatusCode;
            if (!RetryAfter.EstadosRetentaveis.Contains(status) || tentativa >= limite)
            {
                return resposta;
            }
            var pedida = RetryAfter.De(resposta, _relogio.Agora());
            var esperaMs = pedida ?? RetryAfter.BackoffMs(tentativa);
            resposta.Dispose();
            Registrar(metodo, caminho, tentativa, esperaMs, "status", status);
            await _relogio.Dormir(esperaMs, cancellationToken).ConfigureAwait(false);
        }
    }

    private void Registrar(string metodo, string caminho, int tentativa, long espera, string chave, object valor) =>
        Requisicao.Log(_logger, "warn", "http.retentativa", new Dictionary<string, object?>
        {
            ["metodo"] = metodo,
            ["caminho"] = caminho,
            ["tentativa"] = tentativa + 1,
            [chave] = valor,
            ["esperaMs"] = espera,
        });

    public override string ToString() => "RetentativaHandler";
}
