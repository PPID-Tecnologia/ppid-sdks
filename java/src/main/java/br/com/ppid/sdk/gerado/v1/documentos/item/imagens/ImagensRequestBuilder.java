package br.com.ppid.sdk.gerado.v1.documentos.item.imagens;

import br.com.ppid.sdk.gerado.models.DocumentoDescartadoDto;
import br.com.ppid.sdk.gerado.models.DocumentoDesfechoDto;
import br.com.ppid.sdk.gerado.models.DocumentoEnvioDto;
import br.com.ppid.sdk.gerado.models.DocumentoResultadoDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/documentos/{id}/imagens
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImagensRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link ImagensRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ImagensRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentos/{id}/imagens", pathParameters);
    }
    /**
     * Instantiates a new {@link ImagensRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ImagensRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentos/{id}/imagens", rawUrl);
    }
    /**
     * Envia as imagens ou o PDF de um documento (token de envio da operao)
     * @param body The request body
     * @return a {@link ImagensPostResponse}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 409 status code
     * @throws ProblemDto When receiving a 410 status code
     * @throws ProblemDto When receiving a 413 status code
     * @throws ProblemDto When receiving a 422 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public ImagensPostResponse post(@jakarta.annotation.Nonnull final DocumentoEnvioDto body) {
        return post(body, null);
    }
    /**
     * Envia as imagens ou o PDF de um documento (token de envio da operao)
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ImagensPostResponse}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 409 status code
     * @throws ProblemDto When receiving a 410 status code
     * @throws ProblemDto When receiving a 413 status code
     * @throws ProblemDto When receiving a 422 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public ImagensPostResponse post(@jakarta.annotation.Nonnull final DocumentoEnvioDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("409", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("410", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("413", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("422", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, ImagensPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Envia as imagens ou o PDF de um documento (token de envio da operao)
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final DocumentoEnvioDto body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Envia as imagens ou o PDF de um documento (token de envio da operao)
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final DocumentoEnvioDto body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link ImagensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImagensRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ImagensRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link DocumentoDescartadoDto}, {@link DocumentoDesfechoDto}, {@link DocumentoResultadoDto}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ImagensPostResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DocumentoDescartadoDto}
         */
        private DocumentoDescartadoDto documentoDescartadoDto;
        /**
         * Composed type representation for type {@link DocumentoDesfechoDto}
         */
        private DocumentoDesfechoDto documentoDesfechoDto;
        /**
         * Composed type representation for type {@link DocumentoResultadoDto}
         */
        private DocumentoResultadoDto documentoResultadoDto;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ImagensPostResponse}
         */
        @jakarta.annotation.Nonnull
        public static ImagensPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ImagensPostResponse result = new ImagensPostResponse();
            final ParseNode mappingValueNode = parseNode.getChildNode("");
            if (mappingValueNode != null) {
                final String mappingValue = mappingValueNode.getStringValue();
            }
            return result;
        }
        /**
         * Gets the DocumentoDescartadoDto property value. Composed type representation for type {@link DocumentoDescartadoDto}
         * @return a {@link DocumentoDescartadoDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoDescartadoDto getDocumentoDescartadoDto() {
            return this.documentoDescartadoDto;
        }
        /**
         * Gets the DocumentoDesfechoDto property value. Composed type representation for type {@link DocumentoDesfechoDto}
         * @return a {@link DocumentoDesfechoDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoDesfechoDto getDocumentoDesfechoDto() {
            return this.documentoDesfechoDto;
        }
        /**
         * Gets the DocumentoResultadoDto property value. Composed type representation for type {@link DocumentoResultadoDto}
         * @return a {@link DocumentoResultadoDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoResultadoDto getDocumentoResultadoDto() {
            return this.documentoResultadoDto;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDocumentoDescartadoDto() != null) {
                return this.getDocumentoDescartadoDto().getFieldDeserializers();
            } else if (this.getDocumentoDesfechoDto() != null) {
                return this.getDocumentoDesfechoDto().getFieldDeserializers();
            } else if (this.getDocumentoResultadoDto() != null) {
                return this.getDocumentoResultadoDto().getFieldDeserializers();
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDocumentoDescartadoDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoDescartadoDto());
            } else if (this.getDocumentoDesfechoDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoDesfechoDto());
            } else if (this.getDocumentoResultadoDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoResultadoDto());
            }
        }
        /**
         * Sets the DocumentoDescartadoDto property value. Composed type representation for type {@link DocumentoDescartadoDto}
         * @param value Value to set for the DocumentoDescartadoDto property.
         */
        public void setDocumentoDescartadoDto(@jakarta.annotation.Nullable final DocumentoDescartadoDto value) {
            this.documentoDescartadoDto = value;
        }
        /**
         * Sets the DocumentoDesfechoDto property value. Composed type representation for type {@link DocumentoDesfechoDto}
         * @param value Value to set for the DocumentoDesfechoDto property.
         */
        public void setDocumentoDesfechoDto(@jakarta.annotation.Nullable final DocumentoDesfechoDto value) {
            this.documentoDesfechoDto = value;
        }
        /**
         * Sets the DocumentoResultadoDto property value. Composed type representation for type {@link DocumentoResultadoDto}
         * @param value Value to set for the DocumentoResultadoDto property.
         */
        public void setDocumentoResultadoDto(@jakarta.annotation.Nullable final DocumentoResultadoDto value) {
            this.documentoResultadoDto = value;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
