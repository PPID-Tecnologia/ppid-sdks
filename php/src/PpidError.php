<?php

declare(strict_types=1);

namespace Ppid\Sdk;

/**
 * Erro devolvido pela API, a partir do `application/problem+json` (ou falha de rede, de tempo ou de chave, com
 * `status` 0). Nunca carrega chave nem token: a mensagem só usa campos do servidor, não há exceção anterior encadeada
 * e o rastro de pilha é guardado sem os argumentos das chamadas.
 *
 * `code` é o código estável do erro (ex.: `NOT_FOUND`), texto ou `null`; também sai em `getCode()`.
 */
class PpidError extends \RuntimeException implements \JsonSerializable
{
    /** @var string|null Código estável do erro (ex.: `NOT_FOUND`), ou `null`. */
    public $code;

    /** Status HTTP (0 quando não houve resposta: rede, tempo ou chave inválida). */
    public readonly int $status;

    public readonly ?string $title;

    public readonly ?string $detail;

    /** Repetir a mesma requisição é seguro. */
    public readonly bool $retryable;

    /** Identificador de correlação, para suporte. */
    public readonly ?string $correlationId;

    public readonly ?string $instance;

    public readonly ?string $type;

    /** @var list<ErroCampo> Erros por campo (`errors[]`, ex.: validação 400); vazio quando o servidor não mandou. */
    public readonly array $erros;

    /** @param list<ErroCampo> $erros */
    public function __construct(
        int $status,
        ?string $code = null,
        ?string $title = null,
        ?string $detail = null,
        ?bool $retryable = null,
        ?string $correlationId = null,
        ?string $instance = null,
        ?string $type = null,
        array $erros = [],
    ) {
        $titulo = $title ?? ($status !== 0 ? "Erro HTTP $status" : 'Falha na chamada');
        $mensagem = $titulo . ($detail !== null && $detail !== '' ? ": $detail" : '')
            . " (status $status" . ($code !== null && $code !== '' ? ", $code" : '')
            . ($correlationId !== null && $correlationId !== '' ? ", correlationId $correlationId" : '') . ')';
        parent::__construct($mensagem);
        $this->code = $code;
        $this->status = $status;
        $this->title = $title;
        $this->detail = $detail;
        $this->retryable = $retryable ?? false;
        $this->correlationId = $correlationId;
        $this->instance = $instance;
        $this->type = $type;
        $this->erros = array_values(array_filter($erros, fn ($e) => $e instanceof ErroCampo));
        RastroSemArgumentos::limpar($this);
    }

    /** Monta o erro a partir do corpo `problem+json` (ou de um erro OAuth `{ error, error_description }`). */
    public static function deProblema(int $status, mixed $corpo): self
    {
        $o = is_array($corpo) ? $corpo : [];
        return new self(
            status: is_int($o['status'] ?? null) ? $o['status'] : $status,
            code: self::texto($o['code'] ?? null) ?? self::texto($o['error'] ?? null),
            title: self::texto($o['title'] ?? null),
            detail: self::texto($o['detail'] ?? null) ?? self::texto($o['error_description'] ?? null),
            retryable: is_bool($o['retryable'] ?? null) ? $o['retryable'] : null,
            correlationId: self::texto($o['correlationId'] ?? null),
            instance: self::texto($o['instance'] ?? null),
            type: self::texto($o['type'] ?? null),
            erros: self::errosDeCampo($o['errors'] ?? null),
        );
    }

    /** Erro de transporte (rede ou tempo) sem resposta do servidor. */
    public static function deRede(bool $tempo, int $timeoutMs): self
    {
        return $tempo
            ? new self(status: 0, code: 'TEMPO_ESGOTADO', title: 'Tempo esgotado', detail: "O servidor não respondeu em $timeoutMs ms.", retryable: true)
            : new self(status: 0, code: 'FALHA_DE_REDE', title: 'Falha de rede', detail: 'Não foi possível falar com o servidor.', retryable: true);
    }

    private static function texto(mixed $valor): ?string
    {
        return is_string($valor) ? $valor : null;
    }

    /** @return list<ErroCampo> */
    private static function errosDeCampo(mixed $valor): array
    {
        if (!is_array($valor) || !array_is_list($valor)) {
            return [];
        }
        $erros = [];
        foreach ($valor as $e) {
            if (is_array($e) && !array_is_list($e)) {
                $erros[] = new ErroCampo(self::texto($e['pointer'] ?? null), self::texto($e['code'] ?? null), self::texto($e['detail'] ?? null));
            }
        }
        return $erros;
    }

    /** @return array<string, mixed> */
    public function jsonSerialize(): array
    {
        return [
            'status' => $this->status,
            'code' => $this->code,
            'title' => $this->title,
            'detail' => $this->detail,
            'retryable' => $this->retryable,
            'correlationId' => $this->correlationId,
            'instance' => $this->instance,
            'type' => $this->type,
            'erros' => $this->erros,
        ];
    }
}
