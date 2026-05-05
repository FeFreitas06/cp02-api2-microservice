# 🌾 API de Fazendas e Mercados — Checkpoint 2

API RESTful desenvolvida com **Spring Boot** para gerenciamento de Fazendas e Mercados, com persistência de dados em banco MySQL. Projeto desenvolvido para o Checkpoint 2 da disciplina de Microservices and Web Engineering — FIAP.

---

## 📋 Sobre o Projeto

Esta API evoluiu o Checkpoint 1 (rotas simples com Strings) para uma solução completa com banco de dados relacional, implementando o padrão MVC com as camadas de Model, Repository e Controller, além de CRUD completo para duas entidades.

### Entidades

| Entidade | Tabela no banco | Atributos |
|----------|-----------------|-----------|
| `Fazenda` | `fazenda` | id, nome, local, animal, valor |
| `Mercado` | `mercado` | id, nome, local, produto, valor |

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 4.0.6**
- **Spring Data JPA** — camada de persistência
- **MySQL** — banco de dados relacional
- **Springdoc OpenAPI / Swagger UI** — documentação interativa da API
- **Maven** — gerenciamento de dependências
- **Docker** — infraestrutura do banco de dados

---

## 🚀 Como Rodar a Aplicação

### Pré-requisitos

- Java 17+
- Maven 3.8+
- Docker

---

### 1. Subir o banco de dados MySQL com Docker

Execute o comando abaixo para iniciar um container MySQL já configurado:

```bash
docker run -d \
  --name mysql \
  --rm \
  -e MYSQL_ROOT_PASSWORD=root_pwd \
  -e MYSQL_USER=new_user \
  -e MYSQL_PASSWORD=my_pwd \
  -p 3306:3306 \
  mysql
```

> O banco de dados `api` será criado automaticamente na primeira execução, pois a aplicação está configurada com `createDatabaseIfNotExist=true`.

---

### 2. Clonar o repositório

```bash
git clone <URL_DO_REPOSITORIO>
cd cp02-api2-microservice
```

---

### 3. Rodar a aplicação

```bash
./mvnw spring-boot:run
```

Ou, no Windows:

```bash
mvnw.cmd spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**

---

## 📚 Documentação da API (Swagger)

Acesse a interface do Swagger UI diretamente na raiz da aplicação:

```
http://localhost:8080
```

Todos os endpoints do CRUD estão documentados e podem ser testados diretamente pelo navegador.

---

## 🔗 Endpoints Disponíveis

### Fazenda — `/api/v1/fazenda`

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/api/v1/fazenda` | Cria uma nova fazenda |
| `GET` | `/api/v1/fazenda` | Lista todas as fazendas |
| `GET` | `/api/v1/fazenda/{id}` | Busca uma fazenda pelo ID |
| `PUT` | `/api/v1/fazenda/{id}` | Atualiza uma fazenda existente |
| `DELETE` | `/api/v1/fazenda/{id}` | Remove uma fazenda |

### Mercado — `/api/v1/mercado`

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/api/v1/mercado` | Cria um novo mercado |
| `GET` | `/api/v1/mercado` | Lista todos os mercados |
| `GET` | `/api/v1/mercado/{id}` | Busca um mercado pelo ID |
| `PUT` | `/api/v1/mercado/{id}` | Atualiza um mercado existente |
| `DELETE` | `/api/v1/mercado/{id}` | Remove um mercado |

---

## 📦 Exemplos de Requisição

### Criar uma Fazenda (POST)

```json
{
  "id": 1,
  "nome": "Fazenda São João",
  "local": "Interior de SP",
  "animal": "Gado",
  "valor": 1500000.00
}
```

### Criar um Mercado (POST)

```json
{
  "id": 1,
  "nome": "Mercado Central",
  "local": "Centro de Campinas",
  "produto": "Hortifruti",
  "valor": 250000.00
}
```

---

## ⚙️ Configurações da Aplicação

As configurações estão definidas em `src/main/resources/application.properties`:

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/api?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root_pwd

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

springdoc.swagger-ui.path=/
```

---

## 🗂️ Estrutura do Projeto

```
src/main/java/br/com/fiap/cpmicroservice2/
├── Application.java
├── controller/
│   ├── FazendaController.java
│   └── MercadoController.java
├── model/
│   ├── Fazenda.java
│   └── Mercado.java
└── repository/
    ├── FazendaRepository.java
    └── MercadoRepository.java
```
