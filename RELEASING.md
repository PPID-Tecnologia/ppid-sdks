# Lançamento dos SDKs

As cinco linguagens saem juntas, com o mesmo número de versão (`X.Y.Z`). Mudança que quebra o contrato da API sobe a versão maior.

| Linguagem | Pacote | Registro |
| --- | --- | --- |
| TypeScript | `@ppid-tecnologia/sdk` | npm |
| Java | `br.com.ppid:ppid-sdk` | Maven Central |
| .NET | `Ppid.Sdk` | NuGet |
| PHP | `ppid-tecnologia/sdk` | Packagist (lê a tag `vX.Y.Z`) |
| Go | `github.com/PPID-Tecnologia/ppid-sdks/go` | proxy do Go (lê a tag `go/vX.Y.Z`) |

## O que precisa existir antes do primeiro lançamento (responsabilidade da PPID)

Nada disso é criado pelo repositório nem pelo Claude; é conta, domínio e segredo da empresa.

### npm
1. Conta em npmjs.com e a organização `ppid-tecnologia` (o escopo `@ppid-tecnologia`).
2. Para publicar pelo Actions sem token: em *Package settings > Trusted Publisher* do pacote, cadastrar o repositório `PPID-Tecnologia/ppid-sdks` e o workflow `publicar.yml`. Um pacote novo só aceita trusted publisher depois da primeira publicação; faça a primeira de forma manual (abaixo) e então configure.

### NuGet
1. Conta em nuget.org e reserva do prefixo de ID `Ppid.` (opcional, recomendada).
2. Em *Trusted Publishing*, criar a política para o repositório `PPID-Tecnologia/ppid-sdks`, workflow `publicar.yml`.
3. Segredo do repositório `NUGET_USUARIO`: o nome do perfil do nuget.org dono da política (usado pela action `NuGet/login`).

### Maven Central (Sonatype Central)
1. Conta em central.sonatype.com.
2. Namespace `br.com.ppid` verificado: o Central pede um registro **TXT** de DNS na zona `ppid.com.br` com o valor que ele mostra. Só depois de verificado é possível publicar.
3. Token de publicação (*Generate User Token*): usuário e senha viram os segredos `CENTRAL_USUARIO` e `CENTRAL_SENHA`.
4. Chave GPG para assinar:
   ```
   gpg --full-generate-key
   gpg --keyserver keyserver.ubuntu.com --send-keys <ID-DA-CHAVE>
   gpg --armor --export-secret-keys <ID-DA-CHAVE>   # vira o segredo GPG_CHAVE_PRIVADA
   ```
   A senha da chave vira o segredo `GPG_SENHA`. Publique a chave pública também em `keys.openpgp.org`.

### Packagist (PHP)
1. Conta em packagist.org, entrando pelo GitHub (*Login with GitHub*), com acesso de administrador à organização `PPID-Tecnologia`.
2. *Submit* com a URL do repositório: `https://github.com/PPID-Tecnologia/ppid-sdks`. O Packagist lê o `composer.json` da raiz e cria o pacote `ppid-tecnologia/sdk`.
3. Conferir a atualização automática: na página do pacote não pode aparecer o aviso de pacote sem atualização automática. Com a conta ligada ao GitHub, o Packagist instala sozinho o webhook no repositório; confira em *Settings > Webhooks* do GitHub um hook para `https://packagist.org/api/github` com entregas recentes com sucesso. Se faltar, siga as instruções de *GitHub Hook Sync* do perfil no Packagist.

Não há segredo nem job de publicação para o PHP: o `composer.json` não tem campo `version`, e o Packagist lê a versão da tag `vX.Y.Z`.

### Go
Nada a cadastrar. O módulo fica na subpasta `go/`, então o Go espera tags com o prefixo da pasta: o job `go-tag` do `publicar.yml` cria e envia `go/vX.Y.Z` no mesmo commit da tag `vX.Y.Z`. O `go get github.com/PPID-Tecnologia/ppid-sdks/go@vX.Y.Z` resolve essa tag pelo proxy (`proxy.golang.org`) na primeira busca; o pkg.go.dev mostra a versão em seguida.

