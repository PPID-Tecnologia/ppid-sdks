// Exemplo: criar um dossiê, aguardar o desfecho e ler o resultado.
// Compilar e rodar (Java 17+, no servidor), com o jar do SDK e dependências no classpath:
//   PPID_CHAVE=sbx_key_... PPID_PRODUTO=prd_... java -cp "<classpath do SDK>" Dossie.java
import br.com.ppid.sdk.PpidClient;
import br.com.ppid.sdk.nucleo.PpidError;
import br.com.ppid.sdk.nucleo.PpidTempoEsgotado;
import br.com.ppid.sdk.produtos.Dossies;

public class Dossie {
    public static void main(String[] args) {
        String chave = System.getenv().getOrDefault("PPID_CHAVE", "");
        String produto = System.getenv().getOrDefault("PPID_PRODUTO", "");
        PpidClient cliente = PpidClient.builder().chave(chave).build();

        try {
            Dossies.DossieEResultado r = cliente.dossies().criarEAguardarResultado(
                    Dossies.CriarParams.builder()
                            .produtoId(produto)
                            .entrada("cpf", "00000000191") // entradas do seu produto
                            // .cenarioSandbox("completo") // só na sandbox
                            .build());
            System.out.println("ambiente=" + cliente.ambiente() + " dossiê=" + r.dossie().getId()
                    + " desfecho=" + r.dossie().getOutcome());
            System.out.println(r.resultado());
        } catch (PpidTempoEsgotado e) {
            System.err.println("o dossiê " + e.operacaoId() + " ainda não assentou; consulte depois com dossies().obter");
            System.exit(1);
        } catch (PpidError e) {
            System.err.println("erro " + e.status() + " " + e.code() + ": "
                    + (e.detail() != null ? e.detail() : e.title()) + " (correlação " + e.correlationId() + ")");
            System.exit(1);
        }
    }
}
