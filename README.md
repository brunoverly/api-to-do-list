# ✅ API To-Do List

<div align="center">

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.13-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-336791?style=for-the-badge&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-0A66C2?style=for-the-badge)

</div>

API REST para gerenciamento de tarefas (To-Do List), com operações completas de cadastro, consulta, atualização e remoção de tarefas.

---

## 📌 Descrição

Este projeto é uma API desenvolvida com **Spring Boot** para controle de tarefas.  
Ela permite:

- Criar tarefas
- Listar tarefas com paginação
- Buscar tarefa por ID
- Atualizar tarefa
- Remover tarefa

A aplicação utiliza **PostgreSQL** para persistência e segue uma arquitetura em camadas (`controller`, `service`, `repository`, `dto`, `entity`).

---

## 🛠️ Tecnologias usadas

- **Java 17**
- **Spring Boot 3.5.13**
- **Spring Web**
- **Spring Data JPA**
- **Spring Validation**
- **PostgreSQL**
- **MapStruct**
- **Lombok**
- **SpringDoc OpenAPI (Swagger)**
- **Maven**

---

## ▶️ Como rodar o projeto

### Pré-requisitos

- Java 17+
- PostgreSQL
- Maven (ou usar `mvnw` do projeto)

### 1. Clonar o repositório

```bash
git clone https://github.com/brunoverly/api-to-do-list.git
cd api-to-do-list
```

### 2. Configurar banco de dados

Crie um banco PostgreSQL (exemplo):

```sql
CREATE DATABASE todolist;
```

Depois configure as credenciais no `application.properties` (em `src/main/resources`), por exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todolist
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

### 3. Executar a aplicação

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## 🌐 Endpoints da API

Base URL: `http://localhost:8080/task`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/task` | Lista tarefas (paginado) |
| GET | `/task/{id}` | Busca tarefa por ID |
| POST | `/task` | Cria nova tarefa |
| PUT | `/task/{id}` | Atualiza tarefa |
| DELETE | `/task/{id}` | Remove tarefa |

### Exemplo de payload (POST/PUT)

```json
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Criar API de tarefas",
  "status": "PENDENTE"
}
```

---

## 📚 Documentação Swagger

Com a aplicação rodando:

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/v3/api-docs`

---

## 👨‍💻 Autor

Feito por [**Bruno Verly**](https://github.com/brunoverly)