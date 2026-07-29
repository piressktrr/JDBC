#  Manga Store CLI - Gerenciador via JDBC

Uma aplicação de linha de comando (CLI) desenvolvida em Java para gerenciar o catálogo de uma loja de mangás. O sistema permite realizar operações de CRUD (Create, Read, Update, Delete) para Produtores (Publishers) e Mangás/Animes, interagindo diretamente com um banco de dados relacional.

Este projeto foi construído com foco em boas práticas de integração de banco de dados, testes automatizados e conteinerização do ambiente de desenvolvimento.

## 🚀 Tecnologias e Arquitetura

O projeto utiliza um ecossistema moderno para aplicações Java Core:

*   **Java 11+**: Linguagem base.
*   **JDBC (Java Database Connectivity)**: Comunicação pura e otimizada com o banco de dados utilizando `PreparedStatement` e `ResultSet`.
*   **MySQL**: Banco de dados relacional para persistência das entidades.
*   **Docker**: Conteinerização do banco de dados, garantindo que o ambiente suba de forma padronizada em qualquer máquina.
*   **Maven**: Gerenciamento de dependências e build do projeto.
*   **Lombok**: Redução de boilerplate code (Getters, Setters, Constructors).
*   **JUnit 5**: Criação e execução de testes unitários para garantir a integridade das regras de negócio (ex: validação de faixa etária).

---

## ⚙️ Funcionalidades

A interface via CLI disponibiliza menus interativos para:
- **Gestão de Produtores (Publishers):** Inserção, listagem, atualização e remoção.
- **Gestão de Mangás/Animes:** Associação de obras aos seus respectivos produtores, listagem e controle de catálogo.
- **Regras de Negócio Validadas:** Verificações de integridade testadas automatizadamente.

---
