// Exemplo: criar um dossiê, aguardar o desfecho e ler o resultado.
// Uso (Node 22+, no servidor): PPID_CHAVE=sbx_key_... PPID_PRODUTO=prd_... npx tsx dossie.ts
import { PpidClient, PpidError, PpidTempoEsgotado } from '@ppid-tecnologia/sdk';

const cliente = new PpidClient({ chave: process.env.PPID_CHAVE ?? '' });

try {
  const { dossie, resultado } = await cliente.dossies.criarEAguardarResultado({
    produtoId: process.env.PPID_PRODUTO ?? '',
    entradas: { cpf: '00000000191' }, // entradas do seu produto
    // cenarioSandbox: 'completo', // só na sandbox
  });
  console.log(`ambiente=${cliente.ambiente} dossiê=${dossie.id} desfecho=${dossie.outcome}`);
  console.log(JSON.stringify(resultado, null, 2));
} catch (erro) {
  if (erro instanceof PpidTempoEsgotado) {
    console.error(`o dossiê ${erro.operacaoId} ainda não assentou; consulte depois com dossies.obter`);
  } else if (erro instanceof PpidError) {
    console.error(`erro ${erro.status} ${erro.code}: ${erro.detail ?? erro.title} (correlação ${erro.correlationId})`);
  } else {
    throw erro;
  }
  process.exitCode = 1;
}
