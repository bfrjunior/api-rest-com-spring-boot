# API REST com Spring Boot do Zero à AWS com Terraform e GitHub Actions

Uma API REST completa desenvolvida com Spring Boot 3, Spring Security, DynamoDB e deploy automatizado na AWS usando Terraform e GitHub Actions.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.3**
- **Spring Security** (Autenticação JWT)
- **DynamoDB** (Banco de dados NoSQL)
- **Docker** (Containerização)
- **Terraform CDK** (Infraestrutura como código)
- **AWS ECS Fargate** (Deploy em produção)
- **GitHub Actions** (CI/CD)
- **Maven** (Gerenciamento de dependências)

## 📋 Funcionalidades

### Autenticação e Autorização
- ✅ Cadastro de usuários
- ✅ Login com JWT
- ✅ Proteção de rotas com Spring Security
- ✅ Criptografia de senhas com BCrypt

### Gerenciamento de Usuários
- ✅ Criar usuário
- ✅ Buscar usuário por ID
- ✅ Atualizar dados do usuário
- ✅ Deletar usuário
- ✅ Validação de email único

### Infraestrutura
- ✅ DynamoDB local para desenvolvimento
- ✅ DynamoDB na AWS para produção
- ✅ Containerização com Docker
- ✅ Deploy automatizado no ECS Fargate

## 🏗️ Arquitetura

```
├── src/main/java/com/fernandorocha/apirestdozero/
│   ├── config/           # Configurações (Security, DynamoDB, JWT)
│   ├── controller/       # Controllers REST
│   ├── domain/          # Entidades de domínio
│   ├── repository/      # Repositórios (DynamoDB, InMemory)
│   ├── service/         # Serviços de negócio
│   └── exceptions/      # Tratamento de exceções
├── src/test/            # Testes unitários
├── terraform/           # Infraestrutura como código
├── .github/workflows/   # CI/CD com GitHub Actions
└── docker/              # Configurações Docker
```

## 🛠️ Configuração do Ambiente

### Pré-requisitos
- Java 21
- Maven 3.8+
- Docker
- AWS CLI
- Terraform
- Node.js (para Terraform CDK)

### Desenvolvimento Local

1. **Clone o repositório**
```bash
git clone https://github.com/seu-usuario/apirestdozero.git
cd apirestdozero
```

2. **Configure o DynamoDB Local**
```bash
# Baixar e executar DynamoDB Local
docker run -p 8000:8000 amazon/dynamodb-local
```

3. **Execute a aplicação**
```bash
mvn spring-boot:run
```

4. **Criar tabela no DynamoDB Local**
```bash
aws dynamodb create-table \
  --table-name dev-users \
  --attribute-definitions AttributeName=id,AttributeType=S AttributeName=email,AttributeType=S \
  --key-schema AttributeName=id,KeyType=HASH \
  --global-secondary-indexes IndexName=email_index,KeySchema=[{AttributeName=email,KeyType=HASH}],Projection={ProjectionType=ALL},ProvisionedThroughput={ReadCapacityUnits=5,WriteCapacityUnits=5} \
  --provisioned-throughput ReadCapacityUnits=5,WriteCapacityUnits=5 \
  --endpoint-url http://localhost:8000
```

## 📡 Endpoints da API

### Autenticação
```http
POST /auth/login
Content-Type: application/json

{
  "username": "user@example.com",
  "password": "123456"
}
```

### Usuários
```http
# Criar usuário
POST /users
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@example.com",
  "password": "123456"
}

# Buscar usuário
GET /users/{id}
Authorization: Bearer {jwt-token}

# Atualizar usuário
PUT /users/{id}
Authorization: Bearer {jwt-token}
Content-Type: application/json

{
  "name": "João Santos",
  "email": "joao.santos@example.com"
}

# Deletar usuário
DELETE /users/{id}
Authorization: Bearer {jwt-token}
```

## 🧪 Testes

Execute os testes unitários:
```bash
mvn test
```

Cobertura de testes:
```bash
mvn jacoco:report
```

## 🐳 Docker

### Build da imagem
```bash
docker build -t apirestdozero .
```

### Executar container
```bash
docker run -p 8080:8080 apirestdozero
```

## ☁️ Deploy na AWS

### Infraestrutura com Terraform CDK

1. **Instalar dependências**
```bash
cd terraform
npm install
```

2. **Deploy da infraestrutura**
```bash
cdk deploy
```

### Recursos criados na AWS:
- **ECS Cluster** com Fargate
- **Application Load Balancer**
- **DynamoDB Table**
- **VPC** com subnets públicas e privadas
- **Security Groups**
- **IAM Roles** e políticas
- **ECR Repository**

## 🔄 CI/CD com GitHub Actions

O pipeline automatizado inclui:

1. **Build e Testes**
   - Compilação do código
   - Execução dos testes unitários
   - Análise de cobertura

2. **Build da Imagem Docker**
   - Build da imagem
   - Push para Amazon ECR

3. **Deploy**
   - Atualização do serviço ECS
   - Rolling deployment sem downtime

### Configuração das Secrets no GitHub:
```
AWS_ACCESS_KEY_ID
AWS_SECRET_ACCESS_KEY
AWS_REGION
ECR_REPOSITORY
ECS_CLUSTER
ECS_SERVICE
```

## 📊 Monitoramento

- **CloudWatch Logs** para logs da aplicação
- **CloudWatch Metrics** para métricas do ECS
- **Application Load Balancer** health checks

## 🔧 Configurações

### application.properties
```properties
spring.application.name=apirestdozero
dynamodb.local=true
dynamodb.table=dev-users
jwt.secret=${JWT_SECRET:your-secret-key}
jwt.expiration=86400000
```

### Variáveis de Ambiente (Produção)
```bash
DYNAMODB_LOCAL=false
DYNAMODB_TABLE=prod-users
JWT_SECRET=your-production-secret
AWS_REGION=us-east-1
```

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)




## 🎯 Próximos Passos

- [ ] Implementar cache com Redis
- [ ] Adicionar documentação com Swagger/OpenAPI
- [ ] Implementar rate limiting
- [ ] Adicionar métricas customizadas
- [ ] Implementar notificações por email
- [ ] Adicionar testes de integração
- [ ] Implementar versionamento da API

---
