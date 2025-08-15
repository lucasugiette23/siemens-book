# Siemens Book — Frontend (Vue 3)

SPA em **Vue 3 + Vite + TypeScript**, com **Pinia** (store), **Vue Router**, **Axios** (services + interceptors) e **Bootstrap 5** para UI.  
Consome a API do backend (`/api/v1`) usando **UUID** como identificador público.

## 📦 Stack
- Vue 3 + Vite (TypeScript)
- Pinia (state management)
- Vue Router
- Axios (services, interceptors)
- Bootstrap 5 (CSS)
- Vitest + Vue Test Utils (unit tests)
- Docker (Nginx image para produção)

## 🗂️ Estrutura
src/
├─ api/api.ts # axios + interceptors
├─ models/index.ts # interfaces (Author, Genre, Book, Page)
├─ services/ # chamadas HTTP (authors/genres/books)
├─ store/ # Pinia stores (authors/genres/books)
├─ router/index.ts # rotas (/, /authors, /genres, /books)
├─ views/ # páginas
├─ components/ # formulários dos CRUDs
├─ App.vue / main.ts

npm run build
🐳 Docker

O frontend já vem com Dockerfile (build Vite + Nginx).

Build e run isolado:

docker build -t siemens-book-vue --build-arg VITE_API_URL=http://localhost:8080/api/v1 .
docker run --rm -p 3000:80 siemens-book-vue

VITE_API_URL=http://localhost:8080/api/v1


> Em Docker/compose, o build arg `VITE_API_URL` já aponta para `http://siemens-book-api:8080/api/v1`.

## ▶️ Rodando em desenvolvimento
Requer backend rodando em `:8080`.

```bash
# na pasta frontend/siemens-book-vue
npm i
cp .env.example .env  # ajuste se necessário
npm run dev
# http://localhost:3000

🧪 Testes
npm run test

🏗️ Build de produção
npm run build
npm run preview  # pré-visualização local em :3000

Docker

O frontend já vem com Dockerfile (build Vite + Nginx).

Build e run isolado:

docker build -t siemens-book-vue --build-arg VITE_API_URL=http://localhost:8080/api/v1 .
docker run --rm -p 3000:80 siemens-book-vue


Via docker-compose (recomendado): na raiz do monorepo, com o docker-compose.yml que orquestra DB + backend + frontend:

docker compose up --build
# Front: http://localhost:3000

🧭 Funcionalidades

Authors: listar, criar, atualizar e remover

Genres: listar, criar, atualizar e remover

Books: listar, criar (selecionando Author/Genre por UUID), atualizar e remover

🛣️ Rotas

/ (Home)

/authors

/genres

/books

🧩 Padrões adotados

Models/Interfaces em src/models

Services (Axios) em src/services com interceptors

State via Pinia em src/store

UI com Bootstrap 5 (apenas classes CSS; sem dependência de PostCSS)