<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes;

use PHPUnit\Framework\Attributes\DataProvider;
use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\TestCase;
use Ppid\Sdk\ErroCampo;
use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;
use Ppid\Sdk\Produtos\Aguardar;
use Ppid\Sdk\Produtos\IdsRecentes;
use Ppid\Sdk\Produtos\Imagem;
use Ppid\Sdk\Testes\Ensaio\Chaves;
use Ppid\Sdk\Testes\Ensaio\LoggerMemoria;
use Ppid\Sdk\Testes\Ensaio\RelogioFalso;
use Ppid\Sdk\Testes\Ensaio\Servidor;
use Psr\Http\Message\StreamInterface;

/**
 * Fachadas de produto (dossiê, FaceMatch, liveness passiva e ativa, PDFs): mesmos casos e ids da suíte TypeScript
 * (`typescript/test/produtos.test.ts`), menos os de cancelamento (o SDK PHP é síncrono e não tem cancelamento externo).
 */
final class ProdutosTest extends TestCase
{
    private const IMAGEM = "\xff\xd8\xff\xe0\x01\x02\x03\x04\x05";

    private const AGORA = '2026-12-02T12:00:00.000Z';

    private const OPERACAO_FACEMATCH = ['id' => 'fcm_x', 'uploadToken' => 'upl-segredo-facematch', 'expiraEm' => self::AGORA];

    private const OPERACAO_PASSIVA = ['id' => 'lvp_x', 'uploadToken' => 'upl-passiva', 'expiraEm' => self::AGORA];

    private const SESSAO_ABERTA = ['id' => 'lvs_x', 'captureUrl' => 'https://c/', 'captureToken' => 't', 'expiraEm' => self::AGORA];

    private const NAO_PRONTA = ['code' => 'OPERATION_NOT_READY', 'retryable' => true];

    private const NAO_ENCONTRADA = ['code' => 'RESOURCE_NOT_FOUND', 'retryable' => false];

    /** @var list<Servidor> */
    private array $servidores = [];

    protected function tearDown(): void
    {
        foreach ($this->servidores as $srv) {
            $srv->fechar();
        }
        $this->servidores = [];
    }

    /**
     * @param array<string, list<array<string, mixed>>> $rotas
     * @param array<string, mixed> $opcoes argumentos nomeados extras de PpidClientOptions
     * @return array{Servidor, array{chave: string, clientId: string, segredo: string}, PpidClient}
     */
    private function montar(array $rotas, array $opcoes = []): array
    {
        $chave = Chaves::gerar();
        $srv = Servidor::iniciar($rotas);
        $this->servidores[] = $srv;
        $cliente = new PpidClient(new PpidClientOptions(...['chave' => $chave['chave'], 'urlBase' => $srv->url, ...$opcoes]));
        return [$srv, $chave, $cliente];
    }

    private static function b64(): string
    {
        return base64_encode(self::IMAGEM);
    }

    /** @return array<string, mixed> */
    private static function dossie(string $estado, ?string $outcome, string $id = 'dos_0aaaaaaaaaaaaaaaaaaaaaaaaa'): array
    {
        return [
            'id' => $id,
            'state' => $estado,
            'product' => ['id' => 'prd_x', 'version' => 1],
            'offer' => ['id' => 'ofe_x'],
            'admittedAt' => self::AGORA,
            'deadline' => self::AGORA,
            'outcome' => $outcome,
            'dispatchedAt' => null,
            'settledAt' => null,
            'resultAvailable' => $outcome !== null,
            'cancelRequestedAt' => null,
        ];
    }

    /** @return array<string, mixed> */
    private static function facematch(string $estado): array
    {
        return ['id' => 'fcm_x', 'estado' => $estado, 'decisao' => $estado === 'concluida' ? 'match' : null, 'motivo' => null, 'score' => null, 'limiar' => null, 'qualidade' => null, 'tentativas' => 1, 'concluidoEm' => null, 'livenessSessionId' => null, 'origem' => null];
    }

    /** @return array<string, mixed> */
    private static function passiva(string $estado, ?string $desfecho = null): array
    {
        return ['id' => 'lvp_x', 'estado' => $estado, 'desfecho' => $desfecho, 'nota' => null, 'criadoEm' => self::AGORA, 'concluidoEm' => null];
    }

    /** @return array<string, mixed> */
    private static function sessao(string $estado): array
    {
        return ['id' => 'lvs_x', 'estado' => $estado, 'decisao' => null, 'motivo' => null];
    }

    private static function erro(callable $chamada): \Throwable
    {
        try {
            $chamada();
        } catch (\Throwable $erro) {
            return $erro;
        }
        self::fail('Era esperada uma exceção');
    }

    private static function ppidError(callable $chamada): PpidError
    {
        $erro = self::erro($chamada);
        self::assertInstanceOf(PpidError::class, $erro, (string) $erro);
        return $erro;
    }

    /** @return array<string, mixed> */
    private static function corpo(array $chamada): array
    {
        return json_decode($chamada['corpo'], true, 32, JSON_THROW_ON_ERROR);
    }

    /**
     * Chaves de objeto em ordem, recursivamente: compara o JSON sem depender da ordem dos campos e sem afrouxar
     * tipos (`assertSame` dos dois lados).
     */
    private static function ordenado(mixed $valor): mixed
    {
        if (!is_array($valor)) {
            return $valor;
        }
        $valor = array_map(self::ordenado(...), $valor);
        if (!array_is_list($valor)) {
            ksort($valor);
        }
        return $valor;
    }

    // ---- dossiês ----

    #[Test]
    public function C13_aguardar_espera_o_Retry_After_e_devolve_o_dossie_assentado(): void
    {
        $relogio = new RelogioFalso();
        $id = 'dos_0aaaaaaaaaaaaaaaaaaaaaaaaa';
        [$srv, , $cliente] = $this->montar(["GET /v1/dossies/$id" => [
            Servidor::json(200, self::dossie('admitted', null), ['Retry-After' => '1']),
            Servidor::json(200, self::dossie('admitted', null), ['Retry-After' => '1']),
            Servidor::json(200, self::dossie('settled', 'complete')),
        ]], ['relogio' => $relogio]);
        $resultado = $cliente->dossies()->aguardar($id);
        self::assertSame('settled', $resultado->getState()?->value());
        self::assertSame('complete', $resultado->getOutcome()?->value());
        self::assertCount(3, $srv->doCaminho('GET', "/v1/dossies/$id"));
        self::assertSame([1000, 1000], $relogio->esperas);
    }

