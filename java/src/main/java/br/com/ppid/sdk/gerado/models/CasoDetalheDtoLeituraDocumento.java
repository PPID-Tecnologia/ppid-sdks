package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * S com `?evidencias=documento`: tudo o que o OCR extraiu do ltimo envio, com qualquer desfecho; `null` sem envio.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDetalheDtoLeituraDocumento extends CasoLeituraDocumentoDto implements Parsable {
    /**
     * Instantiates a new {@link CasoDetalheDtoLeituraDocumento} and sets the default values.
     */
    public CasoDetalheDtoLeituraDocumento() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDetalheDtoLeituraDocumento}
     */
    @jakarta.annotation.Nonnull
    public static CasoDetalheDtoLeituraDocumento createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDetalheDtoLeituraDocumento();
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
