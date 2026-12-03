namespace Ppid.Sdk.Nucleo;

/// <summary>
/// <c>Idempotency-Key</c> (UUID v4) nos POST idempotentes que ainda não têm. Fica antes da retentativa, então
/// vale para todas as tentativas.
/// </summary>
internal sealed class IdempotenciaHandler : DelegatingHandler
{
    protected override Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
    {
        if (request.Method == HttpMethod.Post
            && !request.Headers.Contains("Idempotency-Key")
            && Operacoes.Idempotente("POST", Requisicao.Caminho(request)))
        {
            request.Headers.TryAddWithoutValidation("Idempotency-Key", Guid.NewGuid().ToString());
        }
        return base.SendAsync(request, cancellationToken);
    }

    public override string ToString() => "IdempotenciaHandler";
}
