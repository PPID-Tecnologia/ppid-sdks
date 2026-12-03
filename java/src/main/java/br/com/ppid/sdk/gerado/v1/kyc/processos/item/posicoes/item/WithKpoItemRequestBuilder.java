package br.com.ppid.sdk.gerado.v1.kyc.processos.item.posicoes.item;

import br.com.ppid.sdk.gerado.v1.kyc.processos.item.posicoes.item.sessoes.SessoesRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/posicoes/{kpo}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithKpoItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The sessoes property
     * @return a {@link SessoesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SessoesRequestBuilder sessoes() {
        return new SessoesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithKpoItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithKpoItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/posicoes/{kpo}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithKpoItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithKpoItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/posicoes/{kpo}", rawUrl);
    }
}
