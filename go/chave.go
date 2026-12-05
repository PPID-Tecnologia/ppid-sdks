package ppid

import (
	"hash/crc32"
	"regexp"
)

// Forma: <sbx|live>_key_<id 26 Crockford>_<segredo 52>_<crc 7> (Crockford minúsculo, sem i, l, o, u).
const alfabeto = "0123456789abcdefghjkmnpqrstvwxyz"

var formaChave = regexp.MustCompile(`^(sbx|live)_key_([0-9a-hjkmnp-tv-z]{26})_([0-9a-hjkmnp-tv-z]{52})_([0-9a-hjkmnp-tv-z]{7})$`)

// chaveLida é o resultado da leitura da chave: o client_id da troca de token e o ambiente.
type chaveLida struct {
	clientID string
	ambiente string
}

func crockford(valor uint32, tamanho int) string {
	saida := make([]byte, tamanho)
	resto := uint64(valor)
	for i := tamanho - 1; i >= 0; i-- {
		saida[i] = alfabeto[resto%32]
		resto /= 32
	}
	return string(saida)
}

// lerChave confere a forma e o CRC da chave. Chave malformada ⇒ *Error CHAVE_INVALIDA, sem o texto da chave.
func lerChave(texto string) (chaveLida, error) {
	if len(texto) > 120 {
		return chaveLida{}, erroChaveInvalida()
	}
	m := formaChave.FindStringSubmatch(texto)
	if m == nil {
		return chaveLida{}, erroChaveInvalida()
	}
	cabeca := texto[:len(texto)-8]
	if crockford(crc32.ChecksumIEEE([]byte(cabeca)), 7) != m[4] {
		return chaveLida{}, erroChaveInvalida()
	}
	ambiente := "producao"
	if m[1] == "sbx" {
		ambiente = "sandbox"
	}
	return chaveLida{clientID: "apk_" + m[2], ambiente: ambiente}, nil
}
