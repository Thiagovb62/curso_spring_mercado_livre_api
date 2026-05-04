# 🚀 Curso Spring - Mercado Livre API

## Propósito

Este é um **projeto de treinamento** oferecido pela **Nerds** para desenvolver habilidades com **Spring Boot** e **Java**. O objetivo é construir uma API RESTful funcional que simula um sistema de e-commerce com gerenciamento de produtos, usuários, carrinhos e pedidos.

## 📋 Sobre o Projeto

Durante este curso, você aprenderá:
- Desenvolvimento de APIs RESTful com Spring Boot
- Integração com banco de dados PostgreSQL
- Versionamento de banco com Flyway
- Documentação automática com Swagger/OpenAPI
- Relacionamentos JPA (OneToOne, OneToMany, ManyToOne)
- DTOs e mapeamento de entidades
- Tratamento de erros e exceções
- Boas práticas de desenvolvimento

## 🔗 Links Importantes

- **Repository**: [Thiagovb62/curso_spring_mercado_livre_api](https://github.com/Thiagovb62/curso_spring_mercado_livre_api)
- **Branch**: `aula-1` (código completo da aula)
- **Swagger API**: [http://localhost:8083/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## 🛠️ Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway** (versionamento de BD)
- **Lombok**
- **SpringDoc OpenAPI** (documentação Swagger)

## 📁 Estrutura do Projeto

```
curso_spring_api/
├── src/
│   ├── main/
│   │   ├── java/org/thiagovb62/curso_spring_api/
│   │   │   ├── controller/           # Endpoints REST
│   │   │   ├── entities/             # Entidades JPA
│   │   │   ├── dto/                  # Objetos de Transferência de Dados
│   │   │   ├── repository/           # Acesso a dados
│   │   │   ├── services/             # Lógica de negócio
│   │   │   └── CursoSpringApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/         # Scripts SQL do Flyway
│   └── test/
└── pom.xml
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.8+
- PostgreSQL (ou ter credenciais de acesso remoto configuradas)

### Passos

1. **Clone o repositório**
   ```bash
   git clone https://github.com/Thiagovb62/curso_spring_mercado_livre_api.git
   cd curso_spring_api
   git checkout aula-1
   ```

2. **Configure as variáveis de ambiente** (opcional, já há defaults em `application.properties`)
   ```powershell
   $env:DB_URL="sua_url_db"
   $env:DB_USERNAME="seu_usuario"
   $env:DB_PASSWORD="sua_senha"
   ```

3. **Instale as dependências e rode a aplicação**
   ```bash
   .\mvnw.cmd clean install
   .\mvnw.cmd spring-boot:run
   ```

4. **Acesse a API**
   - Swagger UI: [http://localhost:8083/swagger-ui/index.html](http://localhost:8083/swagger-ui/index.html)

## 📚 Endpoints Principais

### Produtos
- `GET /produtos/all` - Listar todos os produtos
- `GET /produtos/{id}` - Buscar produto por ID
- `POST /produtos/create` - Criar novo produto
- `DELETE /produtos/{id}` - Deletar produto

### Usuários
- `GET /users/all` - Listar todos os usuários
- `POST /users/create` - Criar novo usuário

## 🗄️ Banco de Dados

As migrations do Flyway são executadas automaticamente ao iniciar a aplicação:
- `V1__create_initial_entities.sql` - Cria tabelas principais
- `V2__seed_produtos.sql` - Popula dados iniciais

## 📖 Documentação

A documentação completa da API está disponível via Swagger UI quando a aplicação está em execução. Navegue até:
```
http://localhost:8080/swagger-ui/index.html
```

## 🎓 Próximos Passos

Explore os endpoints no Swagger, teste as operações CRUD e estude o código-fonte para compreender os padrões utilizados.

## 📝 Notas

- O projeto usa PostgreSQL remoto (Neon DB)
- As credenciais estão em `application.properties` (use variáveis de ambiente em produção)
- DTOs são usados para evitar exposição dirета das entidades
- A validação de erros aparece no Swagger com schema `ErrorResponse`

---

Desenvolvido durante o **Curso Spring** da **Nerds**. Happy coding! 🚀

