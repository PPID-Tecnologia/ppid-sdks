<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DossierDto_outcome extends Enum {
    public const COMPLETE = "complete";
    public const VALID_EMPTY = "valid_empty";
    public const PARTIAL = "partial";
    public const CONFLICT = "conflict";
    public const TECHNICAL_FAILURE = "technical_failure";
    public const UNKNOWN = "unknown";
    public const CANCELLED_BEFORE_DISPATCH = "cancelled_before_dispatch";
    public const CANCELLED_AFTER_DISPATCH = "cancelled_after_dispatch";
    public const OPENAPI_JSON_NULL_SENTINEL_VALUE2_B_F936000_F_E44250987_A_E5_D_D_B203_E464 = "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464";
}
