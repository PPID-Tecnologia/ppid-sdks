package br.com.ppid.sdk.produtos;

import static br.com.ppid.sdk.produtos.Comum.exigir;
import static br.com.ppid.sdk.produtos.Comum.exigirId;

import br.com.ppid.sdk.gerado.PpidApi;
import br.com.ppid.sdk.gerado.models.LivenessPassivaEnvioDto;
import br.com.ppid.sdk.gerado.models.LivenessPassivaEnvioDtoModo;
import br.com.ppid.sdk.gerado.models.LivenessPassivaOperationDto;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDto;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDtoEstado;
import br.com.ppid.sdk.gerado.models.OpenLivenessPassivaDto;
import br.com.ppid.sdk.nucleo.NucleoInterno;
import java.time.Duration;
import java.util.Objects;

/** Liveness passiva: uma foto, um desfecho. Seguro para várias threads. */
public final class LivenessPassiva {
    /** Prazo padrão do {@code aguardar}. */
    public static final Duration PRAZO_PADRAO = Duration.ofSeconds(60);

    private final PpidApi api;
    private final NucleoInterno interno;
    /** Ids criados por este cliente, para esperar a operação chegar ao KYC logo depois da criação. */
    private final Propagacao.Recentes recentes;

    /** Uso interno: as fachadas são obtidas por {@code cliente.livenessPassiva()}. */
    public LivenessPassiva(PpidApi api, NucleoInterno interno) {
        this.api = api;
        this.interno = interno;
        this.recentes = new Propagacao.Recentes(interno.relogio());
    }

    /** Modo de processamento no servidor. */
    public enum Modo {
        SINCRONO(LivenessPassivaEnvioDtoModo.Sincrono),
        ASSINCRONO(LivenessPassivaEnvioDtoModo.Assincrono);

        private final LivenessPassivaEnvioDtoModo gerado;

        Modo(LivenessPassivaEnvioDtoModo gerado) {
            this.gerado = gerado;
        }
    }

    /** Parâmetros de {@link #verificar}. */
    public static final class VerificarParams {
        private final Imagem imagem;
        private final Modo modo;
        private final String chaveIdempotencia;
        private final String cenarioSandbox;
        private final Duration prazo;

        private VerificarParams(Builder b) {
            this.imagem = Objects.requireNonNull(b.imagem, "imagem");
            this.modo = b.modo;
            this.chaveIdempotencia = b.chaveIdempotencia;
            this.cenarioSandbox = b.cenarioSandbox;
            this.prazo = b.prazo;
        }

        public static Builder builder() {
            return new Builder();
        }

        /** Montagem dos parâmetros. */
        public static final class Builder {
            private Imagem imagem;
            private Modo modo;
            private String chaveIdempotencia;
            private String cenarioSandbox;
            private Duration prazo;

            private Builder() {
            }

            /** Foto do rosto, em bytes. */
            public Builder imagem(byte[] bytes) {
                this.imagem = Imagem.deBytes(bytes, "imagem");
                return this;
            }

            /** Foto do rosto, em base64 (aceita o prefixo {@code data:...;base64,}). */
            public Builder imagem(String base64) {
                this.imagem = Imagem.deBase64(base64, "imagem");
                return this;
            }

            /** Sem modo, vale o padrão do servidor (síncrono). */
            public Builder modo(Modo modo) {
                this.modo = modo;
                return this;
            }

            public Builder chaveIdempotencia(String chaveIdempotencia) {
                this.chaveIdempotencia = chaveIdempotencia;
                return this;
            }

            /** Só sandbox ({@code X-Sandbox-Scenario}), ex.: {@code aprovada}. */
            public Builder cenarioSandbox(String cenarioSandbox) {
                this.cenarioSandbox = cenarioSandbox;
                return this;
            }

            /**
             * Prazo da espera pelo resultado. Padrão 60 s. Também limita a espera pela operação chegar ao KYC no envio
             * da imagem (sem ele, 15 s).
             */
            public Builder prazo(Duration prazo) {
                this.prazo = prazo;
                return this;
            }

            public VerificarParams build() {
                return new VerificarParams(this);
            }
        }
    }

    /** Abre a operação, envia a foto e espera {@code estado: concluida}. */
    public LivenessPassivaResultadoDto verificar(VerificarParams params) {
        LivenessPassivaEnvioDto envio = new LivenessPassivaEnvioDto();
        envio.setImagem(params.imagem.bytesInternos());
        if (params.modo != null) {
            envio.setModo(params.modo.gerado);
        }
        LivenessPassivaOperationDto operacao = exigir(api.v1().livenessPassiva().post(new OpenLivenessPassivaDto(),
                cfg -> Comum.cabecalhosCriacao(cfg, params.chaveIdempotencia, params.cenarioSandbox)), "a abertura da liveness passiva");
        String id = exigirId(operacao.getId(), "a abertura da liveness passiva");
        recentes.registrar(id);
        // O uploadToken vive só aqui, nesta variável local.
        String uploadToken = exigirId(operacao.getUploadToken(), "a abertura da liveness passiva");
        // Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder. 409
        // OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo.
        long limiteEnvio = interno.relogio().agora()
                + (params.prazo != null ? params.prazo.toMillis() : Propagacao.JANELA_MS);
        Propagacao.repetir(() -> {
            api.v1().livenessPassiva().byId(id).imagem().post(envio, cfg -> cfg.headers.add("Authorization", "Bearer " + uploadToken));
            return null;
        }, Propagacao::naoPronta, limiteEnvio, interno.relogio());
        return aguardar(id, params.prazo != null ? OpcoesAguardar.comPrazo(params.prazo) : OpcoesAguardar.padrao());
    }

    /** Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
    public LivenessPassivaResultadoDto obter(String id) {
        return exigir(Propagacao.ler(() -> api.v1().livenessPassiva().byId(id).get(), recentes, id, interno.relogio()),
                "a leitura da liveness passiva");
    }

    /** Espera {@code estado: concluida}. Prazo padrão 60 s. */
    public LivenessPassivaResultadoDto aguardar(String id) {
        return aguardar(id, OpcoesAguardar.padrao());
    }

    public LivenessPassivaResultadoDto aguardar(String id, OpcoesAguardar opcoes) {
        return Aguardar.aguardar(
                o -> api.v1().livenessPassiva().byId(id).get(cfg -> cfg.options.addAll(o)),
                resultado -> resultado.getEstado() == LivenessPassivaResultadoDtoEstado.Concluida,
                opcoes.prazoOu(PRAZO_PADRAO), id, interno.relogio(), "a liveness passiva", () -> recentes.limite(id));
    }

    @Override
    public String toString() {
        return "LivenessPassiva";
    }
}
