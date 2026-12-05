<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes;

use GuzzleHttp\Client;
use GuzzleHttp\HandlerStack;
use GuzzleHttp\Middleware;
use GuzzleHttp\Psr7\Utils;
use PHPUnit\Framework\Attributes\DataProvider;
use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\TestCase;
use Ppid\Sdk\ErroCampo;
use Ppid\Sdk\Gerado\Models\AdmitDossierDto;
use Ppid\Sdk\Gerado\Models\AdmitDossierDto_inputs;
use Ppid\Sdk\Gerado\Models\FacematchImagesDto;
use Ppid\Sdk\Gerado\Models\OpenFacematchDto;
use Ppid\Sdk\Gerado\V1\Dossies\DossiesRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Nucleo\Chave;
use Ppid\Sdk\Nucleo\RetryAfter;
use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\Testes\Ensaio\ArrayCache;
use Ppid\Sdk\Testes\Ensaio\CacheComFalha;
use Ppid\Sdk\Testes\Ensaio\Chaves;
use Ppid\Sdk\Testes\Ensaio\LoggerMemoria;
use Ppid\Sdk\Testes\Ensaio\RelogioFalso;
use Ppid\Sdk\Testes\Ensaio\Servidor;
use Psr\Http\Message\RequestInterface;

/** Núcleo do SDK: token, cache, idempotência, retentativa e erros (mesmos ids da suíte TypeScript). */
final class NucleoTest extends TestCase
{
    /** @var list<Servidor> */
    private array $servidores = [];

    protected function tearDown(): void
    {
        foreach ($this->servidores as $srv) {
            $srv->fechar();
        }
        $this->servidores = [];
    }

    /** @param array<string, list<array<string, mixed>>> $rotas */
    private function servidor(array $rotas): Servidor
    {
        $srv = Servidor::iniciar($rotas);
        $this->servidores[] = $srv;
        return $srv;
    }

    /**
     * Sobe o servidor de ensaio (com a rota de token, se não informada) e um cliente apontado para ele.
     *
     * @param array<string, list<array<string, mixed>>> $rotas
     * @param array<string, mixed> $opcoes argumentos nomeados extras de PpidClientOptions
     * @return array{Servidor, array{chave: string, clientId: string, segredo: string}, PpidClient}
     */
    private function montar(array $rotas, array $opcoes = []): array
    {
        $chave = Chaves::gerar();
        $srv = $this->servidor($rotas);
        $cliente = new PpidClient(new PpidClientOptions(...['chave' => $chave['chave'], 'urlBase' => $srv->url, ...$opcoes]));
        return [$srv, $chave, $cliente];
    }

    private static function listar(PpidClient $cliente): void
    {
        $cliente->api()->v1()->dossies()->get()->wait();
    }

    private static function falha(callable $chamada): PpidError
    {
        try {
            $chamada();
        } catch (PpidError $erro) {
            return $erro;
        }
        self::fail('Era esperado um PpidError');
    }

    private static function admitir(): AdmitDossierDto
    {
        $corpo = new AdmitDossierDto();
        $corpo->setProductId('prd_1');
        $corpo->setInputs(new AdmitDossierDto_inputs());
        return $corpo;
    }

    private static function imagens(string $bytes): FacematchImagesDto
    {
        $corpo = new FacematchImagesDto();
        $corpo->setDocumento(Utils::streamFor($bytes));
        return $corpo;
    }

    private static function despejo(mixed $valor): string
    {
        ob_start();
        var_dump($valor);
        return (string) ob_get_clean();
    }

    private const LISTA = ['GET /v1/dossies' => [['tipo' => 'responder', 'status' => 200, 'cabecalhos' => ['Content-Type' => 'application/json'], 'corpo' => '{"itens":[]}']]];

    // ---- token ----

    #[Test]
    public function C01_primeira_chamada_troca_a_chave_por_token_e_segue_com_bearer(): void
    {
        [$srv, $chave, $cliente] = $this->montar(self::LISTA);
        self::listar($cliente);
        $trocas = $srv->doCaminho('POST', Servidor::CAMINHO_TOKEN);
        self::assertCount(1, $trocas);
        self::assertSame('Basic ' . base64_encode("{$chave['clientId']}:{$chave['chave']}"), $trocas[0]['cabecalhos']['authorization']);
        self::assertSame('grant_type=client_credentials', $trocas[0]['corpo']);
        self::assertStringContainsString('application/x-www-form-urlencoded', $trocas[0]['cabecalhos']['content-type']);
        $chamadas = $srv->doCaminho('GET', '/v1/dossies');
        self::assertCount(1, $chamadas);
        self::assertSame('Bearer tok-1', $chamadas[0]['cabecalhos']['authorization']);
    }

