package br.com.ppid.sdk.produtos;

import static br.com.ppid.sdk.produtos.Comum.exigir;
import static br.com.ppid.sdk.produtos.Comum.exigirId;

import br.com.ppid.sdk.gerado.PpidApi;
import br.com.ppid.sdk.gerado.models.FacematchImagesDto;
import br.com.ppid.sdk.gerado.models.FacematchOperationDto;
import br.com.ppid.sdk.gerado.models.FacematchResultDto;
import br.com.ppid.sdk.gerado.models.FacematchResultDtoEstado;
import br.com.ppid.sdk.gerado.models.OpenFacematchDto;
import br.com.ppid.sdk.nucleo.NucleoInterno;
import br.com.ppid.sdk.nucleo.PpidError;
import java.io.InputStream;
import java.time.Duration;
import java.util.Objects;

/** FaceMatch: documento contra selfie (ou contra uma Liveness aprovada). Seguro para várias threads. */
public final class Facematch {
    /** Prazo padrão do {@code aguardar}. */
    public static final Duration PRAZO_PADRAO = Duration.ofSeconds(60);

    private final PpidApi api;
    private final NucleoInterno interno;
    /** Ids criados por este cliente, para esperar a operação chegar ao KYC logo depois da criação. */
    private final Propagacao.Recentes recentes;

    /** Uso interno: as fachadas são obtidas por {@code cliente.facematch()}. */
    public Facematch(PpidApi api, NucleoInterno interno) {
        this.api = api;
        this.interno = interno;
        this.recentes = new Propagacao.Recentes(interno.relogio());
    }

    /** Parâmetros de {@link #verificar}. */
    public static final class VerificarParams {
        private final Imagem documento;
        private final Imagem selfie;
        private final String livenessSessionId;
        private final String chaveIdempotencia;
        private final String cenarioSandbox;
        private final Duration prazo;

        private VerificarParams(Builder b) {
            this.documento = Objects.requireNonNull(b.documento, "documento");
            this.selfie = b.selfie;
            this.livenessSessionId = b.livenessSessionId;
            this.chaveIdempotencia = b.chaveIdempotencia;
            this.cenarioSandbox = b.cenarioSandbox;
            this.prazo = b.prazo;
        }

        public static Builder builder() {
            return new Builder();
        }

        /** Montagem dos parâmetros. */
        public static final class Builder {
            private Imagem documento;
            private Imagem selfie;
            private String livenessSessionId;
            private String chaveIdempotencia;
            private String cenarioSandbox;
            private Duration prazo;

            private Builder() {
            }

            /** Foto do documento, em bytes. */
            public Builder documento(byte[] bytes) {
                this.documento = Imagem.deBytes(bytes, "documento");
                return this;
            }

            /** Foto do documento, em base64 (aceita o prefixo {@code data:...;base64,}). */
            public Builder documento(String base64) {
                this.documento = Imagem.deBase64(base64, "documento");
                return this;
            }

            /** Selfie em bytes. Obrigatória sem {@code livenessSessionId}; com ele, proibida. */
            public Builder selfie(byte[] bytes) {
                this.selfie = Imagem.deBytes(bytes, "selfie");
                return this;
            }

            /** Selfie em base64. */
            public Builder selfie(String base64) {
                this.selfie = Imagem.deBase64(base64, "selfie");
                return this;
            }

            /** Liveness aprovada cuja selfie é comparada com o documento. */
            public Builder livenessSessionId(String livenessSessionId) {
                this.livenessSessionId = livenessSessionId;
                return this;
            }

            public Builder chaveIdempotencia(String chaveIdempotencia) {
                this.chaveIdempotencia = chaveIdempotencia;
                return this;
            }

            /** Só sandbox ({@code X-Sandbox-Scenario}), ex.: {@code match}. */
            public Builder cenarioSandbox(String cenarioSandbox) {
                this.cenarioSandbox = cenarioSandbox;
                return this;
            }

