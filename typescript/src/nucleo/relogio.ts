/** Relógio injetável: permite testar renovação de token e esperas sem dormir de verdade. */
export interface Relogio {
  /** Instante atual, em milissegundos desde a época Unix. */
  agora(): number;
  /** Espera `ms` milissegundos; rejeita se o `cancelamento` abortar. */
  dormir(ms: number, cancelamento?: AbortSignal): Promise<void>;
}

/** Relógio de verdade (`Date.now` e `setTimeout`). */
export const relogioPadrao: Relogio = {
  agora: () => Date.now(),
  dormir(ms, cancelamento) {
    return new Promise<void>((resolver, rejeitar) => {
      if (cancelamento?.aborted) {
        rejeitar(cancelamento.reason);
        return;
      }
      const aoAbortar = () => {
        clearTimeout(temporizador);
        rejeitar(cancelamento?.reason);
      };
      const temporizador = setTimeout(() => {
        cancelamento?.removeEventListener('abort', aoAbortar);
        resolver();
      }, Math.max(0, ms));
      cancelamento?.addEventListener('abort', aoAbortar, { once: true });
    });
  },
};

/** Registro opcional de eventos. Nunca recebe chave, segredo, `access_token` nem `uploadToken`. */
export interface PpidLogger {
  log(nivel: 'debug' | 'info' | 'warn', evento: string, dados?: Record<string, unknown>): void;
}