    #[Test]
    public function C13_sem_Retry_After_espera_2_s_entre_leituras(): void
    {
        $relogio = new RelogioFalso();
        [, , $cliente] = $this->montar(['GET /v1/dossies/dos_a' => [
            Servidor::json(200, self::dossie('admitted', null)),
            Servidor::json(200, self::dossie('settled', 'complete')),
        ]], ['relogio' => $relogio]);
        $cliente->dossies()->aguardar('dos_a');
        self::assertSame([2000], $relogio->esperas);
    }

    #[Test]
    public function C13_prazo_menor_que_o_necessario_da_PpidTempoEsgotado_com_o_id(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies/dos_lento' => [
            Servidor::json(200, self::dossie('admitted', null, 'dos_lento'), ['Retry-After' => '1']),
        ]], ['relogio' => $relogio]);
        $erro = self::erro(fn () => $cliente->dossies()->aguardar('dos_lento', prazoMs: 1500));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro);
        self::assertSame('dos_lento', $erro->operacaoId);
        // 1000 + 500 (o que sobra do prazo), com a última leitura no prazo.
        self::assertSame([1000, 500], $relogio->esperas);
        self::assertCount(3, $srv->doCaminho('GET', '/v1/dossies/dos_lento'));
    }

    #[Test]
    public function prazo_vencido_com_o_GET_em_voo_vira_PpidTempoEsgotado_sem_esperar_o_timeoutMs(): void
    {
        [$srv, , $cliente] = $this->montar(['GET /v1/facematch/fcm_a' => [Servidor::pendurar()]]);
        $inicio = microtime(true);
        $erro = self::erro(fn () => $cliente->facematch()->aguardar('fcm_a', prazoMs: 300));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro, (string) $erro);
        self::assertSame('fcm_a', $erro->operacaoId);
        self::assertLessThan(2.0, microtime(true) - $inicio);
        self::assertCount(1, $srv->doCaminho('GET', '/v1/facematch/fcm_a'));
    }

    #[Test]
    public function criarEAguardarResultado_cria_com_Idempotency_Key_e_cenario_espera_e_le_o_resultado(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/dossies' => [Servidor::json(201, self::dossie('admitted', null, 'dos_novo'))],
            'GET /v1/dossies/dos_novo' => [
                Servidor::json(200, self::dossie('dispatched', null, 'dos_novo')),
                Servidor::json(200, self::dossie('settled', 'complete', 'dos_novo')),
            ],
            'GET /v1/dossie-resultados/dos_novo' => [Servidor::json(200, ['id' => 'dos_novo', 'response' => new \stdClass()])],
        ], ['relogio' => $relogio]);
        $pronto = $cliente->dossies()->criarEAguardarResultado(
            produtoId: 'prd_x',
            entradas: ['cpf' => '12345678909', 'dados' => ['nome' => 'Fulano']],
            cenarioSandbox: 'completo',
        );
        self::assertSame('complete', $pronto->dossie->getOutcome()?->value());
        self::assertSame('dos_novo', $pronto->resultado->getId());
        $criacao = $srv->doCaminho('POST', '/v1/dossies')[0];
        self::assertMatchesRegularExpression('/^[0-9a-f-]{36}$/', $criacao['cabecalhos']['idempotency-key']);
        self::assertSame('completo', $criacao['cabecalhos']['x-sandbox-scenario']);
        self::assertSame(self::ordenado(['productId' => 'prd_x', 'inputs' => ['cpf' => '12345678909', 'dados' => ['nome' => 'Fulano']]]), self::ordenado(self::corpo($criacao)));
    }

    /** @return iterable<string, array{mixed, string}> entradas ⇒ `inputs` que o TS mandaria (`JSON.stringify`) */
    public static function entradasFieis(): iterable
    {
        yield 'lista vazia no topo' => [['cpf' => '1', 'l' => []], '{"cpf":"1","l":[]}'];
        yield 'só lista vazia dentro de objeto' => [['o' => ['l' => []]], '{"o":{"l":[]}}'];
        yield 'lista vazia ao lado de campo em objeto' => [['o' => ['a' => 1, 'l' => []]], '{"o":{"a":1,"l":[]}}'];
        yield 'objeto vazio por stdClass' => [['o' => new \stdClass(), 'r' => ['from' => 1.0, 'to' => 2.5]], '{"o":{},"r":{"from":1,"to":2.5}}'];
        yield 'objeto vazio por ArrayObject' => [['o' => new \ArrayObject()], '{"o":{}}'];
        yield 'entradas vazias' => [[], '{}'];
        yield 'listas de objetos, de listas e texto não ASCII' => [['m' => [['a' => []], [1, 'x/y']], 'nome' => 'João'], '{"m":[{"a":[]},[1,"x/y"]],"nome":"João"}'];
    }

    #[Test]
    #[DataProvider('entradasFieis')]
    public function criar_envia_as_entradas_como_o_TS_com_listas_vazias_e_objetos_aninhados(array $entradas, string $inputs): void
    {
        [$srv, , $cliente] = $this->montar(['POST /v1/dossies' => [Servidor::json(201, self::dossie('admitted', null))]]);
        $cliente->dossies()->criar(produtoId: 'prd_x', entradas: $entradas);
        $criacao = $srv->doCaminho('POST', '/v1/dossies')[0];
        self::assertSame('{"productId":"prd_x","inputs":' . $inputs . '}', $criacao['corpo']);
        json_decode($criacao['corpo'], flags: JSON_THROW_ON_ERROR);
        self::assertStringStartsWith('application/json', $criacao['cabecalhos']['content-type']);
    }

    #[Test]
    public function entradas_que_nao_sao_mapa_nem_viram_JSON_falham_antes_da_rede(): void
    {
        [$srv, , $cliente] = $this->montar([]);
        foreach ([['a', 'b'], ['x' => NAN], ['x' => "\xff"]] as $entradas) {
            $erro = self::ppidError(fn () => $cliente->dossies()->criar(produtoId: 'prd_x', entradas: $entradas));
            self::assertSame('ENTRADAS_INVALIDAS', $erro->code);
        }
        self::assertCount(0, $srv->chamadas());
    }

    #[Test]
    public function criar_respeita_a_chaveIdempotencia_informada_e_cancelar_devolve_o_dossie(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/dossies' => [Servidor::json(200, self::dossie('admitted', null))],
            'POST /v1/dossies/dos_a/cancel' => [Servidor::json(202, self::dossie('admitted', null))],
        ]);
        $cliente->dossies()->criar(produtoId: 'prd_x', entradas: [], chaveIdempotencia: 'minha-chave-1');
        self::assertSame('minha-chave-1', $srv->doCaminho('POST', '/v1/dossies')[0]['cabecalhos']['idempotency-key']);
        $cancelado = $cliente->dossies()->cancelar('dos_a');
        self::assertSame('admitted', $cancelado->getState()?->value());
        self::assertCount(1, $srv->doCaminho('POST', '/v1/dossies/dos_a/cancel'));
    }

    // ---- facematch ----

    #[Test]
    public function C14_cria_envia_com_o_uploadToken_e_aguarda_concluida(): void
    {
        $relogio = new RelogioFalso();
        $logger = new LoggerMemoria();
        [$srv, $chave, $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::json(202, ['tentativas' => 1])],
            'GET /v1/facematch/fcm_x' => [
                Servidor::json(200, self::facematch('processando'), ['Retry-After' => '1']),
                Servidor::json(200, self::facematch('processando'), ['Retry-After' => '1']),
                Servidor::json(200, self::facematch('concluida')),
            ],
        ], ['relogio' => $relogio, 'logger' => $logger]);
        $resultado = $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: self::b64(), cenarioSandbox: 'match');
        self::assertSame('concluida', $resultado->getEstado()?->value());
        $abertura = $srv->doCaminho('POST', '/v1/facematch')[0];
        self::assertMatchesRegularExpression('/^[0-9a-f-]{36}$/', $abertura['cabecalhos']['idempotency-key']);
        self::assertSame('match', $abertura['cabecalhos']['x-sandbox-scenario']);
        $envio = $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens');
        self::assertCount(1, $envio);
        self::assertSame('Bearer upl-segredo-facematch', $envio[0]['cabecalhos']['authorization']);
        self::assertSame(['documento' => self::b64(), 'selfie' => self::b64()], self::corpo($envio[0]));
        self::assertSame([1000, 1000], $relogio->esperas);
        // C18: nem chave, nem segredo, nem tokens nos logs.
        $tudo = $logger->tudo();
        foreach ([$chave['chave'], $chave['segredo'], 'tok-1', 'upl-segredo-facematch'] as $segredo) {
            self::assertStringNotContainsString($segredo, $tudo);
        }
    }

    #[Test]
    public function C14_envio_sem_resposta_conexao_fechada_e_repetido_uma_vez(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::derrubar(), Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('concluida'))],
        ], ['relogio' => new RelogioFalso()]);
        $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertCount(2, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
    }

    #[Test]
    public function C14_envio_derrubado_duas_vezes_da_erro_de_rede_sem_terceira_tentativa(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::derrubar()],
        ], ['relogio' => new RelogioFalso()]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM)));
        self::assertSame('FALHA_DE_REDE', $erro->code);
        self::assertStringNotContainsString('upl-segredo-facematch', $erro->getMessage());
        self::assertStringNotContainsString('upl-segredo-facematch', print_r($erro, true));
        self::assertCount(2, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
    }

    #[Test]
    public function C14_409_OPERATION_NOT_OPEN_na_repeticao_com_estado_diferente_de_aberta_segue_aguardando(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::derrubar(), Servidor::problema(409, ['code' => 'OPERATION_NOT_OPEN'])],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('processando')), Servidor::json(200, self::facematch('concluida'))],
        ], ['relogio' => new RelogioFalso()]);
        $resultado = $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertSame('concluida', $resultado->getEstado()?->value());
        self::assertCount(2, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
    }

    #[Test]
    public function C14_409_OPERATION_NOT_OPEN_com_a_operacao_ainda_aberta_e_erro(): void
    {
        [, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::derrubar(), Servidor::problema(409, ['code' => 'OPERATION_NOT_OPEN'])],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('aberta'))],
        ], ['relogio' => new RelogioFalso()]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM)));
        self::assertSame(409, $erro->status);
        self::assertSame('OPERATION_NOT_OPEN', $erro->code);
    }

    #[Test]
    public function C11b_imagem_grande_demais_da_PpidError_413_com_o_code_do_servidor_sem_repetir_o_envio(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(413, ['code' => 'PAYLOAD_TOO_LARGE'])],
        ], ['relogio' => new RelogioFalso()]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM)));
        self::assertSame(413, $erro->status);
        self::assertSame('PAYLOAD_TOO_LARGE', $erro->code);
        self::assertCount(1, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
    }

    #[Test]
    public function com_livenessSessionId_abre_com_a_sessao_e_nao_manda_selfie(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('concluida'))],
        ]);
        $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), livenessSessionId: 'lvs_a');
        self::assertSame(['livenessSessionId' => 'lvs_a'], self::corpo($srv->doCaminho('POST', '/v1/facematch')[0]));
        self::assertSame(['documento' => self::b64()], self::corpo($srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens')[0]));
    }

    #[Test]
    public function imagem_em_texto_que_nao_e_base64_falha_antes_de_qualquer_chamada(): void
    {
        [$srv, , $cliente] = $this->montar([]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: 'isto não é base64!'));
        self::assertSame('IMAGEM_INVALIDA', $erro->code);
        self::assertStringContainsString('documento', (string) $erro->detail);
        self::assertCount(0, $srv->chamadas());
    }

    #[Test]
    public function data_URL_e_aceita_como_base64(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('concluida'))],
        ]);
        $cliente->facematch()->verificar(documento: 'data:image/jpeg;base64,' . self::b64(), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertSame(self::b64(), self::corpo($srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens')[0])['documento']);
    }

    #[Test]
    public function base64_url_safe_sem_preenchimento_e_com_quebras_de_linha_vira_base64_comum(): void
    {
        $bytes = "\xfb\xff\xbf\x00\x01";
        $urlSafe = rtrim(strtr(base64_encode($bytes), '+/', '-_'), '=');
        self::assertSame(base64_encode($bytes), Imagem::deBase64(chunk_split($urlSafe, 2, "\n"))->base64());
        self::assertSame(base64_encode($bytes), Imagem::deBytes($bytes)->base64());
        $vazia = self::ppidError(fn () => Imagem::deBytes('', 'selfie'));
        self::assertSame('IMAGEM_INVALIDA', $vazia->code);
        self::assertStringContainsString('selfie', (string) $vazia->detail);
        self::assertStringNotContainsString(self::IMAGEM, print_r(Imagem::deBytes(self::IMAGEM), true));
    }

    // ---- liveness passiva ----

    #[Test]
    public function liveness_passiva_cria_envia_a_imagem_com_o_uploadToken_e_aguarda_concluida(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, self::OPERACAO_PASSIVA)],
            'POST /v1/liveness-passiva/lvp_x/imagem' => [Servidor::json(200, ['id' => 'lvp_x', 'estado' => 'processando'])],
            'GET /v1/liveness-passiva/lvp_x' => [
                Servidor::json(200, ['id' => 'lvp_x', 'estado' => 'processando', 'desfecho' => null, 'nota' => '0.9100', 'criadoEm' => self::AGORA, 'concluidoEm' => null]),
                Servidor::json(200, ['id' => 'lvp_x', 'estado' => 'concluida', 'desfecho' => 'aprovada', 'nota' => '0.9100', 'criadoEm' => self::AGORA, 'concluidoEm' => null]),
            ],
        ], ['relogio' => new RelogioFalso()]);
        $resultado = $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM), modo: 'sincrono', cenarioSandbox: 'aprovada');
        self::assertSame('concluida', $resultado->getEstado()?->value());
        self::assertSame('aprovada', $resultado->getDesfecho()?->value());
        $envio = $srv->doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem')[0];
        self::assertSame('Bearer upl-passiva', $envio['cabecalhos']['authorization']);
        self::assertSame(['imagem' => self::b64(), 'modo' => 'sincrono'], self::corpo($envio));
        self::assertSame('aprovada', $srv->doCaminho('POST', '/v1/liveness-passiva')[0]['cabecalhos']['x-sandbox-scenario']);
    }

    #[Test]
    public function o_envio_da_imagem_da_passiva_e_repetido_pelo_nucleo_quando_a_conexao_cai(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, self::OPERACAO_PASSIVA)],
            'POST /v1/liveness-passiva/lvp_x/imagem' => [Servidor::derrubar(), Servidor::json(202, new \stdClass())],
            'GET /v1/liveness-passiva/lvp_x' => [Servidor::json(200, self::passiva('concluida', 'aprovada'))],
        ], ['relogio' => new RelogioFalso()]);
        $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM));
        self::assertCount(2, $srv->doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem'));
    }

    // ---- liveness passiva pela página hospedada (abrirCaptura) ----

    #[Test]
    public function abrirCaptura_devolve_so_id_captureUrl_e_expiraEm_e_manda_returnUrl_e_estiloId_no_corpo(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, [
                'id' => 'lvp_x',
                'uploadToken' => 'upl-segredo',
                'captureToken' => 'cap-segredo',
                'captureUrl' => 'https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo',
                'expiraEm' => self::AGORA,
            ])],
        ]);
        $aberta = $cliente->livenessPassiva()->abrirCaptura(returnUrl: 'https://cliente.exemplo/volta', estiloId: 'est_x', cenarioSandbox: 'aprovada');
        $campos = array_keys(get_object_vars($aberta));
        sort($campos);
        self::assertSame(['captureUrl', 'expiraEm', 'id'], $campos);
        self::assertSame('lvp_x', $aberta->id);
        self::assertSame('https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo', $aberta->captureUrl);
        self::assertSame(self::AGORA, $aberta->expiraEm->format('Y-m-d\TH:i:s.v\Z'));
        $texto = json_encode($aberta) . print_r($aberta, true) . var_export($aberta, true);
        self::assertStringNotContainsString('upl-segredo', $texto);
        $pedido = $srv->doCaminho('POST', '/v1/liveness-passiva')[0];
        self::assertSame(self::ordenado(['returnUrl' => 'https://cliente.exemplo/volta', 'estiloId' => 'est_x']), self::ordenado(self::corpo($pedido)));
        self::assertMatchesRegularExpression('/^[0-9a-f-]{36}$/', $pedido['cabecalhos']['idempotency-key']);
        self::assertSame('aprovada', $pedido['cabecalhos']['x-sandbox-scenario']);
    }

    #[Test]
    public function abrirCaptura_sem_parametros_manda_corpo_vazio(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, ['id' => 'lvp_x', 'uploadToken' => 'u', 'captureToken' => 'c', 'captureUrl' => 'https://c/#t=c', 'expiraEm' => self::AGORA])],
        ]);
        $cliente->livenessPassiva()->abrirCaptura();
        self::assertSame('{}', $srv->doCaminho('POST', '/v1/liveness-passiva')[0]['corpo']);
    }

    #[Test]
    public function abrirCaptura_o_prazo_padrao_da_espera_e_expiraEm_mais_30_s(): void
    {
        $relogio = new RelogioFalso();
        $expiraEm = gmdate('Y-m-d\TH:i:s', intdiv($relogio->agora() + 300_000, 1000)) . '.000Z';
        [, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, ['id' => 'lvp_x', 'uploadToken' => 'u', 'captureToken' => 'c', 'captureUrl' => 'https://c/#t=c', 'expiraEm' => $expiraEm])],
            'GET /v1/liveness-passiva/lvp_x' => [Servidor::json(200, self::passiva('aguardando_envio'))],
        ], ['relogio' => $relogio]);
        $cliente->livenessPassiva()->abrirCaptura();
        $erro = self::erro(fn () => $cliente->livenessPassiva()->aguardar('lvp_x'));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro);
        self::assertSame(330_000, array_sum($relogio->esperas));
    }

    #[Test]
    public function liveness_passiva_que_este_cliente_nao_abriu_continua_com_60_s_de_prazo_padrao(): void
    {
        $relogio = new RelogioFalso();
        [, , $cliente] = $this->montar([
            'GET /v1/liveness-passiva/lvp_outra' => [Servidor::json(200, self::passiva('aguardando_envio'))],
        ], ['relogio' => $relogio]);
        $erro = self::erro(fn () => $cliente->livenessPassiva()->aguardar('lvp_outra'));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro);
        self::assertSame(60_000, array_sum($relogio->esperas));
    }

    #[Test]
    public function obter_logo_depois_de_abrirCaptura_repete_o_404_e_le_a_operacao(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, ['id' => 'lvp_x', 'uploadToken' => 'u', 'captureToken' => 'c', 'captureUrl' => 'https://c/#t=c', 'expiraEm' => self::AGORA])],
            'GET /v1/liveness-passiva/lvp_x' => [Servidor::problema(404, self::NAO_ENCONTRADA), Servidor::json(200, self::passiva('aguardando_envio'))],
        ], ['relogio' => $relogio]);
        $aberta = $cliente->livenessPassiva()->abrirCaptura();
        self::assertSame('aguardando_envio', $cliente->livenessPassiva()->obter($aberta->id)->getEstado()?->value());
        self::assertCount(2, $srv->doCaminho('GET', '/v1/liveness-passiva/lvp_x'));
        self::assertSame([250], $relogio->esperas);
    }

    // ---- liveness ativa ----

    #[Test]
    public function C15_abrirSessao_devolve_so_id_captureUrl_e_expiraEm(): void
    {
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, ['id' => 'lvs_x', 'captureUrl' => 'https://captura.ppid.api.br/c#t=abc', 'captureToken' => 'cap-segredo', 'expiraEm' => self::AGORA])],
        ]);
        $aberta = $cliente->liveness()->abrirSessao(returnUrl: 'https://cliente.exemplo/volta', permitirPularCores: true, cenarioSandbox: 'x');
        $campos = array_keys(get_object_vars($aberta));
        sort($campos);
        self::assertSame(['captureUrl', 'expiraEm', 'id'], $campos);
        self::assertSame('lvs_x', $aberta->id);
        self::assertSame('https://captura.ppid.api.br/c#t=abc', $aberta->captureUrl);
        self::assertSame(self::AGORA, $aberta->expiraEm->format('Y-m-d\TH:i:s.v\Z'));
        $texto = json_encode($aberta) . print_r($aberta, true) . var_export($aberta, true);
        self::assertStringNotContainsString('cap-segredo', $texto);
        self::assertSame(self::ordenado(['returnUrl' => 'https://cliente.exemplo/volta', 'permitirPularCores' => true]), self::ordenado(self::corpo($srv->doCaminho('POST', '/v1/liveness/sessoes')[0])));
        self::assertSame('x', $srv->doCaminho('POST', '/v1/liveness/sessoes')[0]['cabecalhos']['x-sandbox-scenario']);
    }

    #[Test]
    public function obter_le_a_sessao(): void
    {
        [, , $cliente] = $this->montar(['GET /v1/liveness/sessoes/lvs_x' => [Servidor::json(200, self::sessao('criada'))]]);
        self::assertSame('criada', $cliente->liveness()->obter('lvs_x')->getEstado()?->value());
    }

    #[Test]
    public function C19_estado_final_expirada_antes_do_prazo_volta_na_hora(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(['GET /v1/liveness/sessoes/lvs_x' => [Servidor::json(200, self::sessao('expirada'))]], ['relogio' => $relogio]);
        $resultado = $cliente->liveness()->aguardar('lvs_x');
        self::assertSame('expirada', $resultado->getEstado()?->value());
        self::assertCount(1, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
        self::assertSame([], $relogio->esperas);
    }

    #[Test]
    public function espera_estados_nao_finais_e_o_prazo_padrao_e_expiraEm_mais_30_s(): void
    {
        $relogio = new RelogioFalso();
        $expiraEm = gmdate('Y-m-d\TH:i:s', intdiv($relogio->agora() + 10_000, 1000)) . '.000Z';
        [, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, ['id' => 'lvs_x', 'captureUrl' => 'https://c/', 'captureToken' => 't', 'expiraEm' => $expiraEm])],
            'GET /v1/liveness/sessoes/lvs_x' => [Servidor::json(200, self::sessao('em_captura'))],
        ], ['relogio' => $relogio]);
        $cliente->liveness()->abrirSessao();
        $erro = self::erro(fn () => $cliente->liveness()->aguardar('lvs_x'));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro);
        self::assertSame(40_000, array_sum($relogio->esperas));
    }

    // ---- propagação ao KYC (operação admitida no Core, ainda não no KYC) ----

    #[Test]
    public function envio_do_FaceMatch_com_409_OPERATION_NOT_READY_duas_vezes_e_repetido_com_backoff_e_conclui(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(409, self::NAO_PRONTA), Servidor::problema(409, self::NAO_PRONTA), Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('concluida'))],
        ], ['relogio' => $relogio]);
        $resultado = $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertSame('concluida', $resultado->getEstado()?->value());
        $envios = $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens');
        self::assertCount(3, $envios);
        // Mesmo corpo e mesmo uploadToken em todas as tentativas.
        self::assertCount(1, array_unique(array_column($envios, 'corpo')));
        foreach ($envios as $envio) {
            self::assertSame('Bearer upl-segredo-facematch', $envio['cabecalhos']['authorization']);
        }
        self::assertSame([250, 500], $relogio->esperas);
    }

    #[Test]
    public function envio_da_liveness_passiva_com_409_OPERATION_NOT_READY_duas_vezes_e_repetido_e_conclui(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, self::OPERACAO_PASSIVA)],
            'POST /v1/liveness-passiva/lvp_x/imagem' => [Servidor::problema(409, self::NAO_PRONTA), Servidor::problema(409, self::NAO_PRONTA), Servidor::json(202, new \stdClass())],
            'GET /v1/liveness-passiva/lvp_x' => [Servidor::json(200, self::passiva('concluida', 'aprovada'))],
        ], ['relogio' => $relogio]);
        $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM));
        self::assertCount(3, $srv->doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem'));
        self::assertSame([250, 500], $relogio->esperas);
    }

    #[Test]
    public function OPERATION_NOT_READY_ate_o_prazo_desiste_no_prazo_com_o_409(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(409, self::NAO_PRONTA)],
        ], ['relogio' => $relogio]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM), prazoMs: 3000));
        self::assertSame(409, $erro->status);
        self::assertSame('OPERATION_NOT_READY', $erro->code);
        // 250 + 500 + 1000 + 1250 (o que sobra do prazo); a última tentativa é no prazo.
        self::assertSame([250, 500, 1000, 1250], $relogio->esperas);
        self::assertCount(5, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
    }

    #[Test]
    public function OPERATION_NOT_READY_sem_prazo_informado_desiste_em_15_s(): void
    {
        $relogio = new RelogioFalso();
        [, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, self::OPERACAO_PASSIVA)],
            'POST /v1/liveness-passiva/lvp_x/imagem' => [Servidor::problema(409, self::NAO_PRONTA)],
        ], ['relogio' => $relogio]);
        $erro = self::ppidError(fn () => $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM)));
        self::assertSame('OPERATION_NOT_READY', $erro->code);
        self::assertSame(15_000, array_sum($relogio->esperas));
        self::assertSame(2000, max($relogio->esperas));
    }

    #[Test]
    public function conflito_409_com_outro_code_nao_e_repetido(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(409, ['code' => 'OPERATION_NOT_OPEN'])],
        ], ['relogio' => $relogio]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM)));
        self::assertSame('OPERATION_NOT_OPEN', $erro->code);
        self::assertCount(1, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
        self::assertSame([], $relogio->esperas);
    }

    #[Test]
    public function obter_logo_depois_de_abrir_a_sessao_repete_o_404_e_le_a_sessao(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, self::SESSAO_ABERTA)],
            'GET /v1/liveness/sessoes/lvs_x' => [Servidor::problema(404, self::NAO_ENCONTRADA), Servidor::json(200, self::sessao('criada'))],
        ], ['relogio' => $relogio]);
        $aberta = $cliente->liveness()->abrirSessao();
        self::assertSame('criada', $cliente->liveness()->obter($aberta->id)->getEstado()?->value());
        self::assertCount(2, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
        self::assertSame([250], $relogio->esperas);
    }

    #[Test]
    public function aguardar_logo_depois_de_criar_repete_o_404_FaceMatch(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::problema(404, self::NAO_ENCONTRADA), Servidor::problema(404, self::NAO_ENCONTRADA), Servidor::json(200, self::facematch('concluida'))],
        ], ['relogio' => $relogio]);
        $resultado = $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertSame('concluida', $resultado->getEstado()?->value());
        self::assertCount(3, $srv->doCaminho('GET', '/v1/facematch/fcm_x'));
        self::assertSame([250, 500], $relogio->esperas);
    }

    #[Test]
    public function prazo_maior_que_15_s_a_espera_pela_chegada_no_envio_ainda_para_em_15_s(): void
    {
        $relogio = new RelogioFalso();
        [, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(409, self::NAO_PRONTA)],
        ], ['relogio' => $relogio]);
        $erro = self::ppidError(fn () => $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM), prazoMs: 120_000));
        self::assertSame('OPERATION_NOT_READY', $erro->code);
        self::assertSame(15_000, array_sum($relogio->esperas));
    }

    #[Test]
    public function C14_com_NOT_READY_409_depois_resposta_perdida_depois_o_reenvio_unico_e_aceito(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/facematch' => [Servidor::json(201, self::OPERACAO_FACEMATCH)],
            'POST /v1/facematch/fcm_x/imagens' => [Servidor::problema(409, self::NAO_PRONTA), Servidor::derrubar(), Servidor::json(202, new \stdClass())],
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, self::facematch('concluida'))],
        ], ['relogio' => $relogio]);
        $resultado = $cliente->facematch()->verificar(documento: Imagem::deBytes(self::IMAGEM), selfie: Imagem::deBytes(self::IMAGEM));
        self::assertSame('concluida', $resultado->getEstado()?->value());
        self::assertCount(3, $srv->doCaminho('POST', '/v1/facematch/fcm_x/imagens'));
        self::assertSame([250], $relogio->esperas);
    }

    #[Test]
    public function nao_encontrado_404_com_outro_code_num_id_recem_criado_nao_e_tolerado(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, self::SESSAO_ABERTA)],
            'GET /v1/liveness/sessoes/lvs_x' => [Servidor::problema(404, ['code' => 'NOT_FOUND'])],
        ], ['relogio' => $relogio]);
        $cliente->liveness()->abrirSessao();
        $erro = self::ppidError(fn () => $cliente->liveness()->obter('lvs_x'));
        self::assertSame('NOT_FOUND', $erro->code);
        self::assertCount(1, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
        self::assertSame([], $relogio->esperas);
    }

    #[Test]
    public function aguardar_com_prazo_menor_que_a_janela_404_ate_o_prazo_da_PpidTempoEsgotado(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, self::SESSAO_ABERTA)],
            'GET /v1/liveness/sessoes/lvs_x' => [Servidor::problema(404, self::NAO_ENCONTRADA)],
        ], ['relogio' => $relogio]);
        $cliente->liveness()->abrirSessao();
        $erro = self::erro(fn () => $cliente->liveness()->aguardar('lvs_x', prazoMs: 1000));
        self::assertInstanceOf(PpidTempoEsgotado::class, $erro);
        self::assertSame([250, 500, 250], $relogio->esperas);
        self::assertCount(4, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
    }

    #[Test]
    public function o_registro_de_ids_criados_e_podado_entradas_fora_da_janela_saem_no_proximo_registro(): void
    {
        $relogio = new RelogioFalso();
        $recentes = new IdsRecentes($relogio);
        for ($i = 0; $i < 100; $i++) {
            $recentes->registrar("op_$i");
        }
        self::assertSame(100, $recentes->tamanho());
        $relogio->avancar(14_999);
        $recentes->registrar('op_novo');
        self::assertSame(101, $recentes->tamanho());
        $relogio->avancar(1);
        $recentes->registrar('op_mais_novo');
        self::assertSame(2, $recentes->tamanho());
        self::assertNull($recentes->limite('op_0'));
        self::assertSame($relogio->agora() - 1 + 15_000, $recentes->limite('op_novo'));
    }

    #[Test]
    public function obter_de_id_desconhecido_da_404_na_hora_sem_repetir(): void
    {
        $relogio = new RelogioFalso();
        $nao = [Servidor::problema(404, self::NAO_ENCONTRADA)];
        [$srv, , $cliente] = $this->montar([
            'GET /v1/liveness/sessoes/lvs_outro' => $nao,
            'GET /v1/facematch/fcm_outro' => $nao,
            'GET /v1/liveness-passiva/lvp_outro' => $nao,
        ], ['relogio' => $relogio]);
        foreach ([fn () => $cliente->liveness()->obter('lvs_outro'), fn () => $cliente->facematch()->obter('fcm_outro'), fn () => $cliente->livenessPassiva()->obter('lvp_outro')] as $ler) {
            self::assertSame(404, self::ppidError($ler)->status);
        }
        self::assertSame(404, self::ppidError(fn () => $cliente->facematch()->aguardar('fcm_outro'))->status);
        self::assertCount(4, array_filter($srv->chamadas(), fn (array $c) => $c['metodo'] === 'GET'));
        self::assertSame([], $relogio->esperas);
    }

    #[Test]
    public function nao_encontrado_404_que_passa_da_janela_de_15_s_sobe(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar([
            'POST /v1/liveness/sessoes' => [Servidor::json(201, self::SESSAO_ABERTA)],
            'GET /v1/liveness/sessoes/lvs_x' => [Servidor::problema(404, self::NAO_ENCONTRADA)],
        ], ['relogio' => $relogio]);
        $cliente->liveness()->abrirSessao();
        self::assertSame(404, self::ppidError(fn () => $cliente->liveness()->obter('lvs_x'))->status);
        self::assertSame(15_000, array_sum($relogio->esperas));
        // Janela vencida: a próxima leitura do mesmo id não espera mais.
        $quantas = count($srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
        self::assertSame(404, self::ppidError(fn () => $cliente->liveness()->aguardar('lvs_x'))->status);
        self::assertCount($quantas + 1, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x'));
        self::assertSame(15_000, array_sum($relogio->esperas));
    }

    // ---- PpidError.erros ----

    #[Test]
    public function PpidError_expoe_os_erros_por_campo_do_problem_json_400(): void
    {
        [, , $cliente] = $this->montar(['POST /v1/dossies' => [Servidor::problema(400, [
            'code' => 'VALIDATION_FAILED',
            'correlationId' => 'cor-1',
            'errors' => [
                ['pointer' => '/inputs/cnpj', 'code' => 'INVALID_FORMAT', 'detail' => 'Use só dígitos.', 'value' => 'nao-deve-aparecer'],
                ['pointer' => '/productId', 'code' => 'REQUIRED'],
            ],
        ])]]);
        $erro = self::ppidError(fn () => $cliente->dossies()->criar(produtoId: 'prd_x', entradas: ['cnpj' => '12.345']));
        self::assertSame(400, $erro->status);
        self::assertContainsOnlyInstancesOf(ErroCampo::class, $erro->erros);
        self::assertSame(
            '[{"pointer":"/inputs/cnpj","code":"INVALID_FORMAT","detail":"Use só dígitos."},{"pointer":"/productId","code":"REQUIRED","detail":null}]',
            json_encode($erro->erros, JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE),
        );
        self::assertStringNotContainsString('nao-deve-aparecer', (string) json_encode($erro->erros));
    }

    #[Test]
    public function PpidError_sem_errors_no_corpo_erros_e_vazio(): void
    {
        [, , $cliente] = $this->montar(['GET /v1/dossies/dos_a' => [Servidor::problema(404, ['code' => 'NOT_FOUND'])]]);
        self::assertSame([], self::ppidError(fn () => $cliente->dossies()->obter('dos_a'))->erros);
    }

    // ---- relatórios em PDF ----

    private static function pdf(): string
    {
        return "%PDF-1.7\n" . str_repeat("\x07", 200_000) . "\n%%EOF";
    }

    #[Test]
    public function C17_relatorioPdf_devolve_um_stream_com_os_mesmos_bytes_servidos(): void
    {
        [$srv, , $cliente] = $this->montar([
            'GET /v1/facematch/fcm_x/relatorio.pdf' => [Servidor::binario(200, self::pdf())],
            'GET /v1/liveness/sessoes/lvs_x/relatorio.pdf' => [Servidor::binario(200, self::pdf())],
        ]);
        $fluxo = $cliente->facematch()->relatorioPdf('fcm_x');
        self::assertInstanceOf(StreamInterface::class, $fluxo);
        self::assertTrue(self::pdf() === $fluxo->getContents());
        self::assertTrue(self::pdf() === (string) $cliente->liveness()->relatorioPdf('lvs_x'));
        $pedido = $srv->doCaminho('GET', '/v1/facematch/fcm_x/relatorio.pdf')[0];
        self::assertSame('Bearer tok-1', $pedido['cabecalhos']['authorization']);
        self::assertSame('application/pdf', $pedido['cabecalhos']['accept']);
        self::assertCount(1, $srv->doCaminho('GET', '/v1/liveness/sessoes/lvs_x/relatorio.pdf'));
    }

    #[Test]
    public function C17_o_timeoutMs_nao_aborta_a_leitura_do_corpo_depois_dos_cabecalhos(): void
    {
        [, , $cliente] = $this->montar(
            ['GET /v1/facematch/fcm_x/relatorio.pdf' => [Servidor::lento(200, self::pdf(), 1000, 700)]],
            ['timeoutMs' => 250],
        );
        $bytes = $cliente->facematch()->relatorioPdf('fcm_x')->getContents();
        self::assertSame(strlen(self::pdf()), strlen($bytes));
        self::assertTrue(self::pdf() === $bytes);
    }

    #[Test]
    public function erro_na_busca_do_PDF_vira_PpidError(): void
    {
        [, , $cliente] = $this->montar(['GET /v1/facematch/fcm_x/relatorio.pdf' => [Servidor::problema(404, ['code' => 'NOT_FOUND'])]]);
        $erro = self::ppidError(fn () => $cliente->facematch()->relatorioPdf('fcm_x'));
        self::assertSame(404, $erro->status);
        self::assertSame('NOT_FOUND', $erro->code);
    }

    // ---- resposta com valor que o SDK não conhece ----

    /** Liga os argumentos no rastro (padrão do PHP sem `php.ini`) enquanto `$fn` roda: prova que o SDK os limpa. */
    private static function comArgumentosNoRastro(callable $fn): mixed
    {
        $antes = ini_set('zend.exception_ignore_args', '0');
        try {
            return $fn();
        } finally {
            ini_set('zend.exception_ignore_args', $antes === false ? '1' : $antes);
        }
    }

    /** `print_r` e `var_dump` da exceção, juntos. */
    private static function despejo(\Throwable $erro): string
    {
        ob_start();
        var_dump($erro);
        return print_r($erro, true) . "\n" . (string) ob_get_clean();
    }

    private static function respostaInvalida(\Throwable $erro, string $valorNovo): void
    {
        self::assertInstanceOf(PpidError::class, $erro, (string) $erro);
        self::assertSame('RESPOSTA_INVALIDA', $erro->code);
        self::assertSame(0, $erro->status);
        self::assertFalse($erro->retryable);
        self::assertStringContainsString('atualize o SDK', (string) $erro->detail);
        self::assertStringNotContainsString($valorNovo, $erro->getMessage());
    }

    #[Test]
    public function estado_desconhecido_na_liveness_ativa_vira_PpidError_RESPOSTA_INVALIDA_no_obter_e_no_aguardar(): void
    {
        [, , $cliente] = $this->montar(['GET /v1/liveness/sessoes/lvs_x' => [Servidor::json(200, self::sessao('estado_novo'))]], ['relogio' => new RelogioFalso()]);
        self::respostaInvalida(self::erro(fn () => $cliente->liveness()->obter('lvs_x')), 'estado_novo');
        self::respostaInvalida(self::erro(fn () => $cliente->liveness()->aguardar('lvs_x', 5_000)), 'estado_novo');
    }

    #[Test]
    public function valor_desconhecido_no_FaceMatch_e_no_dossie_vira_PpidError_RESPOSTA_INVALIDA(): void
    {
        [, , $cliente] = $this->montar([
            'GET /v1/facematch/fcm_x' => [Servidor::json(200, ['decisao' => 'decisao_nova'] + self::facematch('concluida'))],
            'GET /v1/dossies/dos_a' => [Servidor::json(200, self::dossie('settled', 'outcome_novo'))],
        ], ['relogio' => new RelogioFalso()]);
        self::respostaInvalida(self::erro(fn () => $cliente->facematch()->aguardar('fcm_x')), 'decisao_nova');
        self::respostaInvalida(self::erro(fn () => $cliente->dossies()->obter('dos_a')), 'outcome_novo');
    }

    #[Test]
    public function estado_desconhecido_na_resposta_do_envio_da_passiva_vira_RESPOSTA_INVALIDA_sem_o_uploadToken_no_rastro(): void
    {
        $segredo = 'upl-segredo-passiva-7f3a9c';
        [, , $cliente] = $this->montar([
            'POST /v1/liveness-passiva' => [Servidor::json(201, ['uploadToken' => $segredo] + self::OPERACAO_PASSIVA)],
            'POST /v1/liveness-passiva/lvp_x/imagem' => [Servidor::json(200, ['id' => 'lvp_x', 'estado' => 'estado_novo'])],
        ], ['relogio' => new RelogioFalso()]);
        $erro = self::comArgumentosNoRastro(fn () => self::erro(fn () => $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM))));
        self::respostaInvalida($erro, 'estado_novo');
        self::assertStringNotContainsString($segredo, self::despejo($erro));
    }

    #[Test]
    public function repeticao_durante_a_propagacao_relanca_o_erro_sem_os_argumentos_no_rastro(): void
    {
        $segredo = 'upl-segredo-repeticao-41b2';
        $erro = self::comArgumentosNoRastro(fn () => self::erro(fn () => Aguardar::repetirDurantePropagacao(
            (static function (string $token): \Closure {
                return static fn () => throw new \RuntimeException('falha ' . strlen($token));
            })($segredo),
            static fn (\Throwable $e) => false,
            0,
            new RelogioFalso(),
        )));
        self::assertInstanceOf(\RuntimeException::class, $erro);
        self::assertStringNotContainsString($segredo, self::despejo($erro));
        $repetido = self::comArgumentosNoRastro(fn () => self::erro(fn () => Aguardar::repetirDurantePropagacao(
            (static function (string $token): \Closure {
                return static fn () => throw new \RuntimeException('falha ' . strlen($token));
            })($segredo),
            static fn (\Throwable $e) => true,
            0,
            new RelogioFalso(),
        )));
        self::assertStringNotContainsString($segredo, self::despejo($repetido));
    }

    #[Test]
    public function modo_invalido_na_passiva_da_PpidError_MODO_INVALIDO_antes_de_qualquer_chamada(): void
    {
        [$srv, , $cliente] = $this->montar([]);
        foreach (['turbo', 'sincrono,assincrono'] as $modo) {
            $erro = self::ppidError(fn () => $cliente->livenessPassiva()->verificar(imagem: Imagem::deBytes(self::IMAGEM), modo: $modo));
            self::assertSame('MODO_INVALIDO', $erro->code);
            self::assertSame('Modo inválido', $erro->title);
            self::assertSame('O modo da liveness passiva deve ser sincrono ou assincrono.', $erro->detail);
        }
        self::assertCount(0, $srv->chamadas());
    }

    #[Test]
    public function imagem_invalida_aponta_Imagem_deBytes_para_bytes_crus(): void
    {
        $erro = self::ppidError(fn () => Imagem::deBase64(self::IMAGEM, 'documento'));
        self::assertSame('IMAGEM_INVALIDA', $erro->code);
        self::assertStringContainsString('Imagem::deBytes()', (string) $erro->detail);
    }

    // ---- segredos ----

    #[Test]
    public function as_fachadas_nao_expoem_chave_nem_token_ao_serializar_o_cliente(): void
    {
        [, $chave, $cliente] = $this->montar(['GET /v1/dossies/dos_a' => [Servidor::json(200, self::dossie('settled', 'complete'))]]);
        $cliente->dossies()->obter('dos_a');
        $partes = [];
        foreach ([$cliente, $cliente->dossies(), $cliente->facematch(), $cliente->livenessPassiva(), $cliente->liveness()] as $objeto) {
            ob_start();
            var_dump($objeto);
            $partes[] = (string) ob_get_clean();
            $partes[] = print_r($objeto, true);
            $partes[] = (string) json_encode($objeto);
        }
        $texto = implode("\n", $partes);
        foreach ([$chave['chave'], $chave['segredo'], 'tok-1'] as $segredo) {
            self::assertStringNotContainsString($segredo, $texto);
        }
    }

    #[Test]
    public function as_fachadas_sao_as_mesmas_a_cada_chamada(): void
    {
        [, , $cliente] = $this->montar([]);
        self::assertSame($cliente->dossies(), $cliente->dossies());
        self::assertSame($cliente->facematch(), $cliente->facematch());
        self::assertSame($cliente->livenessPassiva(), $cliente->livenessPassiva());
        self::assertSame($cliente->liveness(), $cliente->liveness());
    }
}
