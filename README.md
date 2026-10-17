# The Library

API REST para gerenciamento de uma biblioteca pessoal. O projeto permite cadastrar livros e gêneros literários, associar livros a múltiplos gêneros e proteger os endpoints com autenticação JWT.

## O que o projeto faz

O **The Library** é um backend desenvolvido com Spring Boot que expõe endpoints HTTP para:

- Autenticar usuários via e-mail e senha, retornando um token JWT
- Gerenciar livros (criar, listar, buscar, atualizar e excluir)
- Gerenciar gêneros literários (criar, listar, buscar, atualizar e excluir)
- Relacionar livros com um ou mais gêneros literários

Todos os endpoints, exceto registro e login, exigem autenticação via header `Authorization: Bearer <token>`.

## Features

- **Autenticação JWT** — login stateless com Spring Security e tokens assinados (Auth0 JWT)
- **CRUD de livros** — nome, sinopse, data de lançamento, nota e gêneros associados
- **CRUD de gêneros literários** — cadastro e manutenção de categorias como ficção, fantasia etc.
- **Relacionamento N:N** — um livro pode ter vários gêneros literários
- **Validação de requests** — Bean Validation (`@Valid`, `@NotEmpty`) nos endpoints de criação e atualização
- **Tratamento de erros de validação** — respostas estruturadas em JSON para campos inválidos
- **Persistência com JPA/Hibernate** — entidades mapeadas para PostgreSQL
- **Migrations com Flyway** — versionamento do schema do banco
- **Documentação da API** — Swagger UI via SpringDoc OpenAPI
- **Docker Compose** — PostgreSQL pronto para subir localmente
- **Variáveis de ambiente** — suporte a `.env` para configuração do banco e segredo JWT

## Stack

| Tecnologia | Uso |
|---|---|
| Java 21 | Linguagem |
| Spring Boot 3.5 | Framework |
| Spring Security | Autenticação e autorização |
| Spring Data JPA | Persistência |
| PostgreSQL 16 | Banco de dados |
| Flyway | Migrations |
| Lombok | Redução de boilerplate |
| SpringDoc OpenAPI | Documentação Swagger |
| Docker Compose | Banco local |

## Pré-requisitos

