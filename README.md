# CR Backend

## Objetivo
O objetivo desse projeto é criar um backend para o sistema de gerenciamento de clientes. 

## Tecnologias

- Java 17
- Spring Boot
- MySQL
- Maven
- Git
- GitHub

## Como executar

1. Clone o repositório
2. Crie um arquivo .env na raiz do projeto
3. Execute o comando `mvn spring-boot:run`

## Endpoints

- GET /relacionamento
- GET /relacionamento/{id}
- POST /relacionamento
- PUT /relacionamento/{id}

- GET /ratingcredito
- POST /ratingcredito
- PUT /ratingcredito/{id}
- DELETE /ratingcredito/{id}

- GET /usuario
- GET /usuario/{id}
- POST /usuario
- POST /usuario/login

- GET /produto
- POST /produto
- PUT /produto/{id}

- API terá melhorias no futuro para atender as necessidades do sistema, que será usado para gerenciar clientes e produtos.
