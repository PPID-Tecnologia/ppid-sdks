package ppid

import (
	"encoding/base64"
	"regexp"
	"strings"
)

// As imagens das fachadas (VerificacaoFacematch.Documento e .Selfie, VerificacaoLivenessPassiva.Imagem) são os bytes
// do arquivo (JPEG, PNG ou WebP), como os de os.ReadFile: o SDK os envia em base64 comum, como o contrato descreve
// (format: byte). Quem já tem o texto em base64 converte antes com ImagemDeBase64.

var (
	prefixoDataURL = regexp.MustCompile(`(?i)^data:[^,]*;base64,`)
	espacos        = regexp.MustCompile(`\s+`)
	formaBase64    = regexp.MustCompile(`^[A-Za-z0-9+/_-]+={0,2}$`)
)

// ImagemDeBase64 converte texto base64 (comum ou URL-safe, com ou sem preenchimento; aceita o prefixo
// data:...;base64, e quebras de linha) nos bytes da imagem. Texto que não é base64, ou vazio ⇒ *Error
// IMAGEM_INVALIDA, sem rede.
func ImagemDeBase64(texto string) ([]byte, error) {
	limpo := espacos.ReplaceAllString(prefixoDataURL.ReplaceAllString(strings.TrimSpace(texto), ""), "")
	if limpo == "" || !formaBase64.MatchString(limpo) {
		return nil, imagemInvalida("imagem", "não é texto base64")
	}
	padrao := strings.TrimRight(strings.NewReplacer("-", "+", "_", "/").Replace(limpo), "=")
	bytes, err := base64.RawStdEncoding.DecodeString(padrao)
	if err != nil || len(bytes) == 0 {
		return nil, imagemInvalida("imagem", "não é texto base64")
	}
	return bytes, nil
}

// exigirImagem recusa imagem vazia antes de qualquer chamada.
func exigirImagem(campo string, bytes []byte) error {
	if len(bytes) == 0 {
		return imagemInvalida(campo, "está vazio (informe os bytes da imagem)")
	}
	return nil
}

func imagemInvalida(campo, motivo string) *Error {
	return &Error{Code: "IMAGEM_INVALIDA", Title: "Imagem inválida", Detail: "O campo " + campo + " " + motivo + "."}
}
