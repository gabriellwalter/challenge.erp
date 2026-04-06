# Sistema ERP - Documentação

Sistema de gerenciamento de pedidos, produtos e itens desenvolvido com Spring Boot e PostgreSQL.

## ?? Pré-requisitos

- **Java 17** ou superior
- **Maven 3.6+**
- **PostgreSQL 12+**

## ?? Configuração do Banco de Dados

1. Crie um banco de dados PostgreSQL:
```sql
CREATE DATABASE erp_db;
CREATE USER erp_user WITH PASSWORD '123456';
GRANT ALL PRIVILEGES ON DATABASE erp_db TO erp_user;
```

2. As configurações estão em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/erp_db
spring.datasource.username=erp_user
spring.datasource.password=123456
```

## ?? Como Executar

### Via Maven:
```bash
mvn spring-boot:run
```

### Via JAR:
```bash
mvn clean package
java -jar target/erp-0.0.1-SNAPSHOT.jar
```

A aplicação estará disponível em: **http://localhost:8080**

## ?? Executar Testes

```bash
mvn test
```

## ?? Endpoints REST

Base URL: `http://localhost:8080`

### ?? Produtos (`/produtos`)

#### Listar produtos (com paginação)
```http
GET /produtos?page=0&size=10
```

#### Buscar produto por ID
```http
GET /produtos/{id}
```

#### Criar produto
```http
POST /produtos
Content-Type: application/json

{
  "nome": "Notebook Dell",
  "preco": 3500.00,
  "tipo": "PRODUTO",
  "ativo": true
}
```

**Tipos disponíveis**: `PRODUTO` ou `SERVICO`

#### Atualizar produto
```http
PUT /produtos/{id}
Content-Type: application/json

{
  "nome": "Notebook Dell XPS",
  "preco": 4500.00,
  "tipo": "PRODUTO",
  "ativo": true
}
```

#### Deletar produto
```http
DELETE /produtos/{id}
```

---

### ?? Pedidos (`/pedidos`)

#### Listar pedidos
```http
GET /pedidos?page=0&size=10
```

#### Buscar pedido por ID
```http
GET /pedidos/{id}
```

#### Criar pedido
```http
POST /pedidos
Content-Type: application/json

{
  "status": "ABERTO",
  "desconto": 0
}
```

**Status disponíveis**: `ABERTO` ou `FECHADO`

#### Aplicar desconto ao pedido
```http
POST /pedidos/{id}/desconto
Content-Type: application/json

10.0
```

O valor é o percentual de desconto (0-100). Desconto só é aplicado a pedidos ABERTOS e apenas para produtos do tipo PRODUTO.

#### Atualizar pedido
```http
PUT /pedidos/{id}
Content-Type: application/json

{
  "status": "FECHADO",
  "desconto": 10.0
}
```

#### Deletar pedido
```http
DELETE /pedidos/{id}
```

---

### ?? Itens do Pedido (`/itens`)

#### Listar itens
```http
GET /itens?page=0&size=10
```

#### Buscar item por ID
```http
GET /itens/{id}
```

#### Criar item
```http
POST /itens
Content-Type: application/json

{
  "pedido": {
    "id": "uuid-do-pedido"
  },
  "produto": {
    "id": "uuid-do-produto"
  },
  "quantidade": 2,
  "precoUnitario": 3500.00
}
```

#### Atualizar item
```http
PUT /itens/{id}
Content-Type: application/json

{
  "pedido": {
    "id": "uuid-do-pedido"
  },
  "produto": {
    "id": "uuid-do-produto"
  },
  "quantidade": 5,
  "precoUnitario": 3200.00
}
```

#### Deletar item
```http
DELETE /itens/{id}
```

---

## ?? Regras de Negócio

### Produtos
- ? Nome do produto deve ser **único**
- ? Produtos **inativos** não podem ser adicionados a pedidos
- ? Produto **vinculado** a itens de pedido **não pode ser deletado**

### Pedidos
- ? Desconto só pode ser aplicado em pedidos com status **ABERTO**
- ? Desconto é aplicado **apenas em produtos** (tipo PRODUTO), não em serviços
- ? Percentual de desconto deve estar entre **0 e 100**

### Itens de Pedido
- ? Produto deve estar **ativo** para ser adicionado ao pedido
- ? Validação automática do produto antes de criar/atualizar item

---

## ?? Modelo de Dados

### Produto
- `id` (UUID): Identificador único
- `nome` (String): Nome único do produto
- `preco` (double): Preço do produto
- `tipo` (Enum): PRODUTO ou SERVICO
- `ativo` (boolean): Se o produto está ativo

### Pedido
- `id` (UUID): Identificador único
- `status` (Enum): ABERTO ou FECHADO
- `desconto` (double): Percentual de desconto aplicado

### ItemPedido
- `id` (UUID): Identificador único
- `pedido` (Pedido): Referência ao pedido
- `produto` (Produto): Referência ao produto
- `quantidade` (int): Quantidade do produto
- `precoUnitario` (double): Preço unitário (já com desconto aplicado, se houver)

---

## ?? Tecnologias Utilizadas

- **Spring Boot 4.0.5**
- **Spring Data JPA**
- **PostgreSQL**
- **JUnit 5** + **Mockito** (testes)
- **Maven**

---

## ?? Exemplo de Fluxo Completo

### 1. Criar um produto
```bash
curl -X POST http://localhost:8080/produtos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Mouse Gamer",
    "preco": 150.00,
    "tipo": "PRODUTO",
    "ativo": true
  }'
```

### 2. Criar um pedido
```bash
curl -X POST http://localhost:8080/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "status": "ABERTO",
    "desconto": 0
  }'
```

### 3. Adicionar item ao pedido
```bash
curl -X POST http://localhost:8080/itens \
  -H "Content-Type: application/json" \
  -d '{
    "pedido": {"id": "uuid-do-pedido"},
    "produto": {"id": "uuid-do-produto"},
    "quantidade": 3,
    "precoUnitario": 150.00
  }'
```

### 4. Aplicar desconto de 10% ao pedido
```bash
curl -X POST http://localhost:8080/pedidos/{id}/desconto \
  -H "Content-Type: application/json" \
  -d '10.0'
```

O preço unitário do item será recalculado: R$ 150,00 ? R$ 135,00

---

## ?? Contato

Desenvolvido por Gabriel Walter
