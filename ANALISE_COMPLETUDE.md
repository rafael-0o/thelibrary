# Análise de Completude - The Library

Projeto: **thelibrary** (Java 21 + Spring Boot 3.5.6 + Spring Security + JPA/Hibernate + PostgreSQL + Flyway + SpringDoc)

## Resumo da Análise

- **Stack**: Java 21, Spring Boot 3.5.6, Spring Security (JWT com Auth0), JPA/Hibernate, PostgreSQL, Flyway, Lombok, SpringDoc
- **Funcionalidades implementadas**: CRUD de Livros e Gêneros, Login + Registro, Relacionamento N:N Livro-Gênero, Autenticação JWT, Validação, Tratamento de erros, Paginação
- **Pontos de atenção**: Poucos testes (apenas `contextLoads`), `user_books` sem uso, dependências JWT duplicadas, documentação OpenAPI ausente

---

## 1) CRÍTICO (corrigir agora - pode quebrar execução) ✅ FEITO

| Item | Arquivo | Problema | Sugestão |
|---|---|---|---|
| **1.1** | `V1__create_table_book.sql`, `Entity/Book.java:14` | Migration cria `tb_books` (plural), entidade mapeia `tb_book` (singular). `V4` já referencia `tb_book(id)`. | Padronizar para `tb_book`. Corrigir V1: `CREATE TABLE tb_book(...)`. | ✅ FEITO |
| **1.2** | `config/TokenService.java:26-38` | Gera token com claim `"userid"` (minúsculo), mas valida com `"UserId"` (maiúsculo). Resultado: `id` fica `null` ao validar token. | Usar exatamente o mesmo nome. Ex.: gerar `withClaim("userid", ...)` e ler `getClaim("userid")`. | ✅ FEITO |
| **1.3** | `application.yaml:28`, `resources/db.migration/` | `flyway.locations: classpath:db/migration` (barra), mas pasta real é `db.migration` (ponto). Pode falhar em alguns setups. | Renomear pasta para `db/migration` ou ajustar `locations` para `classpath:db.migration`. | ✅ FEITO |
| **1.4** | `V1__create_table_book.sql` vs `Entity/Book.java`; `V2__create_table_literary_genre.sql` vs `Entity/LiteraryGenre.java` | Book.synopsis: migration `varchar(100)`, entidade `varchar(550)`. LiteraryGenre.name: migration permite `NULL`, entidade tem `nullable=false`. | Alinhar com regra de negócio: synopsis >= 550, genre.name `NOT NULL`. | ✅ FEITO |

---

## 2) ALTO (segurança + robustez) ✅ FEITO

| Item | Arquivo | Problema | Sugestão |
|---|---|---|---|
| **2.1** | `V3__create_table_user.sql`, `Entity/User.java`, `UserService.java` | `email` não tem `UNIQUE`. Possível cadastrar múltiplos usuários com mesmo email. | Adicionar `UNIQUE (email)`. Considerar também `UNIQUE (username)`. Tratar `DataIntegrityViolationException` no registro com mensagem clara (409). | ✅ FEITO |
| **2.2** | `config/AplicationControllerAdvice.java` | Trata apenas `MethodArgumentNotValidException`. Faltam handlers para `UsernameOrPasswordInvalidException`, `EntityNotFoundException`, `DataIntegrityViolationException`, `MethodArgumentTypeMismatchException`. | Criar handlers com status corretos (401 p/ credenciais inválidas, 404 p/ não encontrado, 409 p/ conflito, 400 p/ geral). Renomear para `ApplicationControllerAdvice`. | ✅ FEITO |
| **2.3** | `Controller/Request/*.java` | Verificar anotações de validação. | Garantir validação em `UserRequest` (`@Email`, `@NotBlank`, `@Size` para senha). Em `BookRequest` validar `releaseDate` não futura, `rating` entre 0-5, tamanhos conforme entidade. | ✅ FEITO |
| **2.4** | `application.yaml:9` | `spring.jpa.show-sql: true` exibe SQL completo (potencialmente com valores). | Desativar ou restringir fora de ambiente dev. Considerar `spring.jpa.properties.hibernate.format_sql=false`. | ✅ FEITO |
| **2.5** | `V5__create_table_user_books.sql` | Cria tabela `user_books` mas não há Entity/Repository/Service/Controller correspondente. | Se não for utilizada, remover migration. Se for feature planejada (ex.: "meus livros"), implementar modelo completo. | ✅ FEITO |

