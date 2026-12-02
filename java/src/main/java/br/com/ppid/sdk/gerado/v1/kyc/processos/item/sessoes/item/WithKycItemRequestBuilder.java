package br.com.ppid.sdk.gerado.v1.kyc.processos.item.sessoes.item;

import br.com.ppid.sdk.gerado.v1.kyc.processos.item.sessoes.item.link.LinkRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/sessoes/{kyc}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithKycItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The link property
     * @return a {@link LinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LinkRequestBuilder link() {
        return new LinkRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithKycItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithKycItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/sessoes/{kyc}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithKycItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithKycItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos/{id}/sessoes/{kyc}", rawUrl);
    }
}
