# Cadastro de Clientes - Spring Boot + H2 + Swagger + ViaCEP

Projeto simples em Spring Boot para cadastro de clientes com endereço carregado automaticamente a partir do CEP.

## Tecnologias

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Swagger / OpenAPI com Springdoc
- API ViaCEP

## Camadas do projeto

```text
src/main/java/br/com/exemplo/clientes
├── config
├── controller
├── dto
├── model
├── repository
└── service
```

## Como executar

```bash
mvn spring-boot:run
```

## Swagger

Acesse:

```text
http://localhost:8080/swagger-ui.html
```

## H2 Console

Acesse:

```text
http://localhost:8080/h2-console
```

Configuração:

```text
JDBC URL: jdbc:h2:mem:clientesdb
User: sa
Password: deixe em branco
```

## Exemplo para cadastrar cliente

Endpoint:

```http
POST http://localhost:8080/clientes
```

Body:

```json
{
  "nome": "André Silva",
  "telefone": "16999999999",
  "endereco": {
    "cep": "01001000",
    "numero": "100"
  }
}
```

A API busca automaticamente o logradouro, cidade e bairro usando o ViaCEP.

## Exemplo para buscar endereço pelo CEP

Endpoint:

```http
POST http://localhost:8080/enderecos/buscar-cep
```

Body:

```json
{
  "cep": "01001000",
  "numero": "100"
}
```

## Endpoints principais

```text
POST   /clientes
GET    /clientes
GET    /clientes/{id}
DELETE /clientes/{id}
POST   /enderecos/buscar-cep
```
