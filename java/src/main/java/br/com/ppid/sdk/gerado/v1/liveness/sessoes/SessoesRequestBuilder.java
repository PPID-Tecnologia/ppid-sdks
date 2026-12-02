package br.com.ppid.sdk.gerado.v1.liveness.sessoes;

import br.com.ppid.sdk.gerado.models.LivenessSessionDto;
import br.com.ppid.sdk.gerado.models.OpenLivenessDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.liveness.sessoes.item.SessoesItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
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
 * Builds and executes requests for operations under /v1/liveness/sessoes
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SessoesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.liveness.sessoes.item collection
     * @param id Unique identifier of the item
     * @return a {@link SessoesItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SessoesItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new SessoesItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SessoesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/liveness/sessoes", pathParameters);
    }
    /**
     * Instantiates a new {@link SessoesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SessoesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/liveness/sessoes", rawUrl);
    }
    /**
     * Abre uma sesso de liveness: idempotente pela chave do ator no ambiente da credencial
     * @param body The request body
     * @return a {@link LivenessSessionDto}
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
    public LivenessSessionDto post(@jakarta.annotation.Nonnull final OpenLivenessDto body) {
        return post(body, null);
    }
    /**
     * Abre uma sesso de liveness: idempotente pela chave do ator no ambiente da credencial
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link LivenessSessionDto}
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
    public LivenessSessionDto post(@jakarta.annotation.Nonnull final OpenLivenessDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, LivenessSessionDto::createFromDiscriminatorValue);
    }
    /**
     * Abre uma sesso de liveness: idempotente pela chave do ator no ambiente da credencial
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final OpenLivenessDto body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Abre uma sesso de liveness: idempotente pela chave do ator no ambiente da credencial
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final OpenLivenessDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link SessoesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SessoesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SessoesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
