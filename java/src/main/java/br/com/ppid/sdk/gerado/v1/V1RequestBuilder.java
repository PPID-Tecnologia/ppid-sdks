package br.com.ppid.sdk.gerado.v1;

import br.com.ppid.sdk.gerado.v1.biometria.BiometriaRequestBuilder;
import br.com.ppid.sdk.gerado.v1.documentos.DocumentosRequestBuilder;
import br.com.ppid.sdk.gerado.v1.documentoscopia.DocumentoscopiaRequestBuilder;
import br.com.ppid.sdk.gerado.v1.dossieresultados.DossieResultadosRequestBuilder;
import br.com.ppid.sdk.gerado.v1.dossies.DossiesRequestBuilder;
import br.com.ppid.sdk.gerado.v1.facematch.FacematchRequestBuilder;
import br.com.ppid.sdk.gerado.v1.kyc.KycRequestBuilder;
import br.com.ppid.sdk.gerado.v1.liveness.LivenessRequestBuilder;
import br.com.ppid.sdk.gerado.v1.livenesspassiva.LivenessPassivaRequestBuilder;
import br.com.ppid.sdk.gerado.v1.products.ProductsRequestBuilder;
import br.com.ppid.sdk.gerado.v1.whoami.WhoamiRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class V1RequestBuilder extends BaseRequestBuilder {
    /**
     * The biometria property
     * @return a {@link BiometriaRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BiometriaRequestBuilder biometria() {
        return new BiometriaRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The documentos property
     * @return a {@link DocumentosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentosRequestBuilder documentos() {
        return new DocumentosRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The documentoscopia property
     * @return a {@link DocumentoscopiaRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentoscopiaRequestBuilder documentoscopia() {
        return new DocumentoscopiaRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The dossieResultados property
     * @return a {@link DossieResultadosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DossieResultadosRequestBuilder dossieResultados() {
        return new DossieResultadosRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The dossies property
     * @return a {@link DossiesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DossiesRequestBuilder dossies() {
        return new DossiesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The facematch property
     * @return a {@link FacematchRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FacematchRequestBuilder facematch() {
        return new FacematchRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The kyc property
     * @return a {@link KycRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public KycRequestBuilder kyc() {
        return new KycRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The liveness property
     * @return a {@link LivenessRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LivenessRequestBuilder liveness() {
        return new LivenessRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The livenessPassiva property
     * @return a {@link LivenessPassivaRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LivenessPassivaRequestBuilder livenessPassiva() {
        return new LivenessPassivaRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The products property
     * @return a {@link ProductsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProductsRequestBuilder products() {
        return new ProductsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The whoami property
     * @return a {@link WhoamiRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhoamiRequestBuilder whoami() {
        return new WhoamiRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link V1RequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public V1RequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1", pathParameters);
    }
    /**
     * Instantiates a new {@link V1RequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public V1RequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1", rawUrl);
    }
}
