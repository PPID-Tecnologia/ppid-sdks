package br.com.ppid.sdk.gerado.v1.kyc;

import br.com.ppid.sdk.gerado.v1.kyc.casos.CasosRequestBuilder;
import br.com.ppid.sdk.gerado.v1.kyc.processos.ProcessosRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KycRequestBuilder extends BaseRequestBuilder {
    /**
     * The casos property
     * @return a {@link CasosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CasosRequestBuilder casos() {
        return new CasosRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The processos property
     * @return a {@link ProcessosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProcessosRequestBuilder processos() {
        return new ProcessosRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link KycRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public KycRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc", pathParameters);
    }
    /**
     * Instantiates a new {@link KycRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public KycRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc", rawUrl);
    }
}
