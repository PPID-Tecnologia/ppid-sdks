package br.com.ppid.sdk.gerado.v1.kyc.processos.item.posicoes;

import br.com.ppid.sdk.gerado.v1.kyc.processos.item.posicoes.item.WithKpoItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/posicoes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PosicoesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.kyc.processos.item.posicoes.item collection
     * @param kpo Unique identifier of the item
     * @return a {@link WithKpoItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithKpoItemRequestBuilder byKpo(@jakarta.annotation.Nonnull final String kpo) {
        Objects.requireNonNull(kpo);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("kpo", kpo);
        return new WithKpoItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link PosicoesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PosicoesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/posicoes", pathParameters);
    }
    /**
     * Instantiates a new {@link PosicoesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PosicoesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/posicoes", rawUrl);
    }
}
