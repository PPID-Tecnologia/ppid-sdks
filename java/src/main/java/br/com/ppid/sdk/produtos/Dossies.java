package br.com.ppid.sdk.produtos;

import static br.com.ppid.sdk.produtos.Comum.exigir;

import br.com.ppid.sdk.gerado.PpidApi;
import br.com.ppid.sdk.gerado.models.AdmitDossierDto;
import br.com.ppid.sdk.gerado.models.AdmitDossierDtoInputs;
import br.com.ppid.sdk.gerado.models.DossierDto;
import br.com.ppid.sdk.gerado.models.DossierResultDto;
import br.com.ppid.sdk.nucleo.NucleoInterno;
import com.microsoft.kiota.serialization.UntypedArray;
import com.microsoft.kiota.serialization.UntypedBoolean;
import com.microsoft.kiota.serialization.UntypedDouble;
import com.microsoft.kiota.serialization.UntypedInteger;
import com.microsoft.kiota.serialization.UntypedLong;
import com.microsoft.kiota.serialization.UntypedNode;
import com.microsoft.kiota.serialization.UntypedNull;
import com.microsoft.kiota.serialization.UntypedObject;
import com.microsoft.kiota.serialization.UntypedString;
import java.math.BigInteger;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Dossiês: admissão, leitura, espera do desfecho, resultado e cancelamento. Seguro para várias threads. */
public final class Dossies {
    /** Prazo padrão do {@code aguardar}. */
    public static final Duration PRAZO_PADRAO = Duration.ofSeconds(150);

    private final PpidApi api;
    private final NucleoInterno interno;

    /** Uso interno: as fachadas são obtidas por {@code cliente.dossies()}. */
    public Dossies(PpidApi api, NucleoInterno interno) {
        this.api = api;
        this.interno = interno;
    }

    /** Parâmetros de {@link #criar}. */
    public static final class CriarParams {
        private final String produtoId;
        private final Map<String, Object> entradas;
        private final String chaveIdempotencia;
        private final String cenarioSandbox;

        private CriarParams(Builder b) {
            this.produtoId = Objects.requireNonNull(b.produtoId, "produtoId");
            this.entradas = new HashMap<>(b.entradas);
            this.chaveIdempotencia = b.chaveIdempotencia;
            this.cenarioSandbox = b.cenarioSandbox;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String produtoId() {
            return produtoId;
        }

        public Map<String, Object> entradas() {
            return entradas;
        }

        public String chaveIdempotencia() {
            return chaveIdempotencia;
        }

        public String cenarioSandbox() {
            return cenarioSandbox;
        }

        /** Montagem dos parâmetros. */
        public static final class Builder {
            private String produtoId;
            private Map<String, Object> entradas = new HashMap<>();
            private String chaveIdempotencia;
            private String cenarioSandbox;

            private Builder() {
            }

            /** {@code prd_…} de um produto de dossiê habilitado. */
            public Builder produtoId(String produtoId) {
                this.produtoId = produtoId;
                return this;
            }

            /** Entradas do produto, como no corpo da API ({@code inputs}). */
            public Builder entradas(Map<String, Object> entradas) {
                this.entradas = new HashMap<>(entradas);
                return this;
            }

            public Builder entrada(String nome, Object valor) {
                this.entradas.put(nome, valor);
                return this;
            }

            /** Repetir com a mesma chave devolve o mesmo dossiê. Sem ela o SDK gera uma. */
            public Builder chaveIdempotencia(String chaveIdempotencia) {
                this.chaveIdempotencia = chaveIdempotencia;
                return this;
            }

            /** Só sandbox ({@code X-Sandbox-Scenario}), ex.: {@code completo}. */
            public Builder cenarioSandbox(String cenarioSandbox) {
                this.cenarioSandbox = cenarioSandbox;
                return this;
            }

            public CriarParams build() {
                return new CriarParams(this);
            }
        }
    }

    /** Dossiê assentado e o resultado lido em seguida. */
    public record DossieEResultado(DossierDto dossie, DossierResultDto resultado) {
    }

