<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos;

/**
 * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
*/
class CasosRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
    */
    public ?string $ate = null;
    
    /**
     * @var GetColetaQueryParameterType|null $coleta 
    */
    public ?GetColetaQueryParameterType $coleta = null;
    
    /**
     * @var string|null $cpf CPF da pessoa informada na admissão (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Só filtra: a resposta nunca traz o CPF.
    */
    public ?string $cpf = null;
    
    /**
     * @var string|null $cursor `proximoCursor` da página anterior (opaco).
    */
    public ?string $cursor = null;
    
    /**
     * @var GetDecisaoQueryParameterType|null $decisao 
    */
    public ?GetDecisaoQueryParameterType $decisao = null;
    
    /**
     * @var string|null $desde Admissão a partir de (inclusive); RFC 3339 com zona.
    */
    public ?string $desde = null;
    
    /**
     * @var float|null $limite 
    */
    public ?float $limite = null;
    
    /**
     * @var string|null $referenciaExterna Referência do Cliente informada na admissão (igualdade).
    */
    public ?string $referenciaExterna = null;
    
    /**
     * Instantiates a new CasosRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param GetColetaQueryParameterType|null $coleta 
     * @param string|null $cpf CPF da pessoa informada na admissão (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Só filtra: a resposta nunca traz o CPF.
     * @param string|null $cursor `proximoCursor` da página anterior (opaco).
     * @param GetDecisaoQueryParameterType|null $decisao 
     * @param string|null $desde Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param float|null $limite 
     * @param string|null $referenciaExterna Referência do Cliente informada na admissão (igualdade).
    */
    public function __construct(?string $ate = null, ?GetColetaQueryParameterType $coleta = null, ?string $cpf = null, ?string $cursor = null, ?GetDecisaoQueryParameterType $decisao = null, ?string $desde = null, ?float $limite = null, ?string $referenciaExterna = null) {
        $this->ate = $ate;
        $this->coleta = $coleta;
        $this->cpf = $cpf;
        $this->cursor = $cursor;
        $this->decisao = $decisao;
        $this->desde = $desde;
        $this->limite = $limite;
        $this->referenciaExterna = $referenciaExterna;
    }

}
