package br.com.ppid.sdk.gerado.v1.dossieresultados;

import br.com.ppid.sdk.gerado.v1.dossieresultados.item.WithDosItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /v1/dossie-resultados
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DossieResultadosRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the br.com.ppid.sdk.gerado.v1.dossieResultados.item collection
     * @param dos Operao de dossi (`dos_`)
     * @return a {@link WithDosItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithDosItemRequestBuilder byDos(@jakarta.annotation.Nonnull final String dos) {
        Objects.requireNonNull(dos);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("dos", dos);
        return new WithDosItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link DossieResultadosRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DossieResultadosRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/dossie-resultados", pathParameters);
    }
    /**
     * Instantiates a new {@link DossieResultadosRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DossieResultadosRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/v1/dossie-resultados", rawUrl);
    }
}