            /**
             * Prazo da espera pelo resultado. Padrão 60 s. Também limita a espera pela operação chegar ao KYC no envio
             * das imagens (sem ele, 15 s).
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

    /** Falha sem resposta do servidor (conexão caída ou tempo): o envio pode ou não ter chegado. */
    private static boolean semResposta(PpidError erro) {
        return erro.status() == 0 && ("FALHA_DE_REDE".equals(erro.code()) || "TEMPO_ESGOTADO".equals(erro.code()));
    }

    /** Abre a operação, envia as imagens e espera {@code estado: concluida}. */
    public FacematchResultDto verificar(VerificarParams params) {
        FacematchImagesDto imagens = new FacematchImagesDto();
        imagens.setDocumento(params.documento.bytesInternos());
        if (params.selfie != null) {
            imagens.setSelfie(params.selfie.bytesInternos());
        }
        OpenFacematchDto abrir = new OpenFacematchDto();
        if (params.livenessSessionId != null && !params.livenessSessionId.isEmpty()) {
            abrir.setLivenessSessionId(params.livenessSessionId);
        }
        FacematchOperationDto operacao = exigir(api.v1().facematch().post(abrir,
                cfg -> Comum.cabecalhosCriacao(cfg, params.chaveIdempotencia, params.cenarioSandbox)), "a abertura do FaceMatch");
        String id = exigirId(operacao.getId(), "a abertura do FaceMatch");
        recentes.registrar(id);
        // O uploadToken vive só aqui, nesta variável local.
        String uploadToken = exigirId(operacao.getUploadToken(), "a abertura do FaceMatch");
        // 409 OPERATION_NOT_READY: a operação ainda não chegou ao KYC e o envio não foi aceito; repete até o prazo.
        long limiteEnvio = interno.relogio().agora()
                + (params.prazo != null ? params.prazo.toMillis() : Propagacao.JANELA_MS);

        try {
            enviar(id, imagens, uploadToken, limiteEnvio);
        } catch (PpidError erro) {
            if (!semResposta(erro)) {
                throw erro;
            }
            // Resposta perdida: o núcleo não repete POST sem chave, então repetimos uma vez aqui.
            try {
                enviar(id, imagens, uploadToken, limiteEnvio);
            } catch (PpidError repeticao) {
                boolean jaRecebido = repeticao.status() == 409 && "OPERATION_NOT_OPEN".equals(repeticao.code());
                if (!jaRecebido) {
                    throw repeticao;
                }
                if (obter(id).getEstado() == FacematchResultDtoEstado.Aberta) {
                    throw repeticao;
                }
            }
        }
        return aguardar(id, params.prazo != null ? OpcoesAguardar.comPrazo(params.prazo) : OpcoesAguardar.padrao());
    }

    private void enviar(String id, FacematchImagesDto imagens, String uploadToken, long limite) {
        Propagacao.repetir(() -> {
            api.v1().facematch().byId(id).imagens().post(imagens, cfg -> cfg.headers.add("Authorization", "Bearer " + uploadToken));
            return null;
        }, Propagacao::naoPronta, limite, interno.relogio());
    }

    /** Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
    public FacematchResultDto obter(String id) {
        return exigir(Propagacao.ler(() -> api.v1().facematch().byId(id).get(), recentes, id, interno.relogio()),
                "a leitura do FaceMatch");
    }

    /** Espera {@code estado: concluida}. Prazo padrão 60 s. */
    public FacematchResultDto aguardar(String id) {
        return aguardar(id, OpcoesAguardar.padrao());
    }

    public FacematchResultDto aguardar(String id, OpcoesAguardar opcoes) {
        return Aguardar.aguardar(
                o -> api.v1().facematch().byId(id).get(cfg -> cfg.options.addAll(o)),
                resultado -> resultado.getEstado() == FacematchResultDtoEstado.Concluida,
                opcoes.prazoOu(PRAZO_PADRAO), id, interno.relogio(), "o FaceMatch", () -> recentes.limite(id));
    }

    /** Relatório em PDF, em stream (o {@code timeout} vale só até os cabeçalhos). Quem chama fecha o stream. */
    public InputStream relatorioPdf(String id) {
        return Comum.baixarPdf(interno, "v1", "facematch", id, "relatorio.pdf");
    }

    @Override
    public String toString() {
        return "Facematch";
    }
}
