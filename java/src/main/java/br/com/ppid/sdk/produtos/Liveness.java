package br.com.ppid.sdk.produtos;

import static br.com.ppid.sdk.produtos.Comum.exigir;
import static br.com.ppid.sdk.produtos.Comum.exigirId;

import br.com.ppid.sdk.gerado.PpidApi;
import br.com.ppid.sdk.gerado.models.LivenessResultDto;
import br.com.ppid.sdk.gerado.models.LivenessResultDtoEstado;
import br.com.ppid.sdk.gerado.models.LivenessSessionDto;
import br.com.ppid.sdk.gerado.models.OpenLivenessDto;
import br.com.ppid.sdk.nucleo.NucleoInterno;
import java.io.InputStream;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Liveness ativa: o SDK abre a sessão e lê o resultado; a captura em si (token de captura) fica fora. Seguro para
 * várias threads.
 */
public final class Liveness {
    /** Folga depois de {@code expiraEm} no prazo padrão do {@code aguardar}. */
    public static final Duration FOLGA_EXPIRACAO = Duration.ofSeconds(30);
    /** Prazo padrão quando a sessão não foi aberta por este cliente (não se sabe quando expira). */
    public static final Duration PRAZO_SEM_EXPIRACAO = Duration.ofMinutes(10);

    /** Estados finais de {@code LivenessResultDto.estado} (contrato). */
    private static final Set<LivenessResultDtoEstado> ESTADOS_FINAIS = EnumSet.of(
            LivenessResultDtoEstado.Aprovada, LivenessResultDtoEstado.Reprovada, LivenessResultDtoEstado.Inconclusiva,
            LivenessResultDtoEstado.Expirada, LivenessResultDtoEstado.Cancelada, LivenessResultDtoEstado.Falha_tecnica);

    private final PpidApi api;
    private final NucleoInterno interno;
    /** id da sessão aberta por este cliente → {@code expiraEm} em ms; entradas vencidas saem a cada abertura. */
    private final Map<String, Long> expiracoes = new ConcurrentHashMap<>();
    /** Ids abertos por este cliente, para esperar a sessão chegar ao KYC logo depois da abertura. */
    private final Propagacao.Recentes recentes;

    /** Uso interno: as fachadas são obtidas por {@code cliente.liveness()}. */
    public Liveness(PpidApi api, NucleoInterno interno) {
        this.api = api;
        this.interno = interno;
        this.recentes = new Propagacao.Recentes(interno.relogio());
    }

    /** Sessão aberta: a pessoa abre {@code captureUrl} para fazer a captura. Não carrega o token de captura. */
    public record SessaoLiveness(String id, String captureUrl, OffsetDateTime expiraEm) {
    }

    /** Parâmetros de {@link #abrirSessao}; todos opcionais. */
    public static final class AbrirSessaoParams {
        private final String returnUrl;
        private final String estiloId;
        private final Boolean permitirPularCores;
        private final String chaveIdempotencia;
        private final String cenarioSandbox;

        private AbrirSessaoParams(Builder b) {
            this.returnUrl = b.returnUrl;
            this.estiloId = b.estiloId;
            this.permitirPularCores = b.permitirPularCores;
            this.chaveIdempotencia = b.chaveIdempotencia;
            this.cenarioSandbox = b.cenarioSandbox;
        }

        public static Builder builder() {
            return new Builder();
        }

        /** Montagem dos parâmetros. */
        public static final class Builder {
            private String returnUrl;
            private String estiloId;
            private Boolean permitirPularCores;
            private String chaveIdempotencia;
            private String cenarioSandbox;

            private Builder() {
            }

            /** Para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente). */
            public Builder returnUrl(String returnUrl) {
                this.returnUrl = returnUrl;
                return this;
            }

            /** Estilo da página de captura criado no portal. */
            public Builder estiloId(String estiloId) {
                this.estiloId = estiloId;
                return this;
            }

            public Builder permitirPularCores(boolean permitirPularCores) {
                this.permitirPularCores = permitirPularCores;
                return this;
            }