---

## 3) MÉDIO (melhorar API/UX)

| Item | Arquivo | Problema | Sugestão |
|---|---|---|---|
| **3.1** | `BookService.java`, `LiteraryGenreService.java`, Controllers | `getAll` retorna toda a lista sem paginação/ordenação. | Migrar para `Page<T>` com `Pageable` (`page`, `size`, `sort`). | ✅ FEITO |
| **3.2** | `BookService.update()`, `LiteraryGenreService.update()` | Retornam `Optional` para o controller decidir 404. | Criar exceções específicas (`BookNotFoundException`, `LiteraryGenreNotFoundException`) e lançar diretamente. Delegar tratamento ao `@RestControllerAdvice`. | ✅ FEITO |
| **3.3** | `pom.xml`, `SecurityConfig.java` | Rotas do Swagger (`/swagger-ui/**`, `/v3/api-docs/**`) podem exigir autenticação. | Liberar no `SecurityConfig` (já feito). Adicionar configuração OpenAPI com `@SecurityScheme` (`bearerAuth`) para facilitar uso no Swagger UI. |
| **3.4** | `BookService.delete()`, `LiteraryGenreService.delete()` | Exclusão pode gerar `DataIntegrityViolationException` se houver vínculos N:N. | Tratar: impedir deleção com mensagem clara ("não pode excluir pois há registros vinculados") ou definir estratégia (`@OnDelete`/cascade) conforme regra de negócio. |
| **3.5** | `Mapper/*.java` | Revisão geral de mapeamentos. | Manter abordagem manual/estática. Garantir que todos os campos necessários sejam mapeados corretamente. |
| **3.6** | `User.java` | `getAuthorities()` retorna lista vazia. Campo `username` da entidade difere semanticamente de `UserDetails.getUsername()` (usado como email no login). | Considerar `Collections.emptyList()` para authorities. Opcional: renomear campo para maior clareza (não é bloqueador). |

---

## 4) DOCUMENTAÇÃO (Swagger / OpenAPI) — NÃO IMPLEMENTADO

| Item | Arquivo | Problema | Sugestão |
|---|---|---|---|
| **4.1** | `config/` (ausente) | Não existe classe de configuração OpenAPI. A dependência `springdoc-openapi-starter-webmvc-ui` 2.7.0 está no `pom.xml`, mas sem `@OpenAPIDefinition` nem `@SecurityScheme`. Sem isso o Swagger UI não exibe autenticação bearer, nem metadados (título, versão, descrição) do projeto. | Criar `OpenApiConfig` com `@OpenAPIDefinition` (info, servers) e `@SecurityScheme` (type HTTP, scheme bearer, bearerFormat JWT). Expor o esquema como `bearerAuth` para uso nas operações protegidas. |
| **4.2** | `Controller/AuthController.java`, `BookController.java`, `LiteraryGenreController.java` | Endpoints sem anotações OpenAPI (`@Operation`, `@ApiResponse`, `@SecurityRequirement`). O Swagger UI lista rotas genericamente, sem descrição, códigos de resposta nem indicação de quais exigem JWT. | Anotar cada endpoint com `@Operation(summary, description)`, `@ApiResponse` para 200/201/400/401/404/409 e `@SecurityRequirement(name = "bearerAuth")` nas rotas protegidas. |
| **4.3** | `Controller/Request/*.java`, `Controller/Response/*.java` | DTOs de request/response sem `@Schema`. Campos não documentam nome, descrição, exemplo, obrigatoriedade. | Adicionar `@Schema(description = "...", example = "...")` nos campos e `@Schema` nas classes. Garantir que validações (`@NotBlank`, `@Size`) sejam refletidas no schema. |
| **4.4** | `SecurityConfig.java:32` | Rotas do Swagger liberadas (`/swagger-ui/**`, `/swagger-ui.html`, `/v3/api-docs/**`), mas sem configuração de grupo/paths. Acesso funciona, porém sem documentação rica. | Manter liberação. Opcional: configurar `springdoc.swagger-ui.path` e `springdoc.api-docs.path` no `application.yaml` para paths estáveis. |
| **4.5** | `README.md` | Sem instruções de acesso ao Swagger UI nem exemplos de uso do token JWT no "Authorize". | Adicionar seção "Documentação (Swagger)" com URL (`/swagger-ui.html`), fluxo de autenticação (login → copiar token → Authorize com `Bearer <token>`). |

