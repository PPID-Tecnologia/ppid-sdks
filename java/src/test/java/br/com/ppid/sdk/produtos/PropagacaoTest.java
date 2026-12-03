package br.com.ppid.sdk.produtos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.ppid.sdk.nucleo.Relogio;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;

/** Registro de ids criados ({@link Propagacao.Recentes}): poda e uso concorrente. */
class PropagacaoTest {
    /** Relógio que só anda quando o teste manda. */
    private static final class RelogioManual implements Relogio {
        final AtomicLong instante = new AtomicLong(1_800_000_000_000L);

        @Override
        public long agora() {
            return instante.get();
        }

        @Override
        public void dormir(long ms) {
            instante.addAndGet(ms);
        }
    }

    @Test
    void entradas_fora_da_janela_saem_no_proximo_registro() {
        RelogioManual relogio = new RelogioManual();
        Propagacao.Recentes recentes = new Propagacao.Recentes(relogio);
        for (int i = 0; i < 100; i++) {
            recentes.registrar("op_" + i);
        }
        assertEquals(100, recentes.tamanho());
        relogio.instante.addAndGet(14_999);
        recentes.registrar("op_novo");
        assertEquals(101, recentes.tamanho());
        relogio.instante.addAndGet(1);
        recentes.registrar("op_mais_novo");
        assertEquals(2, recentes.tamanho());
        assertNull(recentes.limite("op_0"));
        assertEquals(relogio.agora() - 1 + Propagacao.JANELA_MS, recentes.limite("op_novo"));
    }

    @Test
    void registros_e_consultas_em_paralelo_nao_perdem_ids_nem_crescem_sem_limite() throws Exception {
        RelogioManual relogio = new RelogioManual();
        Propagacao.Recentes recentes = new Propagacao.Recentes(relogio);
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            List<Future<?>> futuros = new ArrayList<>();
            for (int t = 0; t < 8; t++) {
                int thread = t;
                futuros.add(pool.submit(() -> {
                    for (int i = 0; i < 500; i++) {
                        String id = "op_" + thread + "_" + i;
                        recentes.registrar(id);
                        assertTrue(recentes.limite(id) != null, "id recém-registrado está na janela");
                    }
                }));
            }
            for (Future<?> f : futuros) {
                f.get(30, TimeUnit.SECONDS);
            }
            assertEquals(4_000, recentes.tamanho());
            relogio.instante.addAndGet(Propagacao.JANELA_MS);
            recentes.registrar("op_ultimo");
            assertEquals(1, recentes.tamanho());
        } finally {
            pool.shutdownNow();
        }
    }
}