            public Builder chaveIdempotencia(String chaveIdempotencia) {
                this.chaveIdempotencia = chaveIdempotencia;
                return this;
            }

            /** Só sandbox ({@code X-Sandbox-Scenario}). */
            public Builder cenarioSandbox(String cenarioSandbox) {
                this.cenarioSandbox = cenarioSandbox;
                return this;
            }

            public AbrirSessaoParams build() {
                return new AbrirSessaoParams(this);
            }
        }
    }

    /** Abre a sessão sem parâmetros. */
    public SessaoLiveness abrirSessao() {
        return abrirSessao(AbrirSessaoParams.builder().build());
    }

    /** Abre a sessão e devolve só {@code id}, {@code captureUrl} e {@code expiraEm} (o token de captura nunca sai do SDK). */
    public SessaoLiveness abrirSessao(AbrirSessaoParams params) {
        OpenLivenessDto corpo = new OpenLivenessDto();
        if (params.returnUrl != null) {
            corpo.setReturnUrl(params.returnUrl);
        }
        if (params.estiloId != null) {
            corpo.setEstiloId(params.estiloId);
        }
        if (params.permitirPularCores != null) {
            corpo.setPermitirPularCores(params.permitirPularCores);
        }
        LivenessSessionDto sessao = exigir(api.v1().liveness().sessoes().post(corpo,
                cfg -> Comum.cabecalhosCriacao(cfg, params.chaveIdempotencia, params.cenarioSandbox)), "a abertura da sessão de liveness");
        String id = exigirId(sessao.getId(), "a abertura da sessão de liveness");
        String captureUrl = exigirId(sessao.getCaptureUrl(), "a abertura da sessão de liveness");
        OffsetDateTime expiraEm = exigir(sessao.getExpiraEm(), "a abertura da sessão de liveness");
        long agora = interno.relogio().agora();
        expiracoes.values().removeIf(ate -> ate + FOLGA_EXPIRACAO.toMillis() < agora);
        expiracoes.put(id, expiraEm.toInstant().toEpochMilli());
        recentes.registrar(id);
        return new SessaoLiveness(id, captureUrl, expiraEm);
    }

    /** Lê a sessão. Logo depois da abertura por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
    public LivenessResultDto obter(String id) {
        return exigir(Propagacao.ler(() -> api.v1().liveness().sessoes().byId(id).get(), recentes, id, interno.relogio()),
                "a leitura da sessão de liveness");
    }

    /** Espera um estado final. Prazo padrão: até {@code expiraEm} + 30 s (sessão aberta por este cliente) ou 10 min. */
    public LivenessResultDto aguardar(String id) {
        return aguardar(id, OpcoesAguardar.padrao());
    }

    /** Espera um estado final (inclusive {@code expirada}, que volta na hora em que o servidor a marca). */
    public LivenessResultDto aguardar(String id, OpcoesAguardar opcoes) {
        Long expiraEm = expiracoes.get(id);
        Duration padrao = expiraEm != null
                ? Duration.ofMillis(Math.max(0, expiraEm - interno.relogio().agora())).plus(FOLGA_EXPIRACAO)
                : PRAZO_SEM_EXPIRACAO;
        return Aguardar.aguardar(
                o -> api.v1().liveness().sessoes().byId(id).get(cfg -> cfg.options.addAll(o)),
                resultado -> resultado.getEstado() != null && ESTADOS_FINAIS.contains(resultado.getEstado()),
                opcoes.prazoOu(padrao), id, interno.relogio(), "a sessão de liveness", () -> recentes.limite(id));
    }

    /** Relatório em PDF, em stream (o {@code timeout} vale só até os cabeçalhos). Quem chama fecha o stream. */
    public InputStream relatorioPdf(String id) {
        return Comum.baixarPdf(interno, "v1", "liveness", "sessoes", id, "relatorio.pdf");
    }

    @Override
    public String toString() {
        return "Liveness";
    }
}