### Segredos do repositório no GitHub (*Settings > Secrets and variables > Actions*)
| Segredo | Para quê |
| --- | --- |
| `NUGET_USUARIO` | login OIDC no NuGet |
| `CENTRAL_USUARIO`, `CENTRAL_SENHA` | token do Sonatype Central |
| `GPG_CHAVE_PRIVADA`, `GPG_SENHA` | assinatura dos artefatos Maven |
| `PPID_SDK_TEST_KEY`, `PPID_SDK_TEST_PRODUTO`, `PPID_SDK_TEST_ENTRADAS` | e2e na sandbox (`e2e.yml`) |

O npm não usa segredo: o publish entra por OIDC (`id-token: write`) e sai com *provenance*.

## Passo a passo do lançamento

1. Branch limpa a partir de `main`, com o CI verde.
2. Subir a versão nos três arquivos que a declaram (PHP e Go não têm arquivo de versão), de uma vez:
   ```
   node scripts/versao.mjs 1.0.0
   ```
   Isso grava em `typescript/package.json`, `java/pom.xml` e `dotnet/src/Ppid.Sdk/Ppid.Sdk.csproj`. Versão inválida (`1.0`, `v1.0.0`, `1.0.0+build.1`) falha sem alterar nada; metadados de build (`+…`) são recusados porque `go/v1.0.0+build.1` não é versão de módulo Go. Para só conferir: `node scripts/versao.mjs --conferir 1.0.0`.
   O script não mexe nos READMEs. Troque à mão o número antigo nos exemplos de instalação: `README.md` (linhas do Java e do Go), `java/README.md` (`<version>`) e `go/README.md` (`go get …@vX.Y.Z`). Confira com `git grep -n "<versão antiga>" -- '*.md'`.
3. Commit e PR (`chore: versão 1.0.0`), merge em `main`.
4. (Opcional, recomendado) rodar o workflow **e2e (sandbox)** manualmente.
5. Tag no commit da `main`, **só com o CI verde nesse commit** (o PHP sai no push da tag, antes de qualquer conferência do `publicar.yml`; veja o passo 6):
   ```
   git tag v1.0.0
   git push origin v1.0.0
   ```
6. O workflow `publicar.yml` confere se a tag bate com os três arquivos (senão aborta), roda os testes das cinco linguagens e publica npm, NuGet e Maven Central, além de criar e enviar a tag `go/vX.Y.Z` (job `go-tag`). O Packagist atualiza sozinho pela tag `vX.Y.Z` (webhook), **no push da tag, antes do `conferir` e do `testar`**: o portão do workflow não protege o PHP. Por isso a tag só é criada com o CI verde na `main`; defeito descoberto depois disso se corrige com `X.Y.(Z+1)`. Os jobs de publicação (npm, NuGet, Maven e `go-tag`) correm em paralelo, então um lançamento parcial é possível; a recuperação está abaixo. Acompanhe na aba *Actions*.
7. Conferir nos registros (npm e Packagist levam segundos; Maven Central de alguns minutos a algumas horas; Go: `go list -m github.com/PPID-Tecnologia/ppid-sdks/go@vX.Y.Z`) e criar a *Release* no GitHub com as notas.

### Recuperação quando um registro falha

Versão publicada é imutável em npm, NuGet, Maven Central, Packagist e no proxy do Go (que guarda o conteúdo da primeira busca): **nunca mova nem reutilize a tag** (nem a `go/vX.Y.Z`) e nunca tente republicar o mesmo número com conteúdo diferente.

