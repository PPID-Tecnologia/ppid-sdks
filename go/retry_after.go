package ppid

import (
	"math/rand/v2"
	"net/http"
	"regexp"
	"strconv"
	"strings"
	"time"
)

// tetoRetryAfter limita a espera pedida pelo servidor, para não travar o chamador por um Retry-After absurdo.
const tetoRetryAfter = 60 * time.Second

const (
	baseBackoff = 500 * time.Millisecond
	tetoBackoff = 8 * time.Second
)

// imfFixdate é a data HTTP da RFC 7231 (ex.: Wed, 02 Dec 2026 12:00:05 GMT); outros formatos de data são ignorados.
var imfFixdate = regexp.MustCompile(`^(Mon|Tue|Wed|Thu|Fri|Sat|Sun), \d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \d{4} \d{2}:\d{2}:\d{2} GMT$`)

var soDigitos = regexp.MustCompile(`^\d+$`)

// lerRetryAfter lê Retry-After em segundos inteiros ou data HTTP (IMF-fixdate), com teto de 60 s.
// ok é false se o valor estiver ausente ou ilegível. agora é a referência para a data HTTP.
func lerRetryAfter(valor string, agora time.Time) (espera time.Duration, ok bool) {
	t := strings.TrimSpace(valor)
	if t == "" {
		return 0, false
	}
	if soDigitos.MatchString(t) {
		segundos, err := strconv.ParseInt(t, 10, 64)
		if err != nil || segundos > int64(tetoRetryAfter/time.Second) {
			return tetoRetryAfter, true
		}
		return time.Duration(segundos) * time.Second, true
	}
	if !imfFixdate.MatchString(t) {
		return 0, false
	}
	data, err := time.Parse(http.TimeFormat, t)
	if err != nil {
		return 0, false
	}
	return min(max(0, data.Sub(agora)), tetoRetryAfter), true
}

// backoff é o backoff exponencial (base 500 ms, teto 8 s) com jitter de 50% a 100%. tentativa começa em 0.
func backoff(tentativa int) time.Duration {
	bruto := tetoBackoff
	if tentativa < 5 {
		bruto = min(tetoBackoff, baseBackoff<<tentativa)
	}
	return time.Duration(float64(bruto) * (0.5 + rand.Float64()*0.5)).Round(time.Millisecond)
}

// retentavel diz se o status HTTP vale retentativa.
func retentavel(status int) bool {
	return status == 429 || status == 502 || status == 503 || status == 504
}
