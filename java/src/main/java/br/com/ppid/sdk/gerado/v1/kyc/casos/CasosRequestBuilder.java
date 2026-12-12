package br.com.ppid.sdk.gerado.v1.kyc.casos;

import br.com.ppid.sdk.gerado.models.CasosListaDto;
import br.com.ppid.sdk.gerado.models.CreateKycCaseDto;
import br.com.ppid.sdk.gerado.models.KycCaseLinkDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.kyc.casos.item.CasosItemRequestBuilder;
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
 * Builds and executes requests for operations under /v1/kyc/casos
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasosRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.kyc.casos.item collection
     * @param id `kyc_`; qualquer outro valor  o mesmo 404 de inexistente.
     * @return a {@link CasosItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CasosItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new CasosItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CasosRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CasosRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/casos{?ate*,coleta*,cpf*,cursor*,decisao*,desde*,limite*,referenciaExterna*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CasosRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CasosRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/casos{?ate*,coleta*,cpf*,cursor*,decisao*,desde*,limite*,referenciaExterna*}", rawUrl);
    }
    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     * @return a {@link CasosListaDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CasosListaDto get() {
        return get(null);
    }
    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CasosListaDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public CasosListaDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, CasosListaDto::createFromDiscriminatorValue);
    }
    /**
     * Sandbox ou produo pela habilitao ativa do produto do template no ambiente da credencial; sem ela  404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param body The request body
     * @return a {@link KycCaseLinkDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 402 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 409 status code
     * @throws ProblemDto When receiving a 422 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public KycCaseLinkDto post(@jakarta.annotation.Nonnull final CreateKycCaseDto body) {
        return post(body, null);
    }
    /**
     * Sandbox ou produo pela habilitao ativa do produto do template no ambiente da credencial; sem ela  404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link KycCaseLinkDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 402 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 409 status code
     * @throws ProblemDto When receiving a 422 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public KycCaseLinkDto post(@jakarta.annotation.Nonnull final CreateKycCaseDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("402", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("409", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("422", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, KycCaseLinkDto::createFromDiscriminatorValue);
    }
    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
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
     * Sandbox ou produo pela habilitao ativa do produto do template no ambiente da credencial; sem ela  404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateKycCaseDto body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Sandbox ou produo pela habilitao ativa do produto do template no ambiente da credencial; sem ela  404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateKycCaseDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CasosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CasosRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CasosRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Admisso at (exclusivo); RFC 3339 com zona.
         */
        @jakarta.annotation.Nullable
        public String ate;
        @jakarta.annotation.Nullable
        public GetColetaQueryParameterType coleta;
        /**
         * CPF da pessoa informada na admisso (igualdade), com ou sem pontuao (`123.456.789-09` ou `12345678909`); exige dgitos verificadores vlidos. S filtra: a resposta nunca traz o CPF.
         */
        @jakarta.annotation.Nullable
        public String cpf;
        /**
         * `proximoCursor` da pgina anterior (opaco).
         */
        @jakarta.annotation.Nullable
        public String cursor;
        @jakarta.annotation.Nullable
        public GetDecisaoQueryParameterType decisao;
        /**
         * Admisso a partir de (inclusive); RFC 3339 com zona.
         */
        @jakarta.annotation.Nullable
        public String desde;
        @jakarta.annotation.Nullable
        public Double limite;
        /**
         * Referncia do Cliente informada na admisso (igualdade).
         */
        @jakarta.annotation.Nullable
        public String referenciaExterna;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("coleta", coleta);
            allQueryParams.put("decisao", decisao);
            allQueryParams.put("ate", ate);
            allQueryParams.put("cpf", cpf);
            allQueryParams.put("cursor", cursor);
            allQueryParams.put("desde", desde);
            allQueryParams.put("limite", limite);
            allQueryParams.put("referenciaExterna", referenciaExterna);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