- Falha transitória (rede, indisponibilidade do registro, credencial): em *Actions*, abra a execução e use **Re-run failed jobs**. Só os jobs que falharam repetem; o NuGet usa `--skip-duplicate` e o `go-tag` segue sem erro se a `go/vX.Y.Z` já existe no mesmo commit (e falha se existir em outro), então repetir é seguro. Os testes das cinco linguagens rodam antes de qualquer publicação feita pelo workflow (job `testar`), de modo que o que sobra de falha é externo; a exceção é o PHP, que o Packagist já leu no push da tag.
- Defeito no código descoberto depois de um registro já ter publicado: a correção sai como `X.Y.(Z+1)` com nova tag; o que ficou faltando na versão anterior se publica pelo caminho manual abaixo, a partir da tag antiga.

### Primeiro lançamento (primeira tag, por exemplo `v0.1.0`)

O trusted publisher do npm só pode ser cadastrado depois que o pacote existe, então o job `npm` da primeira tag falha por desenho enquanto NuGet e Maven publicam. Sequência recomendada:

1. Fazer os passos 1 a 3 do lançamento (versão, PR, merge) **sem** criar a tag.
2. Publicar o npm **manualmente** (seção abaixo) a partir do commit da `main`.
3. No npmjs.com, cadastrar o trusted publisher do pacote (repositório `PPID-Tecnologia/ppid-sdks`, workflow `publicar.yml`).
4. Só então criar e enviar a tag. O job `npm` encontrará a versão já publicada e falhará; isso é esperado e não deve ser repetido. Os jobs `nuget` e `maven` publicam normalmente.

Se a tag já foi enviada antes do npm: NuGet e Maven publicaram e `npm` falhou. Publique o npm manualmente a partir do commit da tag (`git checkout v0.1.0`) e cadastre o trusted publisher; não mova a tag. A partir da segunda versão tudo sai pelo Actions.

Só tags em commits alcançáveis a partir de `main` publicam (o job `conferir` recusa as demais). Versões de pré-lançamento (`1.2.3-rc.1`) saem no npm com a dist-tag `next`; na publicação manual use `npm publish --access public --tag next`.

## Publicação manual, da sua máquina

Use quando o Actions não puder rodar ou para a primeira publicação do pacote. Parta de um checkout limpo na tag (`git checkout v1.0.0`) e confira antes:

```
node scripts/versao.mjs --conferir 1.0.0
node --test scripts/*.test.mjs
```

### npm
```
cd typescript
pnpm install --frozen-lockfile
pnpm typecheck && pnpm test && pnpm build
npm login                       # conta com acesso à organização ppid-tecnologia
npm publish --access public     # com 2FA, o npm pede o código
```
*Provenance* só existe quando o publish roda em CI com OIDC; a publicação local sai sem ela.

### NuGet
```
cd dotnet
dotnet test Ppid.Sdk.sln --configuration Release
dotnet pack src/Ppid.Sdk/Ppid.Sdk.csproj --configuration Release --output ../nupkg
dotnet nuget push ../nupkg/Ppid.Sdk.1.0.0.nupkg --api-key <CHAVE-DE-API> --source https://api.nuget.org/v3/index.json
```
A chave de API é criada em nuget.org (*API Keys*, escopo *Push*, glob `Ppid.*`). Não a grave em arquivo versionado; revogue depois, se foi só para este lançamento.

### Maven Central
Em `~/.m2/settings.xml`, o token do Central (nunca no repositório):
```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>USUARIO-DO-TOKEN</username>
      <password>SENHA-DO-TOKEN</password>
    </server>
  </servers>
</settings>
```
Depois, com a chave GPG no chaveiro local:
```
cd java
mvn test
export MAVEN_GPG_PASSPHRASE='<senha da chave>'
mvn -Prelease -DskipTests deploy
```
O perfil `release` gera os jars de fontes e Javadoc, assina tudo e envia ao Central (`autoPublish`). Sem o perfil, `mvn test` e `mvn package` não mudam.

### PHP e Go
O PHP não tem publicação manual: o Packagist lê a tag `vX.Y.Z` (se o webhook falhou, use *Update* na página do pacote). Para o Go, se o job `go-tag` não rodou, crie a tag no mesmo commit da `vX.Y.Z`:
```
git tag go/v1.0.0 v1.0.0^{commit}
git push origin refs/tags/go/v1.0.0
```
