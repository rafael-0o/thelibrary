# Instrucoes para o Claude

## Projeto

The Library e uma API REST desenvolvida com Java 21 e Spring Boot. Usa Spring Security com JWT, JPA/Hibernate, PostgreSQL e Flyway.

## Estrutura

- `src/main/java/.../Controller`: endpoints e modelos de requisicao/resposta.
- `src/main/java/.../Service`: regras de negocio.
- `src/main/java/.../Repository`: acesso a dados.
- `src/main/java/.../Entity`: entidades JPA.
- `src/main/java/.../Mapper`: conversao entre entidades e DTOs.
- `src/main/java/.../config`: seguranca, JWT e tratamento global de excecoes.
- `src/main/resources/db/migration`: migrations Flyway.
- `src/test`: testes automatizados.

## Comandos

Use o Maven Wrapper do projeto:

- Executar os testes: `./mvnw test`
- Compilar: `./mvnw package`
- Iniciar a aplicacao: `./mvnw spring-boot:run`

A aplicacao depende da configuracao do banco definida em `src/main/resources/application.yaml`. Confira essa configuracao antes de iniciar a aplicacao.

## Diretrizes

- Preserve a arquitetura e os padroes existentes.
- Mantenha regras de negocio nos services; controllers devem cuidar da comunicacao HTTP.
- Use DTOs de request e response nos endpoints, em vez de expor entidades diretamente.
- Ao alterar o schema, crie uma nova migration Flyway. Evite editar migrations que ja foram aplicadas.
- Nao armazene senhas em texto puro; use o `PasswordEncoder` existente.
- Ao alterar comportamento, atualize ou adicione testes relevantes.
- Mantenha as alteracoes focadas e nao modifique arquivos sem relacao com a tarefa.