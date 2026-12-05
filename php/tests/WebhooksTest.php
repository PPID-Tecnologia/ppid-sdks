<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\TestCase;
use Ppid\Sdk\WebhookInvalido;
use Ppid\Sdk\Webhooks;

/** C16: verificação de webhooks (Standard Webhooks), mesmos casos de `typescript/test/webhooks.test.ts`. */
final class WebhooksTest extends TestCase
{
    private const CORPO = '{"type":"dossie.assentado","data":{"id":"dos_x","outcome":"complete"}}';

    private string $segredoBytes;

    private string $segredo;

    protected function setUp(): void
    {
        $this->segredoBytes = random_bytes(24);
        $this->segredo = 'whsec_' . base64_encode($this->segredoBytes);
    }

    /** HMAC-SHA256 sobre `id.timestamp.corpo`, em base64, no formato `v1,<assinatura>`. */
    private function assinar(string $id, int $timestamp, string $corpo, ?string $bytes = null): string
    {
        return 'v1,' . base64_encode(hash_hmac('sha256', "$id.$timestamp.$corpo", $bytes ?? $this->segredoBytes, true));
    }

    /** @return array<string, string> */
    private static function cabecalhos(string $assinatura, ?int $timestamp = null, string $id = 'msg_1'): array
    {
        return ['webhook-id' => $id, 'webhook-timestamp' => (string) ($timestamp ?? time()), 'webhook-signature' => $assinatura];
    }

    private static function evento(): array
    {
        return ['type' => 'dossie.assentado', 'data' => ['id' => 'dos_x', 'outcome' => 'complete']];
    }

    private static function invalido(callable $chamada): WebhookInvalido
    {
        try {
            $chamada();
        } catch (WebhookInvalido $erro) {
            return $erro;
        }
        self::fail('Era esperado WebhookInvalido');
    }

    #[Test]
    public function C16_assinatura_valida_devolve_o_evento_JSON(): void
    {
        $t = time();
        self::assertSame(self::evento(), Webhooks::verificar(self::CORPO, self::cabecalhos($this->assinar('msg_1', $t, self::CORPO), $t), $this->segredo));
    }

    #[Test]
    public function C16_nomes_de_cabecalho_em_outra_caixa_e_valores_em_lista_PSR_7_tambem_valem(): void
    {
        $t = time();
        $h = ['Webhook-Id' => 'msg_1', 'WEBHOOK-TIMESTAMP' => (string) $t, 'Webhook-Signature' => $this->assinar('msg_1', $t, self::CORPO)];
        self::assertSame(self::evento(), Webhooks::verificar(self::CORPO, $h, $this->segredo));
        $psr7 = ['Webhook-Id' => ['msg_1'], 'Webhook-Timestamp' => [(string) $t], 'Webhook-Signature' => [$this->assinar('msg_1', $t, self::CORPO)]];
        self::assertSame(self::evento(), Webhooks::verificar(self::CORPO, $psr7, $this->segredo));
    }

    #[Test]
    public function C16_corpo_com_bytes_nao_ASCII_e_verificado_byte_a_byte(): void
    {
        $t = time();
        $corpo = '{"type":"x","data":{"nome":"João"}}';
        self::assertSame(['type' => 'x', 'data' => ['nome' => 'João']], Webhooks::verificar($corpo, self::cabecalhos($this->assinar('msg_1', $t, $corpo), $t), $this->segredo));
    }

    #[Test]
    public function C16_assinatura_errada_da_WebhookInvalido(): void
    {
        $t = time();
        $errada = $this->assinar('msg_1', $t, self::CORPO, random_bytes(24));
        $erro = self::invalido(fn () => Webhooks::verificar(self::CORPO, self::cabecalhos($errada, $t), $this->segredo));
        self::assertStringContainsString('assinatura não confere', $erro->getMessage());
    }

    #[Test]
    public function C16_corpo_adulterado_da_WebhookInvalido(): void
    {
        $t = time();
        $erro = self::invalido(fn () => Webhooks::verificar(self::CORPO . ' ', self::cabecalhos($this->assinar('msg_1', $t, self::CORPO), $t), $this->segredo));
        self::assertStringContainsString('assinatura não confere', $erro->getMessage());
    }

    #[Test]
    public function C16_timestamp_com_mais_de_5_minutos_da_WebhookInvalido_mesmo_com_assinatura_certa(): void
    {
        $t = time() - 6 * 60;
        $erro = self::invalido(fn () => Webhooks::verificar(self::CORPO, self::cabecalhos($this->assinar('msg_1', $t, self::CORPO), $t), $this->segredo));
        self::assertStringContainsString('5 minutos', $erro->getMessage());
    }

    #[Test]
    public function C16_timestamp_dentro_da_tolerancia_4_min_e_aceito(): void
    {
        $t = time() - 4 * 60;
        self::assertSame(self::evento(), Webhooks::verificar(self::CORPO, self::cabecalhos($this->assinar('msg_1', $t, self::CORPO), $t), $this->segredo));
    }

    #[Test]
    public function C16_cabecalho_ausente_da_WebhookInvalido(): void
    {
        $t = time();
        foreach (['webhook-id', 'webhook-timestamp', 'webhook-signature'] as $ausente) {
            $h = self::cabecalhos($this->assinar('msg_1', $t, self::CORPO), $t);
            unset($h[$ausente]);
            $erro = self::invalido(fn () => Webhooks::verificar(self::CORPO, $h, $this->segredo));
            self::assertStringContainsString('cabeçalhos', $erro->getMessage());
        }
    }

    #[Test]
    public function C16_varias_assinaturas_com_uma_valida_sao_aceitas(): void
    {
        $t = time();
        $lista = $this->assinar('msg_1', $t, self::CORPO, random_bytes(24)) . ' ' . $this->assinar('msg_1', $t, self::CORPO);
        self::assertSame(self::evento(), Webhooks::verificar(self::CORPO, self::cabecalhos($lista, $t), $this->segredo));
    }

    #[Test]
    public function C16_a_mensagem_e_o_rastro_do_erro_nao_trazem_o_segredo(): void
    {
        $t = time();
        foreach ([fn () => Webhooks::verificar(self::CORPO, self::cabecalhos('v1,ruim', $t), $this->segredo), fn () => Webhooks::verificar(self::CORPO, [], $this->segredo)] as $chamada) {
            $erro = self::invalido($chamada);
            $texto = $erro->getMessage() . print_r($erro, true) . $erro->getTraceAsString();
            self::assertStringNotContainsString($this->segredo, $texto);
            self::assertStringNotContainsString(base64_encode($this->segredoBytes), $texto);
            self::assertNull($erro->getPrevious());
        }
    }

    #[Test]
    public function C16_segredo_malformado_da_WebhookInvalido(): void
    {
        $t = time();
        $erro = self::invalido(fn () => Webhooks::verificar(self::CORPO, self::cabecalhos('v1,x', $t), 'whsec_***'));
        self::assertStringContainsString('segredo malformado', $erro->getMessage());
    }

    #[Test]
    public function C16_corpo_assinado_que_nao_e_objeto_JSON_da_WebhookInvalido(): void
    {
        $t = time();
        foreach (['nao json', 'null', '42'] as $corpo) {
            $erro = self::invalido(fn () => Webhooks::verificar($corpo, self::cabecalhos($this->assinar('msg_1', $t, $corpo), $t), $this->segredo));
            self::assertStringContainsString('JSON', $erro->getMessage());
        }
    }
}