---

## 5) BAIXO (qualidade, DX)

| Item | Arquivo | Problema | Sugestão |
|---|---|---|---|
| **5.1** | `src/test/` | Apenas `ThelibraryApplicationTests.contextLoads()`. Cobertura insuficiente. | Adicionar testes unitários (Services), testes de controller com `@WebMvcTest` + segurança, e testes de integração (`@SpringBootTest` ou `@DataJpaTest`/Testcontainers). Priorizar Auth, Book e LiteraryGenre. |
| **5.2** | `target/` (versionado) | Diretório `target/` está commitado apesar de `.gitignore` ignorá-lo. | Executar `git rm -r --cached target` e commitar. Manter no `.gitignore`. |
| **5.3** | `pom.xml` | Duplicidade de dependências JWT: `com.auth0:java-jwt:4.4.0` e `io.jsonwebtoken:jjwt-* 0.11.5`. `TokenService` usa apenas Auth0. | Remover `jjwt-api`, `jjwt-impl`, `jjwt-jackson` se não forem utilizados. |
| **5.4** | `README.md` | Informa "rota register não possui controller implementado", mas `AuthController.register` já existe. | Corrigir documentação. Adicionar seções: "Rodar testes", "Verificar migrações", "Collection Postman/HTTPie", instruções sobre variáveis e Flyway. |
| **5.5** | `.env.example` | Campos vazios dificultam setup inicial. | Preencher com valores de exemplo: `DB_USER=admin`, `DB_PASSWORD=admin`, `DB_NAME=thelibrary`, `DB_PORT=5432`. |
| **5.6** | `pom.xml` (actuator) | `spring-boot-starter-actuator` adicionado sem exposição configurada. | Configurar `management.endpoints.web.exposure.include` conforme necessidade (dev/prod). |

---

## Ordem Recomendada para Tornar o Projeto "Completo"

1. **Corrigir bugs críticos (1.1 – 1.2)** – Principalmente alinhamento de tabela `tb_book` e correção do claim JWT ("userid"/"UserId"). ✅ FEITO
2. **Corrigir inconsistências Flyway/schema (1.3 – 1.4)** – Garantir consistência entre migrations e entidades. ✅ FEITO
3. **Endurecer segurança e robustez (2.1 – 2.3)** – Unicidade de email + tratamento global de exceções + validações adequadas. ✅ FEITO
4. **Definir destino de `user_books` (2.5)** – Remover ou implementar conforme escopo real.
5. **Melhorar API/UX (3.1 – 3.4)** – Paginação ✅ FEITO, exceções específicas ✅ FEITO, Swagger com auth, deleção segura.
6. **Implementar documentação OpenAPI/Swagger (4.1 – 4.5)** – Configurar `@SecurityScheme`, anotar endpoints e DTOs, documentar acesso no README.
7. **Qualidade e DX (5.1 – 5.6)** – Testes, limpeza de `target/`, remoção de libs duplicadas, atualização do README.

**Prioridade prática:** Corrigir **2.4, 2.5, 3.3, 3.4** e implementar **documentação Swagger (4.1 – 4.5)**. São os pontos pendentes de maior impacto na usabilidade e manutenibilidade.
