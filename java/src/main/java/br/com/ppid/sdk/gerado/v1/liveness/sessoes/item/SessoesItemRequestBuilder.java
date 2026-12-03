package br.com.ppid.sdk.gerado.v1.liveness.sessoes.item;

import br.com.ppid.sdk.gerado.models.LivenessResultDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.liveness.sessoes.item.relatoriopdf.RelatorioPdfRequestBuilder;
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
 * Builds and executes requests for operations under /v1/liveness/sessoes/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SessoesItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The relatorioPdf property
     * @return a {@link RelatorioPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RelatorioPdfRequestBuilder relatorioPdf() {
        return new RelatorioPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link SessoesItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/liveness/sessoes/{id}{?incluirEvidencias*}", pathParameters);
    }
    /**
     * Instantiates a new {@link SessoesItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/liveness/sessoes/{id}{?incluirEvidencias*}", rawUrl);
    }
    /**
     * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
     * @return a {@link LivenessResultDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public LivenessResultDto get() {
        return get(null);
    }
    /**
     * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link LivenessResultDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public LivenessResultDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, LivenessResultDto::createFromDiscriminatorValue);
    }
    /**
     * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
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
     * @return a {@link SessoesItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SessoesItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SessoesItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Devolve URLs assinadas dos quadros-chave (exige tambm `evidencia_biometrica:ler`).
         */
        @jakarta.annotation.Nullable
        public GetIncluirEvidenciasQueryParameterType incluirEvidencias;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("incluirEvidencias", incluirEvidencias);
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
