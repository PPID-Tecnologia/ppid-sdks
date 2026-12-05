<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class ResultBlockDto_coverage extends Enum {
    public const COMPLETE = "complete";
    public const PARTIAL = "partial";
    public const ABSENT = "absent";
}
