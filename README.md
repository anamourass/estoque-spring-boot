# 📦 Sistema de Estoque – Spring Boot

Este projeto é um **sistema de controle de estoque** desenvolvido em **Java com Spring Boot**, com integração ao **PostgreSQL** usando **JPA/Hibernate** e uma interface web simples em **HTML**.

O objetivo é servir como **base para aprendizado e evolução**, permitindo a inclusão de novas funcionalidades ao longo do tempo.

---

## 🚀 Funcionalidades atuais

- Cadastro de produtos
- Listagem de produtos
- Associação de produtos com categorias
- Persistência de dados com PostgreSQL
- Criação automática das tabelas via JPA
- Interface web simples (HTML)

---

## 🛠️ Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- HTML
- IntelliJ IDEA

---

## 📂 Estrutura do projeto

```text
src/
 └── main/
     ├── java/
     │   └── com/meuprojeto/estoque/
     │       ├── controller/
     │       ├── model/
     │       ├── repository/
     │       └── config/
     └── resources/
         ├── static/
         ├── templates/
         └── application.properties
