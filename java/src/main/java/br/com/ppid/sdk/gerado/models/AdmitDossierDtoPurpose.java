package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Obsoleto e ignorado: o dossi no tem finalidade.
 * @deprecated
 * 
 */
@Deprecated
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AdmitDossierDtoPurpose implements ValuedEnum {
    Prevencao_fraude("prevencao_fraude"),
    Analise_cadastral_societaria("analise_cadastral_societaria");
    public final String value;
    AdmitDossierDtoPurpose(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AdmitDossierDtoPurpose forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "prevencao_fraude": return Prevencao_fraude;
            case "analise_cadastral_societaria": return Analise_cadastral_societaria;
            default: return null;
        }
    }
}
