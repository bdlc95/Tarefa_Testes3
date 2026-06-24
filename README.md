# Sistema com Dupla Persistência

Projeto acadêmico desenvolvido no curso de **Desenvolvimento Back-end Java** da EBAC, explorando a integração de dois paradigmas de banco de dados em uma única aplicação Java.

## Sobre o projeto

Extensão de um sistema de vendas que combina persistência relacional (PostgreSQL via JPA) e não-relacional (MongoDB) para fins complementares: o PostgreSQL armazena os dados principais da aplicação, enquanto o MongoDB registra um log de todas as operações realizadas (SALVAR, ATUALIZAR, EXCLUIR).

## Tecnologias utilizadas

- Java 21
- JPA / Hibernate
- PostgreSQL
- MongoDB (Community Server 8.0)
- JUnit 5
- Maven

## Funcionalidades

- Persistência principal no PostgreSQL via JPA/EntityManager
- Log automático de operações no MongoDB (`sistema_vendas_logs`)
- `LogDao` dedicado para gravação das entradas de log
- 14 testes unitários automatizados com JUnit 5

## Estrutura de persistência
