# ppid-sdks

SDKs de servidor da API de integração PPID, em TypeScript, Java, .NET, PHP e Go.
Cada SDK é um cliente gerado pelo [Kiota](https://learn.microsoft.com/openapi/kiota/) a partir do contrato OpenAPI público, mais uma fachada escrita à mão.
As cinco linguagens saem juntas, com o mesmo número de versão.

## Instalação

| Linguagem | Instalação | Documentação |
| --- | --- | --- |
| TypeScript (Node 22+) | `npm i @ppid-tecnologia/sdk` | [typescript/README.md](typescript/README.md) |
| Java 17+ | `br.com.ppid:ppid-sdk:0.2.0` (Maven Central) | [java/README.md](java/README.md) |
| .NET 8+ | `dotnet add package Ppid.Sdk` | [dotnet/README.md](dotnet/README.md) |
| PHP 8.2+ | `composer require ppid-tecnologia/sdk` (Packagist) | [php/README.md](php/README.md) |
| Go 1.26+ | `go get github.com/PPID-Tecnologia/ppid-sdks/go@v0.2.0` | [go/README.md](go/README.md) |

## Pastas

- `contrato/openapi.json`: contrato público da API (cópia do `platform-v2`).
- `contrato/operacoes.json`: listas derivadas do contrato (operações idempotentes, de envio e de repetição segura), usadas pelos middlewares das cinco linguagens (cópias em `php/src/Recursos/operacoes.json` e `go/operacoes.json`).
- `scripts/`: geração e atualização do contrato (Node, sem dependências).
- `typescript/`, `java/`, `dotnet/`, `php/`, `go/`: os SDKs. O código gerado fica em `typescript/src/gerado`, `java/src/main/java/br/com/ppid/sdk/gerado`, `dotnet/src/Ppid.Sdk/Gerado`, `php/src/Gerado` e `go/gerado` e é versionado.
- `composer.json` (raiz): pacote PHP `ppid-tecnologia/sdk`, com o código em `php/src`. O pacote baixado pelo Composer leva só `php/`, `go/`, `composer.json`, `LICENSE` e `README.md` (`.gitattributes`).
- `exemplos/`: um exemplo de dossiê por linguagem.

## Regenerar

Exige Node 24 e Docker (o Kiota roda pela imagem oficial, com a versão fixada em `scripts/gerar.mjs`).

```
node scripts/gerar.mjs
```

## Atualizar o contrato

```
node scripts/atualizar-contrato.mjs <caminho-ou-url>
```

Copia o contrato e regenera tudo. Depois, revise o diff e faça o commit do contrato e do código gerado juntos.

## Testes dos scripts

```
node --test scripts/*.test.mjs
```

## Licença

Apache-2.0. Copyright PPID Tecnologia.