    #[Test]
    public function C02_duas_chamadas_dentro_da_validade_fazem_uma_troca(): void
    {
        [$srv, , $cliente] = $this->montar(self::LISTA);
        self::listar($cliente);
        self::listar($cliente);
        self::assertSame(1, $srv->trocas());
    }

    #[Test]
    public function C03_token_de_60s_e_renovado_quando_faltam_9s(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(self::LISTA, ['relogio' => $relogio]);
        self::listar($cliente);
        $relogio->avancar(49_000);
        self::listar($cliente);
        self::assertSame(1, $srv->trocas());
        $relogio->avancar(2_000); // 51 s no total
        self::listar($cliente);
        self::assertSame(2, $srv->trocas());
        self::assertSame('Bearer tok-2', $srv->doCaminho('GET', '/v1/dossies')[2]['cabecalhos']['authorization']);
    }

    #[Test]
    public function C05_401_invalida_o_token_troca_de_novo_e_repete_uma_vez(): void
    {
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::problema(401, ['code' => 'UNAUTHORIZED']), Servidor::json(200, ['itens' => []])]]);
        self::listar($cliente);
        self::assertSame(2, $srv->trocas());
        self::assertSame(['Bearer tok-1', 'Bearer tok-2'], array_map(fn ($c) => $c['cabecalhos']['authorization'], $srv->doCaminho('GET', '/v1/dossies')));
    }

    #[Test]
    public function C05_segundo_401_vira_PpidError_401(): void
    {
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::problema(401, ['code' => 'UNAUTHORIZED'])]]);
        $erro = self::falha(fn () => self::listar($cliente));
        self::assertSame(401, $erro->status);
        self::assertSame(2, $srv->trocas());
        self::assertCount(2, $srv->doCaminho('GET', '/v1/dossies'));
    }

    #[Test]
    public function C06_troca_com_401_invalid_client_nao_repete(): void
    {
        [$srv, , $cliente] = $this->montar(self::LISTA + ['POST /v1/oauth/token' => [Servidor::problema(401, ['code' => 'invalid_client'])]]);
        $erro = self::falha(fn () => self::listar($cliente));
        self::assertSame(401, $erro->status);
        self::assertSame('invalid_client', $erro->code);
        self::assertSame(1, $srv->trocas());
        self::assertCount(0, $srv->doCaminho('GET', '/v1/dossies'));
    }

    #[Test]
    public function C06_troca_com_403_ENVIRONMENT_NOT_ALLOWED_nao_repete(): void
    {
        [$srv, , $cliente] = $this->montar(self::LISTA + ['POST /v1/oauth/token' => [Servidor::problema(403, ['code' => 'ENVIRONMENT_NOT_ALLOWED'])]]);
        $erro = self::falha(fn () => self::listar($cliente));
        self::assertSame(403, $erro->status);
        self::assertSame('ENVIRONMENT_NOT_ALLOWED', $erro->code);
        self::assertSame(1, $srv->trocas());
    }

    #[Test]
    public function C06_troca_com_429_slow_down_e_Retry_After_1_espera_ao_menos_1s_e_repete(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(
            self::LISTA + ['POST /v1/oauth/token' => [Servidor::problema(429, ['code' => 'slow_down'], ['Retry-After' => '1']), Servidor::token()]],
            ['relogio' => $relogio],
        );
        self::listar($cliente);
        self::assertSame(2, $srv->trocas());
        self::assertGreaterThanOrEqual(1000, $relogio->esperas[0]);
    }

    // ---- retentativa ----

    #[Test]
    public function C07_503_com_Retry_After_1_espera_ao_menos_1s_de_verdade_e_tem_sucesso(): void
    {
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::problema(503, [], ['Retry-After' => '1']), Servidor::json(200, ['itens' => []])]]);
        self::listar($cliente);
        [$a, $b] = $srv->doCaminho('GET', '/v1/dossies');
        self::assertGreaterThanOrEqual(950, $b['chegouEm'] - $a['chegouEm']);
    }

    /** @return iterable<string, array{int}> */
    public static function estadosRepetidos(): iterable
    {
        yield '429' => [429];
        yield '502' => [502];
        yield '504' => [504];
    }

    #[Test]
    #[DataProvider('estadosRepetidos')]
    public function C07_estado_e_repetido_com_Retry_After_ou_backoff(int $status): void
    {
        $relogio = new RelogioFalso();
        $comRetryAfter = $status === 429;
        [$srv, , $cliente] = $this->montar(
            ['GET /v1/dossies' => [Servidor::problema($status, [], $comRetryAfter ? ['Retry-After' => '1'] : []), Servidor::json(200, ['itens' => []])]],
            ['relogio' => $relogio],
        );
        self::listar($cliente);
        self::assertCount(2, $srv->doCaminho('GET', '/v1/dossies'));
        if ($comRetryAfter) {
            self::assertSame(1000, $relogio->esperas[0]);
        } else {
            self::assertGreaterThanOrEqual(250, $relogio->esperas[0]);
            self::assertLessThanOrEqual(500, $relogio->esperas[0]);
        }
    }

    #[Test]
    public function C07_conexao_fechada_sem_resposta_e_repetida(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::derrubar(), Servidor::json(200, ['itens' => []])]], ['relogio' => $relogio]);
        self::listar($cliente);
        self::assertCount(2, $srv->doCaminho('GET', '/v1/dossies'));
        self::assertCount(1, $relogio->esperas);
    }

    #[Test]
    public function C07b_Retry_After_em_data_HTTP_2s_a_frente_espera_ate_a_data(): void
    {
        $relogio = new RelogioFalso();
        $data = gmdate('D, d M Y H:i:s', intdiv($relogio->agora() + 2000, 1000)) . ' GMT';
        [, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::problema(503, [], ['Retry-After' => $data]), Servidor::json(200, ['itens' => []])]], ['relogio' => $relogio]);
        self::listar($cliente);
        self::assertSame(2000, $relogio->esperas[0]);
    }

    #[Test]
    public function C07b_so_aceita_data_em_IMF_fixdate(): void
    {
        $agora = 1_796_212_800_000; // 2026-12-02T12:00:00Z
        self::assertSame(5000, RetryAfter::ler('Wed, 02 Dec 2026 12:00:05 GMT', $agora));
        self::assertNull(RetryAfter::ler('Wednesday, 02-Dec-26 12:00:05 GMT', $agora));
        self::assertNull(RetryAfter::ler('2026-12-02T12:00:05Z', $agora));
        self::assertNull(RetryAfter::ler('Wed Dec  2 12:00:05 2026', $agora));
        self::assertSame(3000, RetryAfter::ler('3', $agora));
        self::assertNull(RetryAfter::ler(null, $agora));
        self::assertNull(RetryAfter::ler('  ', $agora));
        self::assertSame(60_000, RetryAfter::ler('3600', $agora));
    }

    #[Test]
    public function C08_quatro_503_com_o_padrao_de_3_retentativas_dao_PpidError_503_apos_4_tentativas(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::problema(503, ['code' => 'SERVICE_UNAVAILABLE'])]], ['relogio' => $relogio]);
        $erro = self::falha(fn () => self::listar($cliente));
        self::assertSame(503, $erro->status);
        self::assertCount(4, $srv->doCaminho('GET', '/v1/dossies'));
        self::assertCount(3, $relogio->esperas);
    }

    // ---- idempotência ----

    #[Test]
    public function C09_POST_dossies_sem_chave_informada_leva_Idempotency_Key_UUID_v4_igual_nas_duas_tentativas(): void
    {
        $relogio = new RelogioFalso();
        [$srv, , $cliente] = $this->montar(['POST /v1/dossies' => [Servidor::problema(503), Servidor::json(201, ['id' => 'dos_1'])]], ['relogio' => $relogio]);
        $dossie = $cliente->api()->v1()->dossies()->post(self::admitir())->wait();
        self::assertSame('dos_1', $dossie?->getId());
        $chamadas = $srv->doCaminho('POST', '/v1/dossies');
        self::assertCount(2, $chamadas);
        $chave = $chamadas[0]['cabecalhos']['idempotency-key'];
        self::assertMatchesRegularExpression('/^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/', $chave);
        self::assertSame($chave, $chamadas[1]['cabecalhos']['idempotency-key']);
        // O corpo é reenviado inteiro na 2ª tentativa.
        self::assertStringContainsString('prd_1', $chamadas[0]['corpo']);
        self::assertSame($chamadas[0]['corpo'], $chamadas[1]['corpo']);
    }

    #[Test]
    public function C09_chave_de_idempotencia_informada_e_respeitada(): void
    {
        [$srv, , $cliente] = $this->montar(['POST /v1/dossies' => [Servidor::json(201, ['id' => 'dos_1'])]]);
        $cliente->api()->v1()->dossies()->post(
            self::admitir(),
            new DossiesRequestBuilderPostRequestConfiguration(headers: ['Idempotency-Key' => 'minha-chave-1']),
        )->wait();
        self::assertSame('minha-chave-1', $srv->doCaminho('POST', '/v1/dossies')[0]['cabecalhos']['idempotency-key']);
    }

    #[Test]
    public function C10_POST_de_envio_de_imagens_recebe_503_e_nao_repete(): void
    {
        [$srv, , $cliente] = $this->montar(['POST /v1/facematch/fcm_1/imagens' => [Servidor::problema(503, ['code' => 'SERVICE_UNAVAILABLE'])]]);
        $erro = self::falha(fn () => $cliente->api()->v1()->facematch()->byId('fcm_1')->imagens()->post(self::imagens("\x01\x02\x03"))->wait());
        self::assertSame(503, $erro->status);
        self::assertCount(1, $srv->doCaminho('POST', '/v1/facematch/fcm_1/imagens'));
    }

    // ---- erros ----

    #[Test]
    public function C11_problem_json_vira_PpidError_com_todos_os_campos_e_sem_chave_nem_token_no_texto(): void
    {
        [, $chave, $cliente] = $this->montar(['GET /v1/dossies/dos_x' => [Servidor::problema(404, [
            'code' => 'NOT_FOUND',
            'title' => 'Não encontrado',
            'detail' => 'O dossiê não existe.',
            'retryable' => false,
            'correlationId' => 'cor_123',
        ])]]);
        $erro = self::falha(fn () => $cliente->api()->v1()->dossies()->byDossierId('dos_x')->get()->wait());
        self::assertInstanceOf(\RuntimeException::class, $erro);
        self::assertSame(404, $erro->status);
        self::assertSame('NOT_FOUND', $erro->code);
        self::assertSame('Não encontrado', $erro->title);
        self::assertSame('O dossiê não existe.', $erro->detail);
        self::assertFalse($erro->retryable);
        self::assertSame('cor_123', $erro->correlationId);
        self::assertNull($erro->getPrevious());
        $texto = implode(' ', [$erro->getMessage(), (string) $erro, json_encode($erro), $erro->getTraceAsString(), print_r($erro, true), self::despejo($erro)]);
        self::assertStringNotContainsString($chave['chave'], $texto);
        self::assertStringNotContainsString($chave['segredo'], $texto);
        self::assertStringNotContainsString('tok-1', $texto);
    }

    #[Test]
    public function C11b_413_com_PAYLOAD_TOO_LARGE_vira_PpidError_413_sem_retentativa(): void
    {
        [$srv, , $cliente] = $this->montar(['POST /v1/facematch/fcm_1/imagens' => [Servidor::problema(413, ['code' => 'PAYLOAD_TOO_LARGE', 'title' => 'Imagem grande demais'])]]);
        $erro = self::falha(fn () => $cliente->api()->v1()->facematch()->byId('fcm_1')->imagens()->post(self::imagens("\x01"))->wait());
        self::assertSame(413, $erro->status);
        self::assertSame('PAYLOAD_TOO_LARGE', $erro->code);
        self::assertCount(1, $srv->doCaminho('POST', '/v1/facematch/fcm_1/imagens'));
    }

    #[Test]
    public function expoe_os_erros_por_campo_do_problem_json_400(): void
    {
        [, , $cliente] = $this->montar(['POST /v1/dossies' => [Servidor::problema(400, [
            'code' => 'VALIDATION_FAILED',
            'correlationId' => 'cor-1',
            'errors' => [
                ['pointer' => '/inputs/cnpj', 'code' => 'INVALID_FORMAT', 'detail' => 'Use só dígitos.', 'value' => 'nao-deve-aparecer'],
                ['pointer' => '/productId', 'code' => 'REQUIRED'],
            ],
        ])]]);
        $erro = self::falha(fn () => $cliente->api()->v1()->dossies()->post(self::admitir())->wait());
        self::assertSame(400, $erro->status);
        self::assertEquals([
            new ErroCampo('/inputs/cnpj', 'INVALID_FORMAT', 'Use só dígitos.'),
            new ErroCampo('/productId', 'REQUIRED', null),
        ], $erro->erros);
        self::assertStringNotContainsString('nao-deve-aparecer', (string) json_encode($erro->erros));
        self::assertStringNotContainsString('nao-deve-aparecer', print_r($erro, true));
        try {
            $erro->erros[0]->pointer = '/outro'; // @phpstan-ignore-line
            self::fail('ErroCampo deveria ser imutável');
        } catch (\Error $e) {
            self::assertStringContainsString('readonly', $e->getMessage());
        }
    }

    #[Test]
    public function sem_errors_no_corpo_erros_e_vazio(): void
    {
        [, , $cliente] = $this->montar(['GET /v1/dossies/dos_a' => [Servidor::problema(404, ['code' => 'NOT_FOUND'])]]);
        $erro = self::falha(fn () => $cliente->api()->v1()->dossies()->byDossierId('dos_a')->get()->wait());
        self::assertSame([], $erro->erros);
    }

    // ---- chave ----

    #[Test]
    public function C12_chave_malformada_falha_na_construcao_sem_rede_e_sem_a_chave_na_mensagem(): void
    {
        $boa = Chaves::gerar()['chave'];
        $ruins = [
            'abc',
            substr($boa, strlen('sbx_key_')),
            substr($boa, 0, -1), // CRC curto
            substr($boa, 0, -1) . (str_ends_with($boa, '0') ? '1' : '0'), // CRC errado
            'xyz_key_' . substr($boa, strlen('sbx_key_')),
        ];
        foreach ($ruins as $ruim) {
            $erro = self::falha(fn () => new PpidClient(new PpidClientOptions(chave: $ruim, urlBase: 'http://127.0.0.1:1')));
            self::assertSame('CHAVE_INVALIDA', $erro->code);
            self::assertSame(0, $erro->status);
            $texto = implode(' ', [$erro->getMessage(), $erro->getTraceAsString(), print_r($erro, true)]);
            self::assertStringNotContainsString($ruim, $texto);
        }
    }

    #[Test]
    public function C12_chave_valida_informa_o_ambiente(): void
    {
        self::assertSame('sandbox', (new PpidClient(new PpidClientOptions(chave: Chaves::gerar('sandbox')['chave'])))->ambiente());
        self::assertSame('producao', (new PpidClient(new PpidClientOptions(chave: Chaves::gerar('producao')['chave'])))->ambiente());
        $chave = Chaves::gerar('producao');
        self::assertSame(['clientId' => $chave['clientId'], 'ambiente' => 'producao'], Chave::ler($chave['chave']));
    }

    // ---- segredos ----

    #[Test]
    public function C18_o_logger_nunca_recebe_chave_segredo_access_token_nem_uploadToken(): void
    {
        $logger = new LoggerMemoria();
        $relogio = new RelogioFalso();
        [, $chave, $cliente] = $this->montar([
            'POST /v1/dossies' => [Servidor::problema(503), Servidor::json(201, ['id' => 'dos_1'])],
            'POST /v1/facematch' => [Servidor::json(201, ['id' => 'fcm_1', 'uploadToken' => 'upl-super-secreto'])],
            'GET /v1/dossies/dos_x' => [Servidor::problema(404, ['code' => 'NOT_FOUND'])],
            'GET /v1/dossies' => [Servidor::problema(401), Servidor::problema(503)],
        ], ['relogio' => $relogio, 'logger' => $logger]);
        $cliente->api()->v1()->dossies()->post(self::admitir())->wait();
        $cliente->api()->v1()->facematch()->post(new OpenFacematchDto())->wait();
        self::falha(fn () => $cliente->api()->v1()->dossies()->byDossierId('dos_x')->get()->wait());
        self::falha(fn () => self::listar($cliente));
        $tudo = $logger->tudo();
        self::assertNotSame([], $logger->linhas);
        self::assertStringContainsString('http.retentativa', $tudo);
        self::assertStringContainsString('http.erro', $tudo);
        self::assertStringContainsString('token.trocado', $tudo);
        foreach ([$chave['chave'], $chave['segredo'], 'tok-', 'upl-super-secreto', 'Bearer', 'Basic'] as $segredo) {
            self::assertStringNotContainsString($segredo, $tudo);
        }
    }

    #[Test]
    public function C18_as_fachadas_nao_expoem_chave_nem_token_ao_serializar_o_cliente(): void
    {
        $cache = new ArrayCache();
        $chave = Chaves::gerar();
        $srv = $this->servidor(self::LISTA);
        $opcoes = new PpidClientOptions(chave: $chave['chave'], urlBase: $srv->url, cache: $cache);
        $cliente = new PpidClient($opcoes);
        self::listar($cliente); // deixa um token na memória e no cache
        $saidas = [
            self::despejo($cliente),
            print_r($cliente, true),
            (string) json_encode($cliente),
            self::despejo($cliente->api()),
            print_r($cliente->api(), true),
            self::despejo($opcoes),
            print_r($opcoes, true),
            (string) json_encode($opcoes),
        ];
        foreach ($saidas as $saida) {
            self::assertStringNotContainsString($chave['chave'], $saida);
            self::assertStringNotContainsString($chave['segredo'], $saida);
            self::assertStringNotContainsString('tok-1', $saida);
        }
        self::assertSame('{"ambiente":"sandbox"}', json_encode($cliente));
    }

    // ---- tempo ----

    #[Test]
    public function C20_servidor_que_aceita_e_nao_responde_com_timeoutMs_200_repete_e_termina_com_PpidError_de_tempo_em_menos_de_4s(): void
    {
        // As tentativas são contadas no cliente (transporte informado), não no servidor de ensaio.
        $envios = 0;
        $pilha = HandlerStack::create();
        $pilha->push(Middleware::tap(function (RequestInterface $r) use (&$envios): void {
            if ($r->getUri()->getPath() === '/v1/dossies') {
                $envios += 1;
            }
        }));
        $relogio = new RelogioFalso(); // as esperas do backoff não são o que se mede aqui
        [, , $cliente] = $this->montar(['GET /v1/dossies' => [Servidor::pendurar()]], [
            'relogio' => $relogio,
            'timeoutMs' => 200,
            'http' => new Client(['handler' => $pilha]),
        ]);
        $inicio = hrtime(true);
        $erro = self::falha(fn () => self::listar($cliente));
        self::assertLessThan(4000, (hrtime(true) - $inicio) / 1e6);
        self::assertSame('TEMPO_ESGOTADO', $erro->code);
        self::assertSame(0, $erro->status);
        self::assertTrue($erro->retryable);
        self::assertSame(4, $envios);
    }

    // ---- cliente HTTP substituível ----

    #[Test]
    public function cliente_HTTP_informado_e_usado_na_troca_de_token_e_na_chamada_a_API_com_a_cadeia_valendo(): void
    {
        $vistos = [];
        $pilha = HandlerStack::create();
        $pilha->push(Middleware::tap(function (RequestInterface $r) use (&$vistos): void {
            $vistos[] = ['linha' => $r->getMethod() . ' ' . $r->getUri()->getPath(), 'authorization' => $r->getHeaderLine('Authorization')];
        }));
        [$srv, , $cliente] = $this->montar(
            ['GET /v1/dossies' => [Servidor::problema(503, [], ['Retry-After' => '0']), Servidor::json(200, ['itens' => []])]],
            ['http' => new Client(['handler' => $pilha]), 'relogio' => new RelogioFalso()],
        );
        self::listar($cliente);
        self::assertSame(['POST /v1/oauth/token', 'GET /v1/dossies', 'GET /v1/dossies'], array_column($vistos, 'linha'));
        self::assertStringStartsWith('Basic ', $vistos[0]['authorization']);
        self::assertSame('Bearer tok-1', $vistos[1]['authorization']);
        self::assertCount(3, $srv->chamadas());
    }

    // ---- exceções alheias ao transporte e expires_in ----

    /** @param callable(RequestInterface): ?\GuzzleHttp\Psr7\Response $aoReceber devolve resposta ou lança */
    private function clienteComHandler(callable $aoReceber, array $chave): PpidClient
    {
        $handler = static function (RequestInterface $r, array $o) use ($aoReceber) {
            return \GuzzleHttp\Promise\Create::promiseFor($aoReceber($r));
        };
        return new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: 'http://127.0.0.1:1', http: new Client(['handler' => $handler]), relogio: new RelogioFalso()));
    }

    private static function semSegredos(\Throwable $erro, array $chave, string ...$extras): void
    {
        $texto = print_r($erro, true);
        foreach ([$chave['chave'], base64_encode("{$chave['clientId']}:{$chave['chave']}"), $chave['segredo'], ...$extras] as $segredo) {
            self::assertStringNotContainsString($segredo, $texto);
        }
    }

    #[Test]
    public function excecao_alheia_ao_transporte_na_troca_de_token_sai_sem_segredos_no_rastro(): void
    {
        $chave = Chaves::gerar();
        $cliente = $this->clienteComHandler(static function (RequestInterface $r): never {
            throw new \InvalidArgumentException('falha estranha');
        }, $chave);
        try {
            self::listar($cliente);
            self::fail('Era esperada uma exceção');
        } catch (\Throwable $erro) {
            self::assertInstanceOf(\InvalidArgumentException::class, $erro);
            self::semSegredos($erro, $chave);
        }
    }

    #[Test]
    public function excecao_alheia_ao_transporte_na_chamada_sai_sem_segredos_no_rastro(): void
    {
        $chave = Chaves::gerar();
        $cliente = $this->clienteComHandler(static function (RequestInterface $r) {
            if ($r->getUri()->getPath() === '/v1/oauth/token') {
                return new \GuzzleHttp\Psr7\Response(200, ['Content-Type' => 'application/json'], '{"access_token":"tok-secreto-9","expires_in":60}');
            }
            throw new \InvalidArgumentException('falha estranha');
        }, $chave);
        try {
            self::listar($cliente);
            self::fail('Era esperada uma exceção');
        } catch (\Throwable $erro) {
            self::assertInstanceOf(\InvalidArgumentException::class, $erro);
            self::semSegredos($erro, $chave, 'tok-secreto-9');
        }
    }

    #[Test]
    public function expires_in_decimal_do_JSON_e_aceito(): void
    {
        $chave = Chaves::gerar();
        $cache = new ArrayCache();
        $cliente = new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: 'http://127.0.0.1:1', cache: $cache, relogio: new RelogioFalso(), http: new Client(['handler' => static function (RequestInterface $r) {
            $corpo = $r->getUri()->getPath() === '/v1/oauth/token' ? '{"access_token":"tok-1","expires_in":60.0}' : '{"itens":[]}';
            return \GuzzleHttp\Promise\Create::promiseFor(new \GuzzleHttp\Psr7\Response(200, ['Content-Type' => 'application/json'], $corpo));
        }])));
        self::listar($cliente);
        self::assertSame(50, array_values($cache->ttls)[0]);
    }

    // ---- cache PSR-16 ----

    #[Test]
    public function CacheCompartilhadoEntreInstancias(): void
    {
        $cache = new ArrayCache();
        $chave = Chaves::gerar();
        $srv = $this->servidor(self::LISTA);
        $a = new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $srv->url, cache: $cache));
        $b = new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $srv->url, cache: $cache));
        self::listar($a);
        self::listar($b);
        self::assertSame(1, $srv->trocas());
        self::assertSame(['Bearer tok-1', 'Bearer tok-1'], array_map(fn ($c) => $c['cabecalhos']['authorization'], $srv->doCaminho('GET', '/v1/dossies')));
    }

    #[Test]
    public function CacheSeparaChaves(): void
    {
        $cache = new ArrayCache();
        $srv = $this->servidor(self::LISTA);
        $um = Chaves::gerar();
        $outro = Chaves::gerar();
        $a = new PpidClient(new PpidClientOptions(chave: $um['chave'], urlBase: $srv->url, cache: $cache));
        $b = new PpidClient(new PpidClientOptions(chave: $outro['chave'], urlBase: $srv->url, cache: $cache));
        self::listar($a);
        self::listar($b);
        self::listar($a);
        self::assertSame(2, $srv->trocas());
        self::assertCount(2, $cache->chaves());
        self::assertSame(['Bearer tok-1', 'Bearer tok-2', 'Bearer tok-1'], array_map(fn ($c) => $c['cabecalhos']['authorization'], $srv->doCaminho('GET', '/v1/dossies')));
        $trocas = $srv->doCaminho('POST', Servidor::CAMINHO_TOKEN);
        self::assertSame('Basic ' . base64_encode("{$um['clientId']}:{$um['chave']}"), $trocas[0]['cabecalhos']['authorization']);
        self::assertSame('Basic ' . base64_encode("{$outro['clientId']}:{$outro['chave']}"), $trocas[1]['cabecalhos']['authorization']);
    }

    #[Test]
    public function CacheSeparaUrlsBase(): void
    {
        $cache = new ArrayCache();
        $chave = Chaves::gerar();
        $um = $this->servidor(self::LISTA);
        $outro = $this->servidor(self::LISTA);
        $a = new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $um->url, cache: $cache));
        $b = new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $outro->url . '/', cache: $cache));
        self::listar($a);
        self::listar($b);
        self::listar($a);
        self::assertSame(1, $um->trocas());
        self::assertSame(1, $outro->trocas());
        self::assertCount(2, $cache->chaves());
    }

    #[Test]
    public function CacheComFalhaNaoDerrubaChamada(): void
    {
        $cache = new CacheComFalha();
        $logger = new LoggerMemoria();
        [$srv, $chave, $cliente] = $this->montar(self::LISTA, ['cache' => $cache, 'logger' => $logger]);
        self::listar($cliente);
        self::listar($cliente);
        self::assertSame(1, $srv->trocas()); // segue com o token em memória
        self::assertGreaterThan(0, $cache->tentativas);
        $tudo = $logger->tudo();
        self::assertStringContainsString('token.cache_indisponivel', $tudo);
        self::assertStringContainsString('"nivel":"warning"', $tudo);
        foreach ([$chave['chave'], $chave['segredo'], hash('sha256', $chave['chave']), 'tok-'] as $segredo) {
            self::assertStringNotContainsString($segredo, $tudo);
        }
    }

    #[Test]
    public function cache_usa_a_chave_ppid_sdk_token_com_40_hex_do_SHA_256_de_url_id_e_chave_e_TTL_de_expires_in_menos_10s(): void
    {
        $cache = new ArrayCache();
        [$srv, $chave, $cliente] = $this->montar(self::LISTA + ['POST /v1/oauth/token' => [Servidor::token(60)]], ['cache' => $cache]);
        self::listar($cliente);
        $esperada = 'ppid_sdk.token.' . substr(hash('sha256', "{$srv->url}|{$chave['clientId']}:{$chave['chave']}"), 0, 40);
        self::assertSame([$esperada], $cache->chaves());
        self::assertLessThanOrEqual(64, strlen($esperada));
        self::assertMatchesRegularExpression('/^ppid_sdk.token.[0-9a-f]{40}$/', $esperada);
        self::assertStringNotContainsString($chave['clientId'], $esperada);
        self::assertMatchesRegularExpression('/^[A-Za-z0-9_.]+$/', $esperada);
        self::assertSame(50, $cache->ttls[$esperada]);
    }

    #[Test]
    public function cache_vencido_pelo_relogio_provoca_nova_troca(): void
    {
        $cache = new ArrayCache(); // não expira sozinho: quem confere a validade é o SDK, pelo relógio
        $relogio = new RelogioFalso();
        $chave = Chaves::gerar();
        $srv = $this->servidor(self::LISTA);
        $novo = fn () => new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $srv->url, cache: $cache, relogio: $relogio));
        self::listar($novo());
        $relogio->avancar(49_000);
        self::listar($novo());
        self::assertSame(1, $srv->trocas());
        $relogio->avancar(2_000);
        self::listar($novo());
        self::assertSame(2, $srv->trocas());
    }

    #[Test]
    public function token_recusado_com_401_sai_tambem_do_cache(): void
    {
        $cache = new ArrayCache();
        $chave = Chaves::gerar();
        $srv = $this->servidor(['GET /v1/dossies' => [Servidor::problema(401), Servidor::json(200, ['itens' => []])]]);
        $novo = fn () => new PpidClient(new PpidClientOptions(chave: $chave['chave'], urlBase: $srv->url, cache: $cache));
        self::listar($novo());
        self::listar($novo()); // outra instância lê o token novo do cache, não o recusado
        self::assertSame(2, $srv->trocas());
        self::assertSame(['Bearer tok-1', 'Bearer tok-2', 'Bearer tok-2'], array_map(fn ($c) => $c['cabecalhos']['authorization'], $srv->doCaminho('GET', '/v1/dossies')));
    }
}
