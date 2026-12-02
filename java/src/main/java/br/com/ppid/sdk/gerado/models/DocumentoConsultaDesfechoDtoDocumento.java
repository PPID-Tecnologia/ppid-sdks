package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Tipo do documento identificado; `null` sem tipo nico.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaDesfechoDtoDocumento extends DocumentoTipoDto implements Parsable {
    /**
     * Instantiates a new {@link DocumentoConsultaDesfechoDtoDocumento} and sets the default values.
     */
    public DocumentoConsultaDesfechoDtoDocumento() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaDesfechoDtoDocumento}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaDesfechoDtoDocumento createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaDesfechoDtoDocumento();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
    }
}
