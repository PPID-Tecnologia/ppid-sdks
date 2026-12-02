package br.com.ppid.sdk.gerado.v1.biometria;

import br.com.ppid.sdk.gerado.v1.biometria.operacoes.OperacoesRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/biometria
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BiometriaRequestBuilder extends BaseRequestBuilder {
    /**
     * The operacoes property
     * @return a {@link OperacoesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OperacoesRequestBuilder operacoes() {
        return new OperacoesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link BiometriaRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BiometriaRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/biometria", pathParameters);
    }
    /**
     * Instantiates a new {@link BiometriaRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BiometriaRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/biometria", rawUrl);
    }
}
