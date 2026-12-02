import { defineConfig } from 'vitest/config';

// e2e contra a sandbox real da PPID. Comando separado do `pnpm test` (unitário).
export default defineConfig({
  test: {
    include: ['test-e2e/**/*.e2e.test.ts'],
    testTimeout: 180_000,
    hookTimeout: 30_000,
    passWithNoTests: false,
  },
});
