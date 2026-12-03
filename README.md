# ppid-sdks

SDKs de servidor da API de integração PPID, em TypeScript, Java e .NET.
Cada SDK é um cliente gerado pelo [Kiota](https://learn.microsoft.com/openapi/kiota/) a partir do contrato OpenAPI público, mais uma fachada escrita à mão.

## Pastas

- `contrato/openapi.json`: contrato público da API (cópia do `platform-v2`).
- `contrato/operacoes.json`: listas derivadas do contrato (operações idempotentes, de envio e de repetição segura), usadas pelos middlewares das três linguagens.
- `scripts/`: geração e atualização do contrato (Node, sem dependências).
- `typescript/`, `java/`, `dotnet/`: os SDKs. O código gerado fica em `typescript/src/gerado`, `java/src/main/java/br/com/ppid/sdk/gerado` e `dotnet/src/Ppid.Sdk/Gerado` e é versionado.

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
