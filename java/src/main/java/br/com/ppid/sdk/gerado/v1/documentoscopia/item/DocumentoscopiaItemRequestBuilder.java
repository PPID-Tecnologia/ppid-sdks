package br.com.ppid.sdk.gerado.v1.documentoscopia.item;

import br.com.ppid.sdk.gerado.models.DocumentoscopiaResultadoDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.documentoscopia.item.imagens.ImagensRequestBuilder;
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
 * Builds and executes requests for operations under /v1/documentoscopia/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The imagens property
     * @return a {@link ImagensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImagensRequestBuilder imagens() {
        return new ImagensRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link DocumentoscopiaItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentoscopiaItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentoscopia/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link DocumentoscopiaItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentoscopiaItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentoscopia/{id}", rawUrl);
    }
    /**
     * Resultado de uma documentoscopia
     * @return a {@link DocumentoscopiaResultadoDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDto get() {
        return get(null);
    }
    /**
     * Resultado de uma documentoscopia
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DocumentoscopiaResultadoDto}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDto get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, DocumentoscopiaResultadoDto::createFromDiscriminatorValue);
    }
    /**
     * Resultado de uma documentoscopia
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Resultado de uma documentoscopia
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link DocumentoscopiaItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentoscopiaItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DocumentoscopiaItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
