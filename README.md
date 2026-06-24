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
Operação (SALVAR / ATUALIZAR / EXCLUIR)

↓                    ↓

PostgreSQL             MongoDB

(dados da venda)     (log da operação)

## Como executar

**Pré-requisitos:** Java 21, Maven, PostgreSQL, MongoDB

```bash
# Clone o repositório
git clone https://github.com/bdlc95/Tarefa_Testes3.git

# Configure as conexões no persistence.xml (JPA) e no MongoConfig
# PostgreSQL: banco sistema_vendas
# MongoDB: banco sistema_vendas_logs

# Execute os testes
./mvnw test
```
