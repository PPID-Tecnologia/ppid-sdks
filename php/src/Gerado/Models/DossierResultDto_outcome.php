<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DossierResultDto_outcome extends Enum {
    public const COMPLETE = "complete";
    public const VALID_EMPTY = "valid_empty";
    public const PARTIAL = "partial";
    public const CONFLICT = "conflict";
    public const TECHNICAL_FAILURE = "technical_failure";
    public const UNKNOWN = "unknown";
}
