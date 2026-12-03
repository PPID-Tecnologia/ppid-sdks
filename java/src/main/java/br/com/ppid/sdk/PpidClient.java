package br.com.ppid.sdk;

import br.com.ppid.sdk.gerado.PpidApi;
import br.com.ppid.sdk.nucleo.CancelamentoInterceptor;
import br.com.ppid.sdk.nucleo.Chave;
import br.com.ppid.sdk.nucleo.ErroInterceptor;
import br.com.ppid.sdk.nucleo.IdempotenciaInterceptor;
import br.com.ppid.sdk.nucleo.NucleoInterno;
import br.com.ppid.sdk.nucleo.PpidLogger;
import br.com.ppid.sdk.nucleo.ProvedorToken;
import br.com.ppid.sdk.nucleo.Relogio;
import br.com.ppid.sdk.nucleo.RetentativaInterceptor;
import br.com.ppid.sdk.nucleo.TokenInterceptor;
import br.com.ppid.sdk.produtos.Dossies;
import br.com.ppid.sdk.produtos.Facematch;
import br.com.ppid.sdk.produtos.Liveness;
import br.com.ppid.sdk.produtos.LivenessPassiva;
import com.microsoft.kiota.authentication.AnonymousAuthenticationProvider;
import com.microsoft.kiota.http.KiotaClientFactory;
import com.microsoft.kiota.http.OkHttpRequestAdapter;
import com.microsoft.kiota.http.middleware.RetryHandler;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/**
 * Cliente da API da PPID: recebe só a chave; troca por token de 60 s, repete com segurança, põe
 * {@code Idempotency-Key} e devolve {@link br.com.ppid.sdk.nucleo.PpidError} (a partir do {@code problem+json})
 * também nas chamadas cruas por {@link #api()}. Seguro para uso por várias threads.
 *
 * <p>Cadeia de interceptors, de fora para dentro: erro → idempotência → retentativa → token → (padrões do Kiota,
 * sem o {@code RetryHandler}) → rede. O token fica dentro da retentativa, então cada tentativa reconfere a validade.
 */
public final class PpidClient {
    /** URL base padrão. */
    public static final String URL_BASE_PADRAO = "https://ppid.api.br";

    private final String ambiente;
    private final PpidApi api;
    private final NucleoInterno interno;
    private final Dossies dossies;
    private final Facematch facematch;
    private final LivenessPassiva livenessPassiva;
    private final Liveness liveness;

