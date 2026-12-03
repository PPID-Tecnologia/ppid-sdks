package br.com.ppid.sdk.gerado.v1.biometria.operacoes;

import br.com.ppid.sdk.gerado.models.BiometricOperationListDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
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
 * Builds and executes requests for operations under /v1/biometria/operacoes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OperacoesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link OperacoesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OperacoesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/biometria/operacoes{?ate*,cursor*,de*,decisao*,estado*,limit*,produto*}", pathParameters);
    }
    /**
     * Instantiates a new {@link OperacoesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OperacoesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/biometria/operacoes{?ate*,cursor*,de*,decisao*,estado*,limit*,produto*}", rawUrl);
    }
    /**
     * Lista as operaes biomtricas (Liveness e FaceMatch) do ambiente da credencial
     * @return a {@link BiometricOperationListDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public BiometricOperationListDto get() {
        return get(null);
    }
    /**
     * Lista as operaes biomtricas (Liveness e FaceMatch) do ambiente da credencial
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link BiometricOperationListDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public BiometricOperationListDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, BiometricOperationListDto::createFromDiscriminatorValue);
    }
    /**
     * Lista as operaes biomtricas (Liveness e FaceMatch) do ambiente da credencial
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lista as operaes biomtricas (Liveness e FaceMatch) do ambiente da credencial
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
     * @return a {@link OperacoesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OperacoesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new OperacoesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lista as operaes biomtricas (Liveness e FaceMatch) do ambiente da credencial
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Admisso at (exclusivo); RFC 3339 com zona.
         */
        @jakarta.annotation.Nullable
        public String ate;
        /**
         * `nextCursor` da pgina anterior (opaco).
         */
        @jakarta.annotation.Nullable
        public String cursor;
        /**
         * Admisso a partir de (inclusive); RFC 3339 com zona.
         */
        @jakarta.annotation.Nullable
        public String de;
        /**
         * Desfecho do vocabulrio do produto (com `produto`, o dele).
         */
        @jakarta.annotation.Nullable
        public GetDecisaoQueryParameterType decisao;
        @jakarta.annotation.Nullable
        public GetEstadoQueryParameterType estado;
        @jakarta.annotation.Nullable
        public Double limit;
        @jakarta.annotation.Nullable
        public GetProdutoQueryParameterType produto;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("decisao", decisao);
            allQueryParams.put("estado", estado);
            allQueryParams.put("produto", produto);
            allQueryParams.put("ate", ate);
            allQueryParams.put("cursor", cursor);
            allQueryParams.put("de", de);
            allQueryParams.put("limit", limit);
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
