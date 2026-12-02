package br.com.ppid.sdk.gerado.v1.documentos.item;

import br.com.ppid.sdk.gerado.models.DocumentoConsultaDescartadoDto;
import br.com.ppid.sdk.gerado.models.DocumentoConsultaPendenteDto;
import br.com.ppid.sdk.gerado.models.ProblemDto;
import br.com.ppid.sdk.gerado.models.ValidationProblemDto;
import br.com.ppid.sdk.gerado.v1.documentos.item.imagens.ImagensRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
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
 * Builds and executes requests for operations under /v1/documentos/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentosItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The imagens property
     * @return a {@link ImagensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImagensRequestBuilder imagens() {
        return new ImagensRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link DocumentosItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentosItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentos/{id}{?incluirDiagnostico*,incluirImagens*}", pathParameters);
    }
    /**
     * Instantiates a new {@link DocumentosItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentosItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/documentos/{id}{?incluirDiagnostico*,incluirImagens*}", rawUrl);
    }
    /**
     * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
     * @return a {@link DocumentosGetResponse}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public DocumentosGetResponse get() {
        return get(null);
    }
    /**
     * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DocumentosGetResponse}
     * @throws ValidationProblemDto When receiving a 400 status code
     * @throws ProblemDto When receiving a 401 status code
     * @throws ProblemDto When receiving a 403 status code
     * @throws ProblemDto When receiving a 404 status code
     * @throws ProblemDto When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public DocumentosGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ValidationProblemDto::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDto::createFromDiscriminatorValue);
        errorMapping.put("503", ProblemDto::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, DocumentosGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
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
     * @return a {@link DocumentosItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentosItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DocumentosItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link DocumentoConsultaConcluidaDto}, {@link DocumentoConsultaDescartadoDto}, {@link DocumentoConsultaDesfechoDto}, {@link DocumentoConsultaPendenteDto}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DocumentosGetResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DocumentoConsultaConcluidaDto}
         */
        private DocumentoConsultaConcluidaDto documentoConsultaConcluidaDto;
        /**
         * Composed type representation for type {@link DocumentoConsultaDescartadoDto}
         */
        private DocumentoConsultaDescartadoDto documentoConsultaDescartadoDto;
        /**
         * Composed type representation for type {@link DocumentoConsultaDesfechoDto}
         */
        private DocumentoConsultaDesfechoDto documentoConsultaDesfechoDto;
        /**
         * Composed type representation for type {@link DocumentoConsultaPendenteDto}
         */
        private DocumentoConsultaPendenteDto documentoConsultaPendenteDto;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DocumentosGetResponse}
         */
        @jakarta.annotation.Nonnull
        public static DocumentosGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DocumentosGetResponse result = new DocumentosGetResponse();
            final ParseNode mappingValueNode = parseNode.getChildNode("");
            if (mappingValueNode != null) {
                final String mappingValue = mappingValueNode.getStringValue();
            }
            return result;
        }
        /**
         * Gets the DocumentoConsultaConcluidaDto property value. Composed type representation for type {@link DocumentoConsultaConcluidaDto}
         * @return a {@link DocumentoConsultaConcluidaDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoConsultaConcluidaDto getDocumentoConsultaConcluidaDto() {
            return this.documentoConsultaConcluidaDto;
        }
        /**
         * Gets the DocumentoConsultaDescartadoDto property value. Composed type representation for type {@link DocumentoConsultaDescartadoDto}
         * @return a {@link DocumentoConsultaDescartadoDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoConsultaDescartadoDto getDocumentoConsultaDescartadoDto() {
            return this.documentoConsultaDescartadoDto;
        }
        /**
         * Gets the DocumentoConsultaDesfechoDto property value. Composed type representation for type {@link DocumentoConsultaDesfechoDto}
         * @return a {@link DocumentoConsultaDesfechoDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoConsultaDesfechoDto getDocumentoConsultaDesfechoDto() {
            return this.documentoConsultaDesfechoDto;
        }
        /**
         * Gets the DocumentoConsultaPendenteDto property value. Composed type representation for type {@link DocumentoConsultaPendenteDto}
         * @return a {@link DocumentoConsultaPendenteDto}
         */
        @jakarta.annotation.Nullable
        public DocumentoConsultaPendenteDto getDocumentoConsultaPendenteDto() {
            return this.documentoConsultaPendenteDto;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDocumentoConsultaConcluidaDto() != null) {
                return this.getDocumentoConsultaConcluidaDto().getFieldDeserializers();
            } else if (this.getDocumentoConsultaDescartadoDto() != null) {
                return this.getDocumentoConsultaDescartadoDto().getFieldDeserializers();
            } else if (this.getDocumentoConsultaDesfechoDto() != null) {
                return this.getDocumentoConsultaDesfechoDto().getFieldDeserializers();
            } else if (this.getDocumentoConsultaPendenteDto() != null) {
                return this.getDocumentoConsultaPendenteDto().getFieldDeserializers();
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDocumentoConsultaConcluidaDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoConsultaConcluidaDto());
            } else if (this.getDocumentoConsultaDescartadoDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoConsultaDescartadoDto());
            } else if (this.getDocumentoConsultaDesfechoDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoConsultaDesfechoDto());
            } else if (this.getDocumentoConsultaPendenteDto() != null) {
                writer.writeObjectValue(null, this.getDocumentoConsultaPendenteDto());
            }
        }
        /**
         * Sets the DocumentoConsultaConcluidaDto property value. Composed type representation for type {@link DocumentoConsultaConcluidaDto}
         * @param value Value to set for the DocumentoConsultaConcluidaDto property.
         */
        public void setDocumentoConsultaConcluidaDto(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDto value) {
            this.documentoConsultaConcluidaDto = value;
        }
        /**
         * Sets the DocumentoConsultaDescartadoDto property value. Composed type representation for type {@link DocumentoConsultaDescartadoDto}
         * @param value Value to set for the DocumentoConsultaDescartadoDto property.
         */
        public void setDocumentoConsultaDescartadoDto(@jakarta.annotation.Nullable final DocumentoConsultaDescartadoDto value) {
            this.documentoConsultaDescartadoDto = value;
        }
        /**
         * Sets the DocumentoConsultaDesfechoDto property value. Composed type representation for type {@link DocumentoConsultaDesfechoDto}
         * @param value Value to set for the DocumentoConsultaDesfechoDto property.
         */
        public void setDocumentoConsultaDesfechoDto(@jakarta.annotation.Nullable final DocumentoConsultaDesfechoDto value) {
            this.documentoConsultaDesfechoDto = value;
        }
        /**
         * Sets the DocumentoConsultaPendenteDto property value. Composed type representation for type {@link DocumentoConsultaPendenteDto}
         * @param value Value to set for the DocumentoConsultaPendenteDto property.
         */
        public void setDocumentoConsultaPendenteDto(@jakarta.annotation.Nullable final DocumentoConsultaPendenteDto value) {
            this.documentoConsultaPendenteDto = value;
        }
    }
    /**
     * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Devolve o diagnstico gravado; s em sandbox (em produo  400).
         */
        @jakarta.annotation.Nullable
        public GetIncluirDiagnosticoQueryParameterType incluirDiagnostico;
        /**
         * Devolve as imagens do documento por URL assinada (exige tambm `evidencia_documento:ler`).
         */
        @jakarta.annotation.Nullable
        public GetIncluirImagensQueryParameterType incluirImagens;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("incluirDiagnostico", incluirDiagnostico);
            allQueryParams.put("incluirImagens", incluirImagens);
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