    private PpidClient(Builder b) {
        Chave chave = Chave.ler(b.chave);
        String urlBase = (b.urlBase != null ? b.urlBase : URL_BASE_PADRAO).replaceAll("/+$", "");
        Duration timeout = b.timeout != null ? b.timeout : Duration.ofSeconds(30);
        int maxRetentativas = b.maxRetentativas != null ? b.maxRetentativas : 3;
        Relogio relogio = b.relogio != null ? b.relogio : Relogio.PADRAO;

        ProvedorToken provedor = new ProvedorToken(urlBase, chave, b.chave, relogio, b.logger, timeout, maxRetentativas,
                b.clienteHttp);

        List<Interceptor> cadeia = new ArrayList<>();
        cadeia.add(new ErroInterceptor(b.logger));
        cadeia.add(new CancelamentoInterceptor());
        cadeia.add(new IdempotenciaInterceptor());
        cadeia.add(new RetentativaInterceptor(maxRetentativas, timeout, relogio, b.logger));
        cadeia.add(new TokenInterceptor(provedor));
        // Os padrões do Kiota (redirecionamento, User-Agent etc.), menos o RetryHandler: a retentativa é a nossa.
        for (Interceptor padrao : KiotaClientFactory.createDefaultInterceptors()) {
            if (!(padrao instanceof RetryHandler)) {
                cadeia.add(padrao);
            }
        }
        OkHttpClient.Builder construtor;
        if (b.clienteHttp == null) {
            construtor = KiotaClientFactory.create(cadeia);
        } else {
            // Mesmos padrões do KiotaClientFactory.create, sobre o cliente informado; a cadeia do SDK fica por fora
            // dos interceptors que ele já tiver.
            construtor = b.clienteHttp.newBuilder()
                    .followRedirects(false)
                    .callTimeout(Duration.ofSeconds(100));
            construtor.interceptors().addAll(0, cadeia);
        }
        OkHttpClient http = construtor
                .connectTimeout(timeout)
                .readTimeout(timeout)
                .writeTimeout(timeout)
                .retryOnConnectionFailure(false)
                .build();

        OkHttpRequestAdapter adaptador = new OkHttpRequestAdapter(new AnonymousAuthenticationProvider(), null, null, http);
        adaptador.setBaseUrl(urlBase);

        this.ambiente = chave.ambiente();
        this.api = new PpidApi(adaptador);
        this.interno = new NucleoInterno(urlBase, timeout, maxRetentativas, relogio, b.logger, provedor, http);
        this.dossies = new Dossies(api, interno);
        this.facematch = new Facematch(api, interno);
        this.livenessPassiva = new LivenessPassiva(api, interno);
        this.liveness = new Liveness(api, interno);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** {@code "sandbox"} ou {@code "producao"} (vem do prefixo da chave; só informativo). */
    public String ambiente() {
        return ambiente;
    }

    /** Cliente Kiota gerado, já com token, idempotência e retentativa. */
    public PpidApi api() {
        return api;
    }

    /** Dossiês: criar, aguardar o desfecho, ler o resultado e cancelar. */
    public Dossies dossies() {
        return dossies;
    }

    /** FaceMatch: documento contra selfie ou contra uma Liveness aprovada. */
    public Facematch facematch() {
        return facematch;
    }

    /** Liveness passiva: uma foto, um desfecho. */
    public LivenessPassiva livenessPassiva() {
        return livenessPassiva;
    }

    /** Liveness ativa: abre a sessão de captura e lê o resultado. */
    public Liveness liveness() {
        return liveness;
    }

    /** Uso interno das fachadas de produto; não faz parte da API estável. */
    public NucleoInterno interno() {
        return interno;
    }

    @Override
    public String toString() {
        return "PpidClient[ambiente=" + ambiente + "]";
    }

    /** Montagem do cliente. */
    public static final class Builder {
        private String chave;
        private String urlBase;
        private Duration timeout;
        private Integer maxRetentativas;
        private PpidLogger logger;
        private Relogio relogio;
        private OkHttpClient clienteHttp;

        private Builder() {
        }

        /** Chave de API ({@code sbx_key_…} ou {@code live_key_…}). Obrigatória. */
        public Builder chave(String chave) {
            this.chave = chave;
            return this;
        }

        /** Padrão {@code https://ppid.api.br}. */
        public Builder urlBase(String urlBase) {
            this.urlBase = urlBase;
            return this;
        }

        /** Tempo máximo de cada tentativa até os cabeçalhos da resposta. Padrão 30 s. */
        public Builder timeout(Duration timeout) {
            this.timeout = Objects.requireNonNull(timeout, "timeout");
            return this;
        }

        /** Retentativas além da primeira tentativa. Padrão 3 (4 tentativas). */
        public Builder maxRetentativas(int maxRetentativas) {
            if (maxRetentativas < 0) {
                throw new IllegalArgumentException("maxRetentativas não pode ser negativo");
            }
            this.maxRetentativas = maxRetentativas;
            return this;
        }

        public Builder logger(PpidLogger logger) {
            this.logger = logger;
            return this;
        }

        /**
         * Cliente HTTP base (proxy com autenticação, CA própria, mTLS, pool, dispatcher). O SDK deriva dele, por
         * {@code newBuilder()}, o cliente da API e o da troca de token: acrescenta a sua cadeia (erro → cancelamento →
         * idempotência → retentativa → token) e aplica o {@code timeout}, sem redirecionamento nem repetição
         * automática do OkHttp. O cliente informado não é alterado.
         */
        public Builder clienteHttp(OkHttpClient clienteHttp) {
            this.clienteHttp = Objects.requireNonNull(clienteHttp, "clienteHttp");
            return this;
        }

        /** Relógio injetável (testes). */
        public Builder relogio(Relogio relogio) {
            this.relogio = relogio;
            return this;
        }

        /** Confere a chave (sem rede) e monta o cliente. Chave malformada ⇒ {@code PpidError} {@code CHAVE_INVALIDA}. */
        public PpidClient build() {
            return new PpidClient(this);
        }

        @Override
        public String toString() {
            return "PpidClient.Builder";
        }
    }
}
