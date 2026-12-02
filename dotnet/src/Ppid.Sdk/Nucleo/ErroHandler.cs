namespace Ppid.Sdk.Nucleo;

/// <summary>
/// O mais externo da cadeia: resposta de erro (≥ 400, depois das retentativas) vira <see cref="PpidError"/> a partir
/// do <c>problem+json</c>. Vale igual para as fachadas e para chamadas cruas por <c>cliente.Api</c>, inclusive
/// 413/502, que não têm mapeamento gerado.
/// </summary>
internal sealed class ErroHandler : DelegatingHandler
{
    private readonly IPpidLogger? _logger;

    public ErroHandler(IPpidLogger? logger)
    {
        _logger = logger;
    }

    protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
    {
        var resposta = await base.SendAsync(request, cancellationToken).ConfigureAwait(false);
        if ((int)resposta.StatusCode < 400)
        {
            return resposta;
        }
        string texto;
        using (resposta)
        {
            try
            {
                texto = await resposta.Content.ReadAsStringAsync(cancellationToken).ConfigureAwait(false);
            }
            catch (Exception e) when (e is HttpRequestException or IOException)
            {
                texto = "";
            }
        }
        var erro = PpidError.DeProblema((int)resposta.StatusCode, texto);
        Requisicao.Log(_logger, "warn", "http.erro", new Dictionary<string, object?>
        {
            ["metodo"] = request.Method.Method,
            ["caminho"] = Requisicao.Caminho(request),
            ["status"] = erro.Status,
            ["code"] = erro.Code,
            ["correlationId"] = erro.CorrelationId,
        });
        throw erro;
    }

    public override string ToString() => "ErroHandler";
}
