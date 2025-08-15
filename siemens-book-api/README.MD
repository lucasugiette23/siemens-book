---

# 🟥 `backend/README.md`

```markdown
# Siemens Book — Backend (Spring Boot)

API REST em **Java + Spring Boot** para gerenciar **Authors**, **Genres** e **Books**.
Regra de negócio: cada **Book** pertence a **um** Author e **um** Genre. Identificadores públicos com **UUID**.

## 📦 Stack
- Spring Boot 3 (Web, Validation, JPA/Hibernate)
- PostgreSQL
- Lombok
- MapStruct (opcional; neste projeto usamos mapeamento manual nos services)
- Springdoc OpenAPI (Swagger) — se habilitado
- Testes: JUnit 5, Mockito, (opcional) MockMvc

## 🗂️ Estrutura (alto nível)
src/main/java/...
├─ controller/ # REST controllers (v1)
├─ service/ # regras de negócio
├─ dto/ # Requests/Responses
├─ model/ # entidades JPA (Author, Genre, Book)
├─ repository/ # Spring Data JPA
├─ exception/ # NotFoundException, BusinessException, AppException
└─ config/ # (opcional) Swagger, CORS por perfil, etc.

markdown
Copiar

### Entidades (resumo)
- `Author { id: Long, uuid: UUID, name, books[] }`
- `Genre  { id: Long, uuid: UUID, name, books[] }`
- `Book   { id: Long, uuid: UUID, title, author(FK), genre(FK) }`
- `@ManyToOne(optional = false)` garante integridade
- `uuid` gerado em `@PrePersist`

### DTOs (exemplos)
- `AuthorRequest { name }` / `AuthorResponse { uuid, name, booksCount }`
- `GenreRequest { name }`  / `GenreResponse { uuid, name, booksCount }`
- `BookCreateRequest { title, authorUuid, genreUuid }`
- `BookUpdateRequest { uuid, title?, authorUuid?, genreUuid? }`
- `BookResponse { uuid, title, authorName, genreName }`

## ⚙️ Configuração (application.properties)
**Dev local (sem Docker):**
```properties
server.port=8080
spring.datasource.url=jdbc:postgresql://localhost:5432/siemens_book
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
Em docker-compose, a URL muda para jdbc:postgresql://db:5432/siemens_book (o hostname é o nome do serviço do banco).

▶️ Rodando em desenvolvimento
Opção A — Postgres via Docker + app local
Suba o DB:

bash
Copiar
docker run --name siemens-book-db -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=siemens_book -p 5432:5432 -d postgres:15
Rode a aplicação:

bash
Copiar
./mvnw spring-boot:run
# ou: mvn spring-boot:run
API em: http://localhost:8080/api/v1

Opção B — docker-compose (full stack)
Na raiz do monorepo (onde está o docker-compose.yml com db + backend + frontend):

bash
Copiar
docker compose up --build
# Backend: http://localhost:8080
📚 Swagger / OpenAPI
Se o springdoc estiver habilitado:

bash
Copiar
http://localhost:8080/swagger-ui/index.html
🧪 Testes
Unit (services): Mockito (sem subir contexto)

Web slice (controllers): @WebMvcTest + @MockBean

bash
Copiar
mvn -q -Dtest=*ServiceTest,*ControllerTest test
Evite @SpringBootTest se não tiver H2/Testcontainers configurado.

🧭 Endpoints (v1)
Authors

POST /api/v1/authors — cria

GET /api/v1/authors/{uuid} — busca

GET /api/v1/authors — lista (paginado opcional)

PUT /api/v1/authors/{uuid} — atualiza

DELETE /api/v1/authors/{uuid} — remove (bloqueia se ainda houver books)

Genres

POST /api/v1/genres — cria

GET /api/v1/genres/{uuid} — busca

GET /api/v1/genres — lista

PUT /api/v1/genres/{uuid} — atualiza

DELETE /api/v1/genres/{uuid} — remove (bloqueia se ainda houver books)

Books

POST /api/v1/books — cria (require: title, authorUuid, genreUuid)

GET /api/v1/books/{uuid} — busca

GET /api/v1/books — lista

PUT /api/v1/books — atualiza (body com uuid + campos opcionais)

DELETE /api/v1/books/{uuid} — remove

Exemplos (curl)
bash
Copiar
# Author
curl -X POST http://localhost:8080/api/v1/authors -H "Content-Type: application/json" -d '{"name":"J. R. R. Tolkien"}'

# Genre
curl -X POST http://localhost:8080/api/v1/genres -H "Content-Type: application/json" -d '{"name":"Fantasy"}'

# Book (use os UUIDs retornados acima)
curl -X POST http://localhost:8080/api/v1/books -H "Content-Type: application/json" \
-d '{"title":"The Hobbit","authorUuid":"<AUTHOR_UUID>","genreUuid":"<GENRE_UUID>"}'

🚨 Tratamento de erros

@RestControllerAdvice padroniza respostas:

NotFoundException → 404

BusinessException → 400

Validações (@Valid) → 422 com lista de campos e mensagens

🐳 Docker

backend/Dockerfile (multi-stage Maven + JRE) já incluso.
Em docker-compose.yml, o backend recebe as variáveis de datasource por environment.

💾 Banco de dados

Imagem: postgres:15

DB: siemens_book

User/Pass: postgres / postgres

Volume: nomeado (persistência), configurado no docker-compose.yml.

✅ Checklist

API versionada (/api/v1)

DTOs Request/Response

UUID como identificador público

Regras de negócio + validações

Errors padronizados

Testes unitários

Dockerfile e compose