# TODO LIST API – Sistema de Gerenciamento de Tarefas

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-6DB33F?logo=springboot&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-8.5-02303A?logo=gradle&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15--alpine-4169E1?logo=postgresql&logoColor=white)
![JJWT](https://img.shields.io/badge/JJWT-0.12.3-000000?logo=jsonwebtokens&logoColor=white)
![Swagger](https://img.shields.io/badge/SpringDoc%20OpenAPI-2.3.0-85EA2D?logo=swagger&logoColor=black)
![Lombok](https://img.shields.io/badge/Lombok-active-BC0C0C?logo=lombok&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-blue?logo=docker&logoColor=white)

---

## 🧩 Visão Geral

O **TODO API** é uma aplicação **RESTful** completa para gerenciamento de tarefas, desenvolvida em **Java 17** com **Spring Boot 3.5.7**.  
Ela permite cadastrar usuários, autenticar com **JWT**, criar, listar, atualizar e excluir tarefas, além de marcar tarefas como concluídas ou pendentes.

A aplicação segue **arquitetura em camadas (Model–Repository–Service–Controller)** e utiliza **PostgreSQL** como banco de dados.

---

## 🚀 Principais Funcionalidades

- Cadastro e autenticação de usuários com JWT  
- CRUD completo de tarefas   
- Segurança com **Spring Security**  
- Documentação automática com **Swagger (SpringDoc OpenAPI)**  

---

## 🧠 Tecnologias Utilizadas

| Categoria | Tecnologia | Versão |
|------------|-------------|--------|
| Linguagem | Java | 17 |
| Framework | Spring Boot | 3.5.7 |
| Build Tool | Gradle | 8.5 |
| Banco de Dados | PostgreSQL | 15-alpine |
| Segurança | JJWT | 0.12.3 |
| Documentação | SpringDoc OpenAPI |
| Utilitários | Lombok, SLF4J, Bean Validation |
| Infraestrutura | Docker Compose, pgAdmin 4 |

---

## 🧱 Arquitetura

```
com.example.todo_api/
├── model/          # Entidades JPA (Usuario, Tarefa)
├── repository/     # Interfaces de acesso a dados
├── service/        # Lógica de negócio
├── dto/            # Objetos de transferência de dados
├── config/         # Configurações (Security, JWT)
├── controller/     # Endpoints REST
└── TodoApiApplication.java  # Classe principal
```

---

## 🔒 Segurança

A autenticação é feita via **JWT**:

1. `POST /auth/registrar` — Cria usuário e retorna token.  
2. `POST /auth/login` — Autentica e retorna novo token.  
3. Token deve ser enviado no header:  
   ```
   Authorization: Bearer <token>
   ```
4. Endpoints `/auth/**` são públicos; os demais exigem autenticação.

Senhas são criptografadas com **BCrypt** e tokens possuem expiração de **24h**.

---

## 🐳 Infraestrutura com Docker

Arquivo `docker-compose.yml` inclui:
- **PostgreSQL 15-alpine** (porta 5432)
- **pgAdmin 4** (porta 8081)

Comandos úteis:
```bash
docker-compose up -d        # Iniciar containers
docker-compose stop         # Parar containers
docker-compose down -v      # Remover tudo (inclui volumes)
```

---

## 🧪 Execução Local

```bash
# Compilar o projeto
./gradlew build

# Executar a aplicação
./gradlew bootRun
```

A API estará disponível em:  
👉 [http://localhost:8080](http://localhost:8080)

Swagger UI:  
👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 📄 Endpoints Principais

### 🔐 Autenticação
| Método | Endpoint | Descrição |
|---------|-----------|-----------|
| POST | `/auth/registrar` | Cria novo usuário |
| POST | `/auth/login` | Retorna token JWT |

### 👤 Usuários
| Método | Endpoint | Descrição |
|---------|-----------|-----------|
| GET | `/usuarios/{id}` | Buscar por ID |
| GET | `/usuarios/email/{email}` | Buscar por e-mail |

### ✅ Tarefas
| Método | Endpoint | Descrição |
|---------|-----------|-----------|
| POST | `/tarefas` | Criar tarefa |
| GET | `/tarefas` | Listar tarefas pendentes |
| GET | `/tarefas/{id}` | Buscar tarefa por ID |
| PUT | `/tarefas/{id}` | Atualizar tarefa |
| DELETE | `/tarefas/{id}` | Excluir tarefa |
| PATCH | `/tarefas/{id}/concluir` | Marcar como concluída |

---

## 💡 Boas Práticas Implementadas

- Arquitetura em camadas  
- Injeção de dependência com Lombok (`@RequiredArgsConstructor`)  
- DTOs separados para Request e Response  
- Criptografia de senha com **BCrypt**  
- Autenticação stateless com **JWT**  
- Validação com **Bean Validation**  
- Logging estruturado (**SLF4J**)  
- Documentação com **Swagger UI**

---

## 🧾 Licença
Projeto de código aberto sob licença **MIT**.
