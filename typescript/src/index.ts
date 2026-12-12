export { PpidClient, type OpcoesPpidClient } from './cliente.js';
export { PpidError, PpidTempoEsgotado, type ErroCampo } from './nucleo/erros.js';
export { type Ambiente } from './nucleo/chave.js';
export { type PpidLogger, type Relogio } from './nucleo/relogio.js';
export type { PpidApi } from './gerado/ppidApi.js';
export { verificarWebhook, WebhookInvalido } from './webhooks.js';
export { Dossies, type CriarDossieParams, type DossieEResultado, type OpcoesAguardarDossie } from './produtos/dossies.js';
export { Facematch, type VerificarFacematchParams } from './produtos/facematch.js';
export {
  LivenessPassiva,
  type AbrirCapturaLivenessPassivaParams,
  type CapturaLivenessPassiva,
  type VerificarLivenessPassivaParams,
} from './produtos/liveness-passiva.js';
export { Liveness, type AbrirSessaoParams, type OpcoesAguardarLiveness, type SessaoLiveness } from './produtos/liveness.js';
export type { OpcoesAguardarOperacao, OpcoesObter } from './produtos/aguardar.js';
export type { Imagem } from './produtos/imagem.js';
export type {
  DossierDto,
  DossierResultDto,
  FacematchResultDto,
  LivenessPassivaResultadoDto,
  LivenessResultDto,
} from './gerado/models/index.js';
