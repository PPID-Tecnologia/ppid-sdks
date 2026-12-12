<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\E2E;

use PHPUnit\Framework\TestCase;
use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;
use Ppid\Sdk\Produtos\Imagem;

/**
 * e2e na sandbox da PPID (tenant dedicado). Roda com `composer test:e2e`.
 * Variáveis obrigatórias: PPID_SDK_TEST_KEY (chave sbx_key_), PPID_SDK_TEST_PRODUTO (prd_…
 * de dossiê habilitado) e PPID_SDK_TEST_ENTRADAS (JSON das entradas). Faltou uma ⇒ falha.
 */
final class SandboxE2ETest extends TestCase
{
    private static PpidClient $cliente;
    private static string $produtoId;
    /** @var array<string, mixed> */
    private static array $entradas;

    protected function setUp(): void
    {
        if (isset(self::$cliente)) {
            return;
        }
        $faltando = [];
        foreach (['PPID_SDK_TEST_KEY', 'PPID_SDK_TEST_PRODUTO', 'PPID_SDK_TEST_ENTRADAS'] as $nome) {
            $valor = getenv($nome);
            if ($valor === false || trim($valor) === '') {
                $faltando[] = $nome;
            }
        }
        if ($faltando !== []) {
            throw new \RuntimeException(
                'e2e na sandbox: faltam variáveis de ambiente: ' . implode(', ', $faltando) . '. '
                . 'Defina PPID_SDK_TEST_KEY (chave sbx_key_ do tenant dedicado), PPID_SDK_TEST_PRODUTO (prd_…) e '
                . 'PPID_SDK_TEST_ENTRADAS (JSON das entradas do produto). O e2e não é ignorado sem elas: falha.'
            );
        }
        $chave = trim((string) getenv('PPID_SDK_TEST_KEY'));
        if (!str_starts_with($chave, 'sbx_key_')) {
            // Nunca imprime a chave. Só a sandbox é aceita.
            throw new \RuntimeException('e2e na sandbox: PPID_SDK_TEST_KEY precisa ser uma chave sbx_key_ (chaves de produção são recusadas).');
        }
        $entradas = json_decode((string) getenv('PPID_SDK_TEST_ENTRADAS'), true);
        if (!is_array($entradas) || ($entradas !== [] && array_is_list($entradas))) {
            throw new \RuntimeException('e2e na sandbox: PPID_SDK_TEST_ENTRADAS deve ser um objeto JSON válido.');
        }
        self::$entradas = $entradas;
        self::$produtoId = trim((string) getenv('PPID_SDK_TEST_PRODUTO'));
        self::$cliente = new PpidClient(new PpidClientOptions(chave: $chave));
    }

    private static function fixture(string $nome): Imagem
    {
        $bytes = file_get_contents(__DIR__ . '/../../contrato/fixtures/' . $nome);
        self::assertNotFalse($bytes);

        return Imagem::deBytes($bytes);
    }

    public function testE1_whoami(): void
    {
        self::assertSame('sandbox', self::$cliente->ambiente());
        $quem = self::$cliente->api()->v1()->whoami()->get()->wait();
        self::assertNotNull($quem);
        self::assertSame('sandbox', $quem->getEnvironment()?->value());
        self::assertNotEmpty($quem->getTenantId());
    }

    public function testE2_dossie_completo(): void
    {
        $r = self::$cliente->dossies()->criarEAguardarResultado(self::$produtoId, self::$entradas, cenarioSandbox: 'completo');
        self::assertSame('complete', $r->dossie->getOutcome()?->value());
        self::assertNotNull($r->resultado);
    }

    public function testE3_facematch_match(): void
    {
        $r = self::$cliente->facematch()->verificar(
            documento: self::fixture('documento-sintetico.jpg'),
            selfie: self::fixture('rosto-sintetico.jpg'),
            cenarioSandbox: 'match',
        );
        self::assertSame('concluida', $r->getEstado()?->value());
        self::assertSame('match', $r->getCenario());
    }

    public function testE4_liveness_passiva_aprovada(): void
    {
        $r = self::$cliente->livenessPassiva()->verificar(
            imagem: self::fixture('rosto-sintetico.jpg'),
            cenarioSandbox: 'aprovada',
        );
        self::assertSame('concluida', $r->getEstado()?->value());
    }

    public function testE5_liveness_ativa_abre_sessao(): void
    {
        $sessao = self::$cliente->liveness()->abrirSessao(cenarioSandbox: 'aprovada');
        self::assertStringStartsWith('https://', $sessao->captureUrl);
        $campos = array_keys(get_object_vars($sessao));
        sort($campos);
        self::assertSame(['captureUrl', 'expiraEm', 'id'], $campos);
        $lida = self::$cliente->liveness()->obter($sessao->id);
        // Ainda não foi capturada: sem estado final.
        self::assertNotContains(
            $lida->getEstado()?->value(),
            ['aprovada', 'reprovada', 'inconclusiva', 'expirada', 'cancelada', 'falha_tecnica'],
        );
    }

    public function testE7_liveness_passiva_abre_captura(): void
    {
        $aberta = self::$cliente->livenessPassiva()->abrirCaptura(cenarioSandbox: 'aprovada');
        $campos = array_keys(get_object_vars($aberta));
        sort($campos);
        self::assertSame(['captureUrl', 'expiraEm', 'id'], $campos);
        // Sem imprimir a URL: o token de captura está no fragmento (assertTrue não mostra o valor na falha).
        self::assertTrue(str_starts_with($aberta->captureUrl, 'https://'), 'captureUrl deveria começar com https://');
        self::assertTrue(str_contains($aberta->captureUrl, '#t='), 'captureUrl deveria trazer o token no fragmento #t=');
        $lida = self::$cliente->livenessPassiva()->obter($aberta->id);
        // Ninguém capturou ainda: a operação espera o envio da página.
        self::assertSame('aguardando_envio', $lida->getEstado()?->value());
    }

    public function testE6_idempotencia(): void
    {
        $chave = bin2hex(random_bytes(16));
        $a = self::$cliente->dossies()->criar(self::$produtoId, self::$entradas, chaveIdempotencia: $chave, cenarioSandbox: 'completo');
        $b = self::$cliente->dossies()->criar(self::$produtoId, self::$entradas, chaveIdempotencia: $chave, cenarioSandbox: 'completo');
        self::assertNotEmpty($a->getId());
        self::assertSame($a->getId(), $b->getId());
    }
}
