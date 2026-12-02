package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * S com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDetalheDtoConferenciaDados extends CasoConferenciaDadosDto implements Parsable {
    /**
     * Instantiates a new {@link CasoDetalheDtoConferenciaDados} and sets the default values.
     */
    public CasoDetalheDtoConferenciaDados() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDetalheDtoConferenciaDados}
     */
    @jakarta.annotation.Nonnull
    public static CasoDetalheDtoConferenciaDados createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDetalheDtoConferenciaDados();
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
