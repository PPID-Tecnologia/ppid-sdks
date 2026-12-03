package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Tipo da entrada. A API recebe o valor cannico, sem mscara: CEP com 8 dgitos; placa em maisculas, sem hfen (ABC1234 ou ABC1D23); CNJ com 20 dgitos; EAN s com dgitos (8 ou 13); CPF e CNPJ s com dgitos; UF com a sigla em maisculas (SP).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ProductInputDtoType implements ValuedEnum {
    Cnpj("cnpj"),
    Cpf("cpf"),
    Cep("cep"),
    Placa("placa"),
    Cnj("cnj"),
    Ean("ean"),
    Uf("uf"),
    Text("text"),
    Integer("integer"),
    Boolean("boolean"),
    Civil_date("civil_date");
    public final String value;
    ProductInputDtoType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ProductInputDtoType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cnpj": return Cnpj;
            case "cpf": return Cpf;
            case "cep": return Cep;
            case "placa": return Placa;
            case "cnj": return Cnj;
            case "ean": return Ean;
            case "uf": return Uf;
            case "text": return Text;
            case "integer": return Integer;
            case "boolean": return Boolean;
            case "civil_date": return Civil_date;
            default: return null;
        }
    }
}
