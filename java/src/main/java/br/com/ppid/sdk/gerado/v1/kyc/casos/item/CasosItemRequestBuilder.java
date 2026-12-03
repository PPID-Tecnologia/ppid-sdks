package br.com.ppid.sdk.gerado.v1.kyc.casos.item;

import br.com.ppid.sdk.gerado.models.CasoDetalheDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.kyc.casos.item.link.LinkRequestBuilder;
import br.com.ppid.sdk.gerado.v1.kyc.casos.item.reabrir.ReabrirRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/kyc/casos/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasosItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The link property
     * @return a {@link LinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LinkRequestBuilder link() {
        return new LinkRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reabrir property
     * @return a {@link ReabrirRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReabrirRequestBuilder reabrir() {
        return new ReabrirRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link CasosItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CasosItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/casos/{id}{?evidencias*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CasosItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CasosItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/casos/{id}{?evidencias*}", rawUrl);
    }
    /**
     * Um caso de KYC do ambiente da credencial, com verificaes, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, tambm a leitura completa do OCR)
     * @return a {@link CasoDetalheDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDto get() {
        return get(null);
    }
    /**
     * Um caso de KYC do ambiente da credencial, com verificaes, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, tambm a leitura completa do OCR)
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CasoDetalheDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CasoDetalheDto::createFromDiscriminatorValue);
    }
    /**
     * Um caso de KYC do ambiente da credencial, com verificaes, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, tambm a leitura completa do OCR)
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Um caso de KYC do ambiente da credencial, com verificaes, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, tambm a leitura completa do OCR)
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CasosItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CasosItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CasosItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Um caso de KYC do ambiente da credencial, com verificaes, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, tambm a leitura completa do OCR)
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Sob demanda: `documento` (exige `evidencia_documento:ler`) devolve as imagens por URL assinada e os dados extrados do documento; `biometria` (exige `evidencia_biometrica:ler`) a auditoria da Liveness com os quadros-chave.
         */
        @jakarta.annotation.Nullable
        public GetEvidenciasQueryParameterType evidencias;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("evidencias", evidencias);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
}
