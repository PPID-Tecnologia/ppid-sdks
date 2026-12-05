<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_certidao implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_cartorio|null $cartorio The cartorio property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_cartorio $cartorio = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro|null $dataRegistro The dataRegistro property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro $dataRegistro = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_folha|null $folha The folha property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_folha $folha = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_gemeo|null $gemeo The gemeo property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_gemeo $gemeo = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento|null $horaNascimento The horaNascimento property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento $horaNascimento = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_livro|null $livro The livro property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_livro $livro = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_matricula|null $matricula The matricula property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_matricula $matricula = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_certidao_termo|null $termo The termo property
    */
    private ?DocumentoConsultaConcluidaDto_dados_certidao_termo $termo = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_certidao and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_certidao
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_certidao {
        return new DocumentoConsultaConcluidaDto_dados_certidao();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cartorio property value. The cartorio property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_cartorio|null
    */
    public function getCartorio(): ?DocumentoConsultaConcluidaDto_dados_certidao_cartorio {
        return $this->cartorio;
    }

    /**
     * Gets the dataRegistro property value. The dataRegistro property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro|null
    */
    public function getDataRegistro(): ?DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro {
        return $this->dataRegistro;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cartorio' => fn(ParseNode $n) => $o->setCartorio($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_cartorio::class, 'createFromDiscriminatorValue'])),
            'dataRegistro' => fn(ParseNode $n) => $o->setDataRegistro($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro::class, 'createFromDiscriminatorValue'])),
            'folha' => fn(ParseNode $n) => $o->setFolha($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_folha::class, 'createFromDiscriminatorValue'])),
            'gemeo' => fn(ParseNode $n) => $o->setGemeo($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_gemeo::class, 'createFromDiscriminatorValue'])),
            'horaNascimento' => fn(ParseNode $n) => $o->setHoraNascimento($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento::class, 'createFromDiscriminatorValue'])),
            'livro' => fn(ParseNode $n) => $o->setLivro($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_livro::class, 'createFromDiscriminatorValue'])),
            'matricula' => fn(ParseNode $n) => $o->setMatricula($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_matricula::class, 'createFromDiscriminatorValue'])),
            'termo' => fn(ParseNode $n) => $o->setTermo($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_certidao_termo::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the folha property value. The folha property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_folha|null
    */
    public function getFolha(): ?DocumentoConsultaConcluidaDto_dados_certidao_folha {
        return $this->folha;
    }

    /**
     * Gets the gemeo property value. The gemeo property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_gemeo|null
    */
    public function getGemeo(): ?DocumentoConsultaConcluidaDto_dados_certidao_gemeo {
        return $this->gemeo;
    }

    /**
     * Gets the horaNascimento property value. The horaNascimento property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento|null
    */
    public function getHoraNascimento(): ?DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento {
        return $this->horaNascimento;
    }

    /**
     * Gets the livro property value. The livro property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_livro|null
    */
    public function getLivro(): ?DocumentoConsultaConcluidaDto_dados_certidao_livro {
        return $this->livro;
    }

    /**
     * Gets the matricula property value. The matricula property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_matricula|null
    */
    public function getMatricula(): ?DocumentoConsultaConcluidaDto_dados_certidao_matricula {
        return $this->matricula;
    }

    /**
     * Gets the termo property value. The termo property
     * @return DocumentoConsultaConcluidaDto_dados_certidao_termo|null
    */
    public function getTermo(): ?DocumentoConsultaConcluidaDto_dados_certidao_termo {
        return $this->termo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('cartorio', $this->getCartorio());
        $writer->writeObjectValue('dataRegistro', $this->getDataRegistro());
        $writer->writeObjectValue('folha', $this->getFolha());
        $writer->writeObjectValue('gemeo', $this->getGemeo());
        $writer->writeObjectValue('horaNascimento', $this->getHoraNascimento());
        $writer->writeObjectValue('livro', $this->getLivro());
        $writer->writeObjectValue('matricula', $this->getMatricula());
        $writer->writeObjectValue('termo', $this->getTermo());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the cartorio property value. The cartorio property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_cartorio|null $value Value to set for the cartorio property.
    */
    public function setCartorio(?DocumentoConsultaConcluidaDto_dados_certidao_cartorio $value): void {
        $this->cartorio = $value;
    }

    /**
     * Sets the dataRegistro property value. The dataRegistro property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro|null $value Value to set for the dataRegistro property.
    */
    public function setDataRegistro(?DocumentoConsultaConcluidaDto_dados_certidao_dataRegistro $value): void {
        $this->dataRegistro = $value;
    }

    /**
     * Sets the folha property value. The folha property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_folha|null $value Value to set for the folha property.
    */
    public function setFolha(?DocumentoConsultaConcluidaDto_dados_certidao_folha $value): void {
        $this->folha = $value;
    }

    /**
     * Sets the gemeo property value. The gemeo property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_gemeo|null $value Value to set for the gemeo property.
    */
    public function setGemeo(?DocumentoConsultaConcluidaDto_dados_certidao_gemeo $value): void {
        $this->gemeo = $value;
    }

    /**
     * Sets the horaNascimento property value. The horaNascimento property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento|null $value Value to set for the horaNascimento property.
    */
    public function setHoraNascimento(?DocumentoConsultaConcluidaDto_dados_certidao_horaNascimento $value): void {
        $this->horaNascimento = $value;
    }

    /**
     * Sets the livro property value. The livro property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_livro|null $value Value to set for the livro property.
    */
    public function setLivro(?DocumentoConsultaConcluidaDto_dados_certidao_livro $value): void {
        $this->livro = $value;
    }

    /**
     * Sets the matricula property value. The matricula property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_matricula|null $value Value to set for the matricula property.
    */
    public function setMatricula(?DocumentoConsultaConcluidaDto_dados_certidao_matricula $value): void {
        $this->matricula = $value;
    }

    /**
     * Sets the termo property value. The termo property
     * @param DocumentoConsultaConcluidaDto_dados_certidao_termo|null $value Value to set for the termo property.
    */
    public function setTermo(?DocumentoConsultaConcluidaDto_dados_certidao_termo $value): void {
        $this->termo = $value;
    }

}