- [Java 21](https://adoptium.net/)
- [Docker](https://www.docker.com/) e Docker Compose (para o banco)
- Maven (opcional — o projeto inclui o Maven Wrapper)

## Como rodar

### 1. Clonar o repositório

```bash
git clone <url-do-repositorio>
cd thelibrary
```

### 2. Configurar variáveis de ambiente

Copie o arquivo de exemplo e preencha os valores:

```bash
cp .env.example .env
```

Exemplo de `.env`:

```env
DB_USER=admin
DB_PASSWORD=admin
DB_NAME=thelibrary
DB_PORT=5432
```

A aplicação também aceita `DB_URL` diretamente. Se não for informada, o padrão é:

```
jdbc:postgresql://localhost:5432/thelibrary
```

O segredo usado para assinar os tokens JWT fica em `spring.thelibrary.security.secret` no `application.yaml` (padrão: `admin`). Em produção, altere esse valor.

### 3. Subir o banco de dados

```bash
docker compose up -d
```

Isso sobe um PostgreSQL na porta definida em `DB_PORT` (padrão `5432`).

### 4. Executar a aplicação

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

### 5. Acessar a documentação Swagger

Com a aplicação rodando, abra:

```
http://localhost:8080/swagger-ui/index.html
```

## Autenticação

Endpoints protegidos exigem o header:

```http
Authorization: Bearer <token>
```

O token é obtido no login e expira em **24 horas**.

---

## Referência da API

**Base URL:** `http://localhost:8080`

### Visão geral

| Método | Endpoint | Auth | Body |
|---|---|---|---|
| `POST` | `/thelibrary/auth/register` | Não | Sim |
| `POST` | `/thelibrary/auth/login` | Não | Sim |
| `POST` | `/thelibrary/literarygenre/create` | Sim | Sim |
| `GET` | `/thelibrary/literarygenre/get` | Sim | Não |
| `GET` | `/thelibrary/literarygenre/get/{id}` | Sim | Não |
| `PUT` | `/thelibrary/literarygenre/update/{id}` | Sim | Sim |
| `DELETE` | `/thelibrary/literarygenre/delete/{id}` | Sim | Não |
| `POST` | `/thelibrary/book/create` | Sim | Sim |
| `GET` | `/thelibrary/book/get` | Sim | Não |
| `GET` | `/thelibrary/book/get/{id}` | Sim | Não |
| `PUT` | `/thelibrary/book/update/{id}` | Sim | Sim |
| `DELETE` | `/thelibrary/book/delete/{id}` | Sim | Não |

---

### Autenticação

#### `POST /thelibrary/auth/register`

Cadastra um usuário. Não exige autenticação.

**Headers:**

```http
Content-Type: application/json
```

**Request body:**

```json
{
  "username": "usuario",
  "email": "usuario@email.com",
  "password": "senha123"
}
```

| Campo | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `username` | string | Sim | Nome do usuário |
| `email` | string | Sim | E-mail do usuário |
| `password` | string | Sim | Senha do usuário |

**Resposta `201 Created`:**

```json
{
  "id": 1,
  "username": "usuario",
  "email": "usuario@email.com"
}
```

#### `POST /thelibrary/auth/login`

Autentica o usuário e retorna um token JWT.

**Headers:**

```http
Content-Type: application/json
```

**Request body:**

```json
{
  "email": "usuario@email.com",
  "password": "senha123"
}
```

| Campo | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `email` | string | Sim | E-mail usado no login |
| `password` | string | Sim | Senha do usuário |

**Resposta `200 OK`:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

**Erros comuns:**

| Status | Situação |
|---|---|
| `401` | E-mail ou senha inválidos |
| `400` | JSON malformado |

---

### Gêneros literários

#### `POST /thelibrary/literarygenre/create`

Cria um novo gênero literário.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <token>
```

**Request body:**

```json
{
  "name": "Fantasia"
}
```

| Campo | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `name` | string | Sim | Nome do gênero |

**Resposta `201 Created`:**

```json
{
  "id": 1,
  "name": "Fantasia"
}
```

---

#### `GET /thelibrary/literarygenre/get`

Lista todos os gêneros literários.

**Headers:**

```http
Authorization: Bearer <token>
```

**Resposta `200 OK`:**

```json
[
  {
    "id": 1,
    "name": "Fantasia"
  },
  {
    "id": 2,
    "name": "Ficção científica"
  }
]
```

---

#### `GET /thelibrary/literarygenre/get/{id}`

Busca um gênero pelo ID.

**Headers:**

```http
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do gênero |

**Resposta `200 OK`:**

```json
{
  "id": 1,
  "name": "Fantasia"
}
```

**Resposta `404 Not Found`:** gênero não encontrado.

---

#### `PUT /thelibrary/literarygenre/update/{id}`

Atualiza um gênero existente.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do gênero |

**Request body:**

```json
{
  "name": "Fantasia épica"
}
```

**Resposta `200 OK`:**

```json
{
  "id": 1,
  "name": "Fantasia épica"
}
```

**Resposta `404 Not Found`:** gênero não encontrado.

---

#### `DELETE /thelibrary/literarygenre/delete/{id}`

Remove um gênero pelo ID.

**Headers:**

```http
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do gênero |

**Resposta `204 No Content`:** excluído com sucesso.

**Resposta `404 Not Found`:** gênero não encontrado.

---

### Livros

#### `POST /thelibrary/book/create`

Cria um novo livro.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <token>
```

**Request body:**

```json
{
  "name": "O Senhor dos Anéis",
  "synopsis": "Uma jornada épica pela Terra-média.",
  "releaseDate": "29/07/1954",
  "rating": 9.5,
  "literaryGenre": [1, 2]
}
```

| Campo | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `name` | string | Sim | Título do livro |
| `synopsis` | string | Sim | Sinopse |
| `releaseDate` | string | Não | Data no formato `dd/MM/yyyy` |
| `rating` | number | Não | Nota do livro |
| `literaryGenre` | array de long | Não | IDs dos gêneros associados |

**Resposta `201 Created`:**

```json
{
  "id": 1,
  "name": "O Senhor dos Anéis",
  "synopsis": "Uma jornada épica pela Terra-média.",
  "releaseDate": "29/07/1954",
  "rating": 9.5,
  "literaryGenres": [
    {
      "id": 1,
      "name": "Fantasia"
    },
    {
      "id": 2,
      "name": "Aventura"
    }
  ]
}
```

---

#### `GET /thelibrary/book/get`

Lista todos os livros.

**Headers:**

```http
Authorization: Bearer <token>
```

**Resposta `200 OK`:**

```json
[
  {
    "id": 1,
    "name": "O Senhor dos Anéis",
    "synopsis": "Uma jornada épica pela Terra-média.",
    "releaseDate": "29/07/1954",
    "rating": 9.5,
    "literaryGenres": [
      {
        "id": 1,
        "name": "Fantasia"
      }
    ]
  }
]
```

---

#### `GET /thelibrary/book/get/{id}`

Busca um livro pelo ID.

**Headers:**

```http
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do livro |

**Resposta `200 OK`:**

```json
{
  "id": 1,
  "name": "O Senhor dos Anéis",
  "synopsis": "Uma jornada épica pela Terra-média.",
  "releaseDate": "29/07/1954",
  "rating": 9.5,
  "literaryGenres": [
    {
      "id": 1,
      "name": "Fantasia"
    }
  ]
}
```

**Resposta `404 Not Found`:** livro não encontrado.

---

#### `PUT /thelibrary/book/update/{id}`

Atualiza um livro existente.

**Headers:**

```http
Content-Type: application/json
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do livro |

**Request body:** (mesmo formato do create)

```json
{
  "name": "O Senhor dos Anéis - Edição especial",
  "synopsis": "Uma jornada épica pela Terra-média.",
  "releaseDate": "29/07/1954",
  "rating": 10.0,
  "literaryGenre": [1]
}
```

**Resposta `200 OK`:**

```json
{
  "id": 1,
  "name": "O Senhor dos Anéis - Edição especial",
  "synopsis": "Uma jornada épica pela Terra-média.",
  "releaseDate": "29/07/1954",
  "rating": 10.0,
  "literaryGenres": [
    {
      "id": 1,
      "name": "Fantasia"
    }
  ]
}
```

**Resposta `404 Not Found`:** livro não encontrado.

---

#### `DELETE /thelibrary/book/delete/{id}`

Remove um livro pelo ID.

**Headers:**

```http
Authorization: Bearer <token>
```

**Path param:**

| Param | Tipo | Descrição |
|---|---|---|
| `id` | long | ID do livro |

**Resposta `204 No Content`:** excluído com sucesso.

**Resposta `404 Not Found`:** livro não encontrado.

---

### Erros de validação

Endpoints com `@Valid` (`POST` e `PUT` de livros e gêneros) retornam `400 Bad Request` quando campos obrigatórios estão ausentes:

```json
{
  "name": "Name is required",
  "synopsis": "Synopsis is required"
}
```

## Estrutura do projeto

```
src/main/java/com/test/rafael/thelibrary/
├── Controller/          # Endpoints REST e DTOs (Request/Response)
├── Service/             # Regras de negócio
├── Repository/          # Acesso ao banco (Spring Data JPA)
├── Entity/              # Entidades JPA (User, Book, LiteraryGenre)
├── Mapper/              # Conversão entre entidades e DTOs
├── config/              # Segurança, JWT e tratamento global de erros
└── Exception/           # Exceções customizadas

src/main/resources/
├── application.yaml     # Configurações da aplicação
└── db.migration/        # Scripts Flyway
```

## Rodar os testes

```bash
./mvnw test
```

## Licença

Este projeto é de uso educacional/pessoal.
