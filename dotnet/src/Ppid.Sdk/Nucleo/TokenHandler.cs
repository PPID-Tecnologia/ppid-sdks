using System.Net;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Põe <c>Authorization: Bearer</c> quando a requisição ainda não tem <c>Authorization</c> (o <c>uploadToken</c>
/// das rotas de envio vem de fora). 401 com o nosso token ⇒ invalida, troca e repete uma vez.
/// </summary>
internal sealed class TokenHandler : DelegatingHandler
{
    private readonly ProvedorToken _provedor;

    public TokenHandler(ProvedorToken provedor)
    {
        _provedor = provedor;
    }

    protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
    {
        if (request.Headers.Authorization is not null)
        {
            return await base.SendAsync(request, cancellationToken).ConfigureAwait(false);
        }
        var token = await _provedor.Obter(cancellationToken).ConfigureAwait(false);
        var umaVez = Requisicao.CorpoDeUmaVez(request);
        // Os handlers de baixo podem trocar o corpo (ex.: compressão): guarda o original para a repetição.
        var corpo = umaVez ? null : await Requisicao.LerCorpo(request, cancellationToken).ConfigureAwait(false);
        var modelo = umaVez ? null : Requisicao.Clonar(request, corpo);

        request.Headers.TryAddWithoutValidation("Authorization", "Bearer " + token);
        var resposta = await base.SendAsync(request, cancellationToken).ConfigureAwait(false);
        if (resposta.StatusCode != HttpStatusCode.Unauthorized || modelo is null)
        {
            modelo?.Dispose();
            return resposta;
        }
        resposta.Dispose();
        _provedor.Invalidar(token);
        var novo = await _provedor.Obter(cancellationToken).ConfigureAwait(false);
        modelo.Headers.TryAddWithoutValidation("Authorization", "Bearer " + novo);
        return await base.SendAsync(modelo, cancellationToken).ConfigureAwait(false);
    }

    public override string ToString() => "TokenHandler";
}
