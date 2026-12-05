<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class ProductInputDto_type extends Enum {
    public const CNPJ = "cnpj";
    public const CPF = "cpf";
    public const CEP = "cep";
    public const PLACA = "placa";
    public const CNJ = "cnj";
    public const EAN = "ean";
    public const UF = "uf";
    public const TEXT = "text";
    public const INTEGER = "integer";
    public const BOOLEAN = "boolean";
    public const CIVIL_DATE = "civil_date";
}
