using Microsoft.Kiota.Abstractions;
using Microsoft.Kiota.Http.HttpClientLibrary.Middleware.Options;
using Ppid.Sdk.Nucleo;

namespace Ppid.Sdk.Produtos;

/// <summary>
/// Laço de espera comum aos quatro <c>AguardarAsync</c>. Lê, confere se terminou e, se não, espera o
/// <c>Retry-After</c> da resposta (senão 2 s) sem passar do prazo; a última leitura acontece no prazo. Vencido o
/// prazo sem resultado final, lança <see cref="PpidTempoEsgotado"/> com o id da operação.
///
/// O <see cref="CancellationToken"/> do chamador e o prazo chegam à leitura em voo: cada leitura recebe um token
/// ligado ao do chamador e limitado pelo que resta do prazo. Cancelamento do chamador ⇒
/// <see cref="OperationCanceledException"/>.
/// </summary>
internal static class Aguardar
{
    /// <summary>Intervalo entre leituras quando o servidor não manda <c>Retry-After</c>.</summary>
    public static readonly TimeSpan IntervaloPadrao = TimeSpan.FromSeconds(2);

    // CancelAfter aceita no máximo int.MaxValue ms; prazos maiores que isso valem como esse teto por leitura.
    private const long MaxJanelaMs = int.MaxValue - 1;

    /// <summary>Tempo extra da última leitura, feita quando o prazo já acabou.</summary>
    public static readonly TimeSpan FolgaLeituraFinal = TimeSpan.FromSeconds(1);

    /// <summary>
    /// Uma leitura pela API Kiota (com token, retentativa e erros do núcleo). A opção de inspeção é a que devolve o
    /// <c>Retry-After</c> da resposta final, lido pelo <c>HeadersInspectionHandler</c> do Kiota: é o único caminho de
    /// leitura dos <c>AguardarAsync</c>.
    /// </summary>
    public delegate Task<T?> Leitor<T>(IRequestOption inspecao, CancellationToken ct) where T : class;

    /// <param name="propagacao">
    /// Fim da janela de propagação do id (criado por este cliente), ou nulo. Enquanto houver, um 404 na leitura é "a
    /// operação ainda não chegou ao KYC" e a leitura é repetida com o backoff curto de <see cref="Propagacao"/>.
    /// </param>
    public static async Task<T> Executar<T>(Leitor<T> ler, Func<T, bool> pronto, TimeSpan prazo, string operacaoId,
        IRelogio relogio, string operacao, CancellationToken ct, Func<long?>? propagacao = null) where T : class
    {
        if (prazo < TimeSpan.Zero)
        {
            throw new ArgumentOutOfRangeException(nameof(prazo), "O prazo não pode ser negativo.");
        }
        var prazoMs = (long)prazo.TotalMilliseconds;
        var limite = relogio.Agora() + prazoMs;
        var repeticoesPropagacao = 0;
        while (true)
        {
            ct.ThrowIfCancellationRequested();
            // A leitura é limitada pelo que resta do prazo; a final, já no prazo, ganha uma folga curta para não ser
            // abortada antes de responder.
            var restanteLeitura = limite - relogio.Agora();
            var janela = restanteLeitura > 0 ? TimeSpan.FromMilliseconds(Math.Min(restanteLeitura, MaxJanelaMs)) : FolgaLeituraFinal;
            T valor;
            long? retryAfterMs;
            try
            {
                (valor, retryAfterMs) = await LerComJanela(ler, relogio, operacao, janela, operacaoId, prazoMs, ct)
                    .ConfigureAwait(false);
            }
            catch (PpidError erro) when (Propagacao.NaoEncontrado(erro) && propagacao?.Invoke() is { } fimPropagacao)
            {
                var restantePrazo = limite - relogio.Agora();
                if (restantePrazo <= 0)
                {
                    throw new PpidTempoEsgotado(operacaoId, prazoMs);
                }
                var esperaPropagacao = Math.Min(Propagacao.Espera(repeticoesPropagacao++),
                    Math.Min(fimPropagacao - relogio.Agora(), restantePrazo));
                await relogio.Dormir(esperaPropagacao, ct).ConfigureAwait(false);
                continue;
            }
            if (pronto(valor))
            {
                return valor;
            }
            var restante = limite - relogio.Agora();
            if (restante <= 0)
            {
                throw new PpidTempoEsgotado(operacaoId, prazoMs);
            }
            var espera = retryAfterMs ?? (long)IntervaloPadrao.TotalMilliseconds;
            await relogio.Dormir(Math.Min(espera, restante), ct).ConfigureAwait(false);
        }
    }

    private static async Task<(T Valor, long? RetryAfterMs)> LerComJanela<T>(Leitor<T> ler, IRelogio relogio,
        string operacao, TimeSpan janela, string operacaoId, long prazoMs, CancellationToken ct) where T : class
    {
        using var janelaCts = CancellationTokenSource.CreateLinkedTokenSource(ct);
        janelaCts.CancelAfter(janela);
        var inspecao = new HeadersInspectionHandlerOption { InspectResponseHeaders = true };
        T? valor;
        try
        {
            valor = await ler(inspecao, janelaCts.Token).ConfigureAwait(false);
        }
        catch (OperationCanceledException) when (!ct.IsCancellationRequested && janelaCts.IsCancellationRequested)
        {
            throw new PpidTempoEsgotado(operacaoId, prazoMs);
        }
        if (valor is null)
        {
            throw new PpidError(0, "RESPOSTA_VAZIA", "Resposta vazia",
                $"A API não devolveu corpo na leitura de {operacao}.", false);
        }
        return (valor, RetryAfterDe(inspecao, relogio));
    }

    private static long? RetryAfterDe(HeadersInspectionHandlerOption inspecao, IRelogio relogio)
    {
        foreach (var (nome, valores) in inspecao.ResponseHeaders)
        {
            if (string.Equals(nome, "Retry-After", StringComparison.OrdinalIgnoreCase))
            {
                return RetryAfter.Ler(valores.FirstOrDefault(), relogio.Agora());
            }
        }
        return null;
    }
}
