<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class ResultFieldStatusDto_status extends Enum {
    public const PRESENT = "present";
    public const ABSENT = "absent";
    public const NOT_CONSULTED = "not-consulted";
    public const UNAVAILABLE = "unavailable";
    public const CONFLICTING = "conflicting";
}
