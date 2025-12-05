# CortaGasto API

API RESTful desenvolvida em Java com Spring Boot para controle de gastos pessoais. Sistema simples e eficiente para registrar, visualizar e gerenciar despesas.

## 📋 Sobre o Projeto

A **CortaGasto API** foi desenvolvida como projeto acadêmico para a disciplina de Linguagem de Programação 2. A API permite o gerenciamento completo de gastos pessoais, seguindo boas práticas de desenvolvimento de APIs REST.

## 🚀 Tecnologias Utilizadas

- **Java 8**
- **Spring Boot 2.7.18**
- **Spring Web** - Para criação de endpoints REST
- **Spring Validation** - Para validação de dados
- **Springdoc OpenAPI (Swagger)** - Para documentação interativa da API
- **Maven** - Gerenciamento de dependências

## 📦 Estrutura do Projeto

```
src/main/java/com/cortagasto/
├── config/
│   └── OpenApiConfig.java          # Configuração do Swagger/OpenAPI
├── controller/
│   └── GastoController.java        # Endpoints REST da API
├── dto/
│   ├── GastoRequest.java           # DTO para requisições
│   ├── GastoResponse.java          # DTO para respostas
│   └── ErrorResponse.java          # DTO para erros
├── exception/
│   ├── GlobalExceptionHandler.java # Tratamento centralizado de exceções
│   └── ResourceNotFoundException.java # Exceção customizada
├── model/
│   └── Gasto.java                  # Entidade de domínio
├── repository/
│   └── GastoRepository.java        # Camada de acesso a dados (em memória)
├── service/
│   └── GastoService.java           # Camada de lógica de negócio
└── CortaGastoApplication.java      # Classe principal
```

## 🎯 Funcionalidades

A API oferece as seguintes funcionalidades:

### ✅ Funcionalidades Implementadas

1. **Registrar novo gasto** - Criar um novo registro de gasto com descrição, valor, data e categoria
2. **Listar todos os gastos** - Retornar todos os gastos registrados
3. **Buscar gasto por ID** - Obter um gasto específico pelo seu identificador
4. **Atualizar gasto** - Modificar informações de um gasto existente
5. **Remover gasto** - Deletar um gasto do sistema
6. **Filtrar por categoria** - Listar gastos de uma categoria específica
7. **Filtrar por mês** - Listar gastos de um mês e ano específicos
8. **Total do mês atual** - Calcular o valor total gasto no mês atual

## 🔧 Como Executar

### Pré-requisitos

- Java 8 ou superior
- Maven 3.6 ou superior

### Passos para Execução

1. Clone o repositório ou navegue até o diretório do projeto:
```bash
cd Passo2projeto
```

2. Compile o projeto:
```bash
mvn clean install
```

3. Execute a aplicação:
```bash
mvn spring-boot:run
```

4. A API estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

### Swagger UI

Após iniciar a aplicação, acesse a documentação interativa da API:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

### Endpoints Disponíveis

#### 1. Criar Gasto
```
POST /api/gastos
Content-Type: application/json

{
  "descricao": "Compra no supermercado",
  "valor": 150.50,
  "data": "2024-01-15",
  "categoria": "Alimentação"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "descricao": "Compra no supermercado",
  "valor": 150.50,
  "data": "2024-01-15",
  "categoria": "Alimentação"
}
```

#### 2. Listar Todos os Gastos
```
GET /api/gastos
```

#### 3. Buscar Gasto por ID
```
GET /api/gastos/{id}
```

#### 4. Atualizar Gasto
```
PUT /api/gastos/{id}
Content-Type: application/json

{
  "descricao": "Compra no supermercado atualizada",
  "valor": 180.00,
  "data": "2024-01-15",
  "categoria": "Alimentação"
}
```

#### 5. Remover Gasto
```
DELETE /api/gastos/{id}
```

#### 6. Filtrar por Categoria
```
GET /api/gastos/categoria/{categoria}
```

#### 7. Filtrar por Mês
```
GET /api/gastos/mes?ano=2024&mes=1
```

#### 8. Total do Mês Atual
```
GET /api/gastos/total-mes-atual
```

**Resposta:**
```json
{
  "total": 1250.75
}
```

## 🛡️ Tratamento de Erros

A API possui tratamento centralizado de exceções que retorna respostas padronizadas:

### Exemplo de Erro de Validação (400 Bad Request)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Erro de validação",
  "message": "Dados inválidos fornecidos",
  "path": "/api/gastos",
  "details": [
    "A descrição é obrigatória",
    "O valor deve ser positivo"
  ]
}
```

### Exemplo de Recurso Não Encontrado (404 Not Found)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Recurso não encontrado",
  "message": "Gasto com ID 999 não encontrado",
  "path": "/api/gastos/999"
}
```

## 📝 Validações

Os seguintes campos são validados:

- **descricao**: Obrigatório, não pode estar vazio
- **valor**: Obrigatório, deve ser um número positivo
- **data**: Obrigatório, deve ser uma data válida
- **categoria**: Opcional, se não fornecida, será definida como "Outros"

## 🏗️ Arquitetura

A API segue uma arquitetura em camadas:

1. **Controller** - Recebe requisições HTTP e retorna respostas
2. **Service** - Contém a lógica de negócio
3. **Repository** - Gerencia o acesso aos dados (atualmente em memória)
4. **Model** - Representa a entidade de domínio
5. **DTO** - Objetos de transferência de dados para requisições e respostas

## 📌 Observações

- O repositório atual utiliza armazenamento em memória (HashMap), então os dados são perdidos ao reiniciar a aplicação
- Para produção, seria recomendado integrar com um banco de dados (PostgreSQL, MySQL, etc.)
- A API está configurada para rodar na porta 8080 por padrão

## 👥 Desenvolvido por

- **Lucas de Medeiros Galvão Pereira** - 20240045381

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos.

---

**Disciplina:** Linguagem de Programação 2  
**Professor:** João Anísio Marinho da Nóbrega