    public DossierDto criar(CriarParams params) {
        AdmitDossierDtoInputs entradas = new AdmitDossierDtoInputs();
        Map<String, Object> adicionais = new HashMap<>();
        params.entradas().forEach((nome, valor) -> adicionais.put(nome, paraUntyped(valor)));
        entradas.setAdditionalData(adicionais);
        AdmitDossierDto corpo = new AdmitDossierDto();
        corpo.setProductId(params.produtoId());
        corpo.setInputs(entradas);
        return exigir(api.v1().dossies().post(corpo,
                cfg -> Comum.cabecalhosCriacao(cfg, params.chaveIdempotencia(), params.cenarioSandbox())), "a criação do dossiê");
    }

    /** O Kiota só serializa Map/lista aninhados se vierem como nós não tipados; converte recursivamente. */
    private static UntypedNode paraUntyped(Object valor) {
        if (valor == null) {
            return new UntypedNull();
        }
        if (valor instanceof UntypedNode no) {
            return no;
        }
        if (valor instanceof Boolean b) {
            return new UntypedBoolean(b);
        }
        if (valor instanceof Integer || valor instanceof Short || valor instanceof Byte) {
            return new UntypedInteger(((Number) valor).intValue());
        }
        if (valor instanceof Long l) {
            return new UntypedLong(l);
        }
        if (valor instanceof BigInteger bi) {
            return bi.bitLength() < 64 ? new UntypedLong(bi.longValue()) : new UntypedString(bi.toString());
        }
        if (valor instanceof Number n) {
            return new UntypedDouble(n.doubleValue());
        }
        if (valor instanceof Map<?, ?> mapa) {
            Map<String, UntypedNode> filhos = new LinkedHashMap<>();
            mapa.forEach((k, v) -> filhos.put(String.valueOf(k), paraUntyped(v)));
            return new UntypedObject(filhos);
        }
        if (valor instanceof Iterable<?> itens) {
            List<UntypedNode> filhos = new ArrayList<>();
            itens.forEach(v -> filhos.add(paraUntyped(v)));
            return new UntypedArray(filhos);
        }
        if (valor instanceof Object[] vetor) {
            return paraUntyped(Arrays.asList(vetor));
        }
        return new UntypedString(valor.toString());
    }

    public DossierDto obter(String id) {
        return exigir(api.v1().dossies().byDossierId(id).get(), "a leitura do dossiê");
    }

    /** Espera {@code outcome} deixar de ser nulo (dossiê assentado). Prazo padrão 150 s. */
    public DossierDto aguardar(String id) {
        return aguardar(id, OpcoesAguardar.padrao());
    }

    public DossierDto aguardar(String id, OpcoesAguardar opcoes) {
        return Aguardar.aguardar(
                o -> api.v1().dossies().byDossierId(id).get(cfg -> cfg.options.addAll(o)),
                // settledAt cobre um outcome novo no servidor que o enum gerado não conhece (viria nulo).
                dossie -> dossie.getOutcome() != null || dossie.getSettledAt() != null,
                opcoes.prazoOu(PRAZO_PADRAO), id, interno.relogio(), "o dossiê");
    }

    /** Resultado do dossiê ({@code GET /v1/dossie-resultados/{id}}), disponível depois de assentado. */
    public DossierResultDto resultado(String id) {
        return exigir(api.v1().dossieResultados().byDos(id).get(), "o resultado do dossiê");
    }

    public DossieEResultado criarEAguardarResultado(CriarParams params) {
        return criarEAguardarResultado(params, OpcoesAguardar.padrao());
    }

    public DossieEResultado criarEAguardarResultado(CriarParams params, OpcoesAguardar opcoes) {
        DossierDto criado = criar(params);
        String id = Comum.exigirId(criado.getId(), "a criação do dossiê");
        DossierDto dossie = aguardar(id, opcoes);
        return new DossieEResultado(dossie, resultado(id));
    }

    /** Pede o cancelamento; repetir é seguro. */
    public DossierDto cancelar(String id) {
        return exigir(api.v1().dossies().byDossierId(id).cancel().post(), "o cancelamento do dossiê");
    }

    @Override
    public String toString() {
        return "Dossies";
    }
}
