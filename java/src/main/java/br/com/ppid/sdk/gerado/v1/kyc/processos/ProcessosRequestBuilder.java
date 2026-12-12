package br.com.ppid.sdk.gerado.v1.kyc.processos;

import br.com.ppid.sdk.gerado.models.AdmitirProcessoDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ProcessoAdmitidoDto;
import br.com.ppid.sdk.gerado.models.ProcessoListaDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.kyc.processos.item.ProcessosItemRequestBuilder;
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
 * Builds and executes requests for operations under /v1/kyc/processos
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProcessosRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.kyc.processos.item collection
     * @param id Unique identifier of the item
     * @return a {@link ProcessosItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProcessosItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new ProcessosItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ProcessosRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ProcessosRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos{?cpf*,cursor*,estado*,limit*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ProcessosRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ProcessosRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/kyc/processos{?cpf*,cursor*,estado*,limit*}", rawUrl);
    }
    /**
     * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
     * @return a {@link ProcessoListaDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public ProcessoListaDto get() {
        return get(null);
    }
    /**
     * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ProcessoListaDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public ProcessoListaDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ProcessoListaDto::createFromDiscriminatorValue);
    }
    /**
     * Reserva o total da admisso (base mais as pessoas alm das includas, por vaga) e abre uma posio por pessoa declarada. Produto sem habilitao ativa no ambiente da credencial  404 RESOURCE_NOT_FOUND.
     * @param body The request body
     * @return a {@link ProcessoAdmitidoDto}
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
    public ProcessoAdmitidoDto post(@jakarta.annotation.Nonnull final AdmitirProcessoDto body) {
        return post(body, null);
    }
    /**
     * Reserva o total da admisso (base mais as pessoas alm das includas, por vaga) e abre uma posio por pessoa declarada. Produto sem habilitao ativa no ambiente da credencial  404 RESOURCE_NOT_FOUND.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ProcessoAdmitidoDto}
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
    public ProcessoAdmitidoDto post(@jakarta.annotation.Nonnull final AdmitirProcessoDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ProcessoAdmitidoDto::createFromDiscriminatorValue);
    }
    /**
     * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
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
     * Reserva o total da admisso (base mais as pessoas alm das includas, por vaga) e abre uma posio por pessoa declarada. Produto sem habilitao ativa no ambiente da credencial  404 RESOURCE_NOT_FOUND.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AdmitirProcessoDto body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Reserva o total da admisso (base mais as pessoas alm das includas, por vaga) e abre uma posio por pessoa declarada. Produto sem habilitao ativa no ambiente da credencial  404 RESOURCE_NOT_FOUND.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AdmitirProcessoDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link ProcessosRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProcessosRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ProcessosRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * CPF da pessoa de alguma posio (igualdade), com ou sem pontuao (`123.456.789-09` ou `12345678909`); exige dgitos verificadores vlidos. Casa pelo digest gravado na posio; s filtra, a resposta nunca traz o CPF. Processo concludo j teve o digest descartado e no aparece por este filtro.
         */
        @jakarta.annotation.Nullable
        public String cpf;
        /**
         * `nextCursor` da pgina anterior.
         */
        @jakarta.annotation.Nullable
        public String cursor;
        /**
         * S os processos neste estado.
         */
        @jakarta.annotation.Nullable
        public GetEstadoQueryParameterType estado;
        /**
         * Itens por pgina (padro e mximo configurados).
         */
        @jakarta.annotation.Nullable
        public String limit;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("estado", estado);
            allQueryParams.put("cpf", cpf);
            allQueryParams.put("cursor", cursor);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
