<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos\Item;

/**
 * Um caso de KYC do ambiente da credencial, com verificações, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, também a leitura completa do OCR)
*/
class CasosItemRequestBuilderGetQueryParameters 
{
    /**
     * @var GetEvidenciasQueryParameterType|null $evidencias Sob demanda: `documento` (exige `evidencia_documento:ler`) devolve as imagens por URL assinada e os dados extraídos do documento; `biometria` (exige `evidencia_biometrica:ler`) a auditoria da Liveness com os quadros-chave.
    */
    public ?GetEvidenciasQueryParameterType $evidencias = null;
    
    /**
     * Instantiates a new CasosItemRequestBuilderGetQueryParameters and sets the default values.
     * @param GetEvidenciasQueryParameterType|null $evidencias Sob demanda: `documento` (exige `evidencia_documento:ler`) devolve as imagens por URL assinada e os dados extraídos do documento; `biometria` (exige `evidencia_biometrica:ler`) a auditoria da Liveness com os quadros-chave.
    */
    public function __construct(?GetEvidenciasQueryParameterType $evidencias = null) {
        $this->evidencias = $evidencias;
    }

}
