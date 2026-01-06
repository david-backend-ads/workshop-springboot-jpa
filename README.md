# Workshop Spring Boot + JPA (API REST)

🇧🇷 Português | 🇺🇸 English

---

## 🇧🇷 PORTUGUÊS

### 📦 Descrição do Projeto

Este projeto é uma **API REST backend** desenvolvida com **Spring Boot** e **Spring Data JPA**, com foco em **boas práticas de arquitetura**, **organização de código**, **modelagem de domínio**, **uso de DTOs** e **tratamento de exceções**.

O domínio simula um **sistema de e-commerce**, contendo usuários, pedidos, produtos, categorias, itens de pedido e pagamento.

⚠️ Este projeto representa **apenas o backend da aplicação**.  
Não existe frontend implementado.

---

### 🚀 Tecnologias Utilizadas

- Java 25  
- Spring Boot 4.x  
- Spring Web  
- Spring Data JPA (Hibernate)  
- Banco de dados H2 (em memória)  
- Maven  
- Lombok  
- Apache Tomcat (embutido)

---

### 🎯 Objetivo do Projeto

- Construir uma API REST profissional
- Aplicar arquitetura em camadas
- Modelar corretamente entidades e relacionamentos JPA
- Utilizar DTOs para controle de dados expostos
- Implementar tratamento global de exceções
- Entender integridade referencial no banco de dados
- Praticar operações CRUD via HTTP

---

### 🧠 Arquitetura do Projeto

O projeto foi organizado em camadas, seguindo padrões utilizados no mercado:

```
com.nm068.workshop
│
├── entities                 → Entidades JPA (modelo de domínio)
├── repositories             → Repositórios Spring Data JPA
├── services                 → Regras de negócio
├── resources                → Controllers REST
├── dto                      → Data Transfer Objects
├── config                   → Configurações e carga de dados
└── resources.exceptions     → Tratamento global de exceções
```

#### Por que essa separação?

- Melhor organização do código  
- Baixo acoplamento  
- Facilita manutenção e evolução  
- Padrão exigido em entrevistas técnicas  

---

### 🧩 Modelo de Domínio (Resumo)

- **User**
  - Um usuário pode possuir vários pedidos (1:N)
- **Order**
  - Pertence a um usuário
  - Possui itens (OrderItem)
  - Pode possuir um pagamento (1:1)
- **Product**
  - Pode pertencer a várias categorias (N:N)
- **Category**
  - Agrupa produtos
- **OrderItem**
  - Entidade de junção entre Order e Product
  - Armazena quantidade e preço no momento da compra
- **Payment**
  - Associado a um pedido

---

### 🔄 Endpoints Disponíveis

**Users**
- GET `/users`
- GET `/users/{id}`
- POST `/users`
- PUT `/users/{id}`
- DELETE `/users/{id}`

**Orders**
- GET `/orders`
- GET `/orders/{id}`

**Products**
- GET `/products`
- GET `/products/{id}`

**Categories**
- GET `/categories`
- GET `/categories/{id}`

---

### ❌ Tratamento de Erros

Tratamento global implementado com `@ControllerAdvice`.

**Exemplo – Recurso não encontrado (404):**
```json
{
  "status": 404,
  "error": "Resource not found",
  "message": "Resource not found. Id: 9999",
  "path": "/users/9999"
}
```

**Exemplo – Erro de integridade do banco (400):**
```json
{
  "status": 400,
  "error": "Database error",
  "message": "Referential integrity constraint violation",
  "path": "/users/1"
}
```

---

### 🧪 Testes

Os testes foram realizados manualmente utilizando:
- PowerShell (`Invoke-RestMethod`)
- Navegador
- Console do banco H2

---

### ⚙️ Como Executar o Projeto

1. Clone o repositório
2. Abra o projeto em uma IDE (IntelliJ, Eclipse, etc.)
3. Execute a classe:

```
WorkshopSpringbootJpaApplication
```

4. A API estará disponível em:
```
http://localhost:8080
```

5. Console do H2:
```
http://localhost:8080/h2-console
```

---

### 🔧 Possíveis Melhorias Futuras

- Paginação com `Pageable`
- Validações com Bean Validation (`@Valid`)
- Swagger / OpenAPI
- Testes automatizados (JUnit + MockMvc)
- Banco PostgreSQL ou MySQL
- Autenticação e autorização (JWT)

---

### 📚 Principais Aprendizados

- Arquitetura REST
- Separação de responsabilidades
- JPA e Hibernate
- DTOs
- Tratamento de exceções
- Integridade referencial
- Pensamento crítico em backend

---

## 🇺🇸 ENGLISH

### 📦 Project Description

This project is a **RESTful backend API** built with **Spring Boot** and **Spring Data JPA**, focusing on **clean architecture**, **domain modeling**, **DTO usage**, and **global exception handling**.

The domain simulates an **e-commerce system**, including users, orders, products, categories, order items, and payments.

⚠️ This project contains **backend only**.  
No frontend implementation is included.

---

### 🚀 Technologies Used

- Java 25  
- Spring Boot 4.x  
- Spring Web  
- Spring Data JPA (Hibernate)  
- H2 In-Memory Database  
- Maven  
- Lombok  
- Embedded Apache Tomcat  

---

### 🎯 Project Goals

- Build a professional REST API
- Apply layered architecture
- Model JPA relationships correctly
- Use DTOs to control exposed data
- Implement global exception handling
- Understand database referential integrity
- Practice CRUD operations via HTTP

---

### 🧠 Project Architecture

```
com.nm068.workshop
│
├── entities
├── repositories
├── services
├── resources
├── dto
├── config
└── resources.exceptions
```

---

### 🧩 Domain Model Overview

- **User** → many orders (1:N)
- **Order** → belongs to a user
- **OrderItem** → join entity with quantity and price
- **Product** ↔ **Category** (N:N)
- **Payment** → one-to-one with order

---

### 🔄 Available Endpoints

- `/users`
- `/orders`
- `/products`
- `/categories`

---

### ❌ Error Handling

Centralized error handling using `@ControllerAdvice`.

- **404** → Resource not found
- **400** → Database integrity violation

---

### ⚙️ How to Run

1. Clone the repository
2. Open it in an IDE
3. Run:

```
WorkshopSpringbootJpaApplication
```

4. API available at:
```
http://localhost:8080
```

---

### 📚 Key Learnings

- REST API design
- Backend architecture
- JPA relationships
- DTO usage
- Exception handling
- Referential integrity
- Backend problem-solving mindset

---

### ✍️ Autor / Author

Projeto desenvolvido por **david-backend-ads**, com apoio e orientação do **ChatGPT**, como parte de um processo de aprendizado em **Back-end Java com Spring Boot**.  
Project developed by **david-backend-ads**, with assistance from **ChatGPT**, focused on learning and applying professional **Java Back-end** and **Spring Boot** best practices.
