package br.com.ppid.sdk.gerado.v1.kyc.processos.item.sessoes;

import br.com.ppid.sdk.gerado.v1.kyc.processos.item.sessoes.item.WithKycItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/sessoes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SessoesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.kyc.processos.item.sessoes.item collection
     * @param kyc Unique identifier of the item
     * @return a {@link WithKycItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithKycItemRequestBuilder byKyc(@jakarta.annotation.Nonnull final String kyc) {
        Objects.requireNonNull(kyc);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("kyc", kyc);
        return new WithKycItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SessoesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/sessoes", pathParameters);
    }
    /**
     * Instantiates a new {@link SessoesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/sessoes", rawUrl);
    }
}
