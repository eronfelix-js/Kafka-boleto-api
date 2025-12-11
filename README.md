# 🎫 Kafka Boleto API

Um sistema de processamento de boletos em tempo real utilizando **Apache Kafka** para mensageria assíncrona e **Apache Avro** para serialização de dados.

## 📋 Visão Geral

Este projeto é composto por dois microserviços que trabalham juntos em uma arquitetura baseada em eventos:

1. **Api-Boleto** - API REST para criação e busca de boletos
2. **Validate-Boleto** - Microserviço consumidor que valida boletos em tempo real

### Fluxo Principal
```
Cliente HTTP 
    ↓
Api-Boleto (Produtor)
    ↓
Apache Kafka (Broker)
    ↓
Validate-Boleto (Consumidor)
    ↓
PostgreSQL (Persistência)
```

---

## 🏗️ Arquitetura

### Tecnologias Utilizadas

| Tecnologia | Versão | Propósito |
|-----------|--------|----------|
| Java | 17 | Linguagem principal |
| Spring Boot | 3.4.12 | Framework web e injeção de dependência |
| Apache Kafka | 7.4.0 | Plataforma de mensageria |
| Apache Avro | 1.11.3 | Serialização de dados |
| PostgreSQL | - | Banco de dados relacional |
| Lombok | - | Geração de código boilerplate |
| Docker | - | Containerização |
| Docker Compose | - | Orquestração de containers |

---

## 📁 Estrutura do Projeto

```
kafka-boleto-api/
├── Api-Boleto/                    # Microserviço produtor
│   ├── src/main/java/
│   │   └── com/devFelix/Api/Boleto/
│   │       ├── Controller/         # Endpoints REST
│   │       ├── Service/            # Lógica de negócio
│   │       ├── Entity/             # Entidades JPA
│   │       ├── Dto/                # Data Transfer Objects
│   │       ├── Repository/         # Acesso a dados
│   │       ├── Enum/               # Enumerações
│   │       └── Exception/          # Exceções personalizadas
│   ├── src/main/avro/
│   │   └── boleto.avsc             # Schema Avro
│   ├── src/main/resources/
│   │   └── application.yaml        # Configurações
│   └── pom.xml
│
├── validate-boleto/               # Microserviço consumidor
│   ├── src/main/java/
│   │   └── dev/felix/validate_boleto/
│   │       ├── Service/            # Lógica de validação
│   │       ├── Entity/             # Entidades JPA
│   │       ├── Repository/         # Acesso a dados
│   │       └── Enum/               # Enumerações
│   ├── src/main/avro/
│   │   └── boleto.avsc             # Schema Avro
│   ├── src/main/resources/
│   │   └── application.yaml        # Configurações
│   └── pom.xml
│
├── docker-compose.yml             # Orquestração de containers
└── README.md                       # Este arquivo

```

---

## 🚀 Como Começar

### Pré-requisitos

- **Java 17+** instalado
- **Maven** instalado
- **Docker** e **Docker Compose** instalados
- **Git** para clonar o repositório

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/eronfelix-js/Kafka-boleto-api.git
cd kafka-boleto-api
```

### 2️⃣ Iniciar os Serviços com Docker Compose

```bash
docker-compose up -d
```

Isso iniciará:
- **Zookeeper** na porta 2181
- **Kafka Broker** na porta 19092
- **Schema Registry** na porta 8081
- **Control Center** (Kafka UI)

### 3️⃣ Compilar os Microserviços

```bash
# Api-Boleto
cd Api-Boleto
mvn clean install
mvn spring-boot:run

# Em outro terminal
cd validate-boleto
mvn clean install
mvn spring-boot:run
```

---

## 🔌 Endpoints da API

### Criar Boleto
```http
POST /api/v1/boleto
Content-Type: application/json

{
  "codigoBarras": "12345.67890 12345.678901 12345.678901 1 12345678901234"
}
```

**Resposta (201 Created):**
```json
{
  "id": "uuid",
  "codigoBarras": "12345.67890 12345.678901 12345.678901 1 12345678901234",
  "status": "PENDENTE",
  "dataCriacao": "2024-12-11T10:30:00Z"
}
```

### Buscar Boleto por Código de Barras
```http
GET /api/v1/boleto/buscar/{codigoBarras}
```

**Resposta (200 OK):**
```json
{
  "id": "uuid",
  "codigoBarras": "12345678901234567890123456789",
  "status": "VALIDADO",
  "dataCriacao": "2024-12-11T10:30:00Z"
}
```

---

## 📡 Fluxo de Dados com Kafka

### Schema Avro (boleto.avsc)

```json
{
  "type": "record",
  "name": "Boleto",
  "namespace": "br.com.rocha.avro",
  "fields": [
    {"name": "id", "type": "string"},
    {"name": "codigoBarras", "type": "string"},
    {"name": "status", "type": "string"},
    {"name": "dataCriacao", "type": "long"}
  ]
}
```

### Tópicos Kafka

| Tópico | Produtor | Consumidor | Descrição |
|--------|----------|-----------|-----------|
| `boleto-criado` | Api-Boleto | Validate-Boleto | Eventos de boletos criados |
| `boleto-validado` | Validate-Boleto | (histórico) | Eventos de boletos validados |

---

## 🔧 Configurações

### Api-Boleto (application.yaml)

```yaml
spring:
  kafka:
    bootstrap-servers: kafka-broker-1:9092
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: io.confluent.kafka.serializers.KafkaAvroSerializer
    properties:
      schema.registry.url: http://schema-registry:8081

  datasource:
    url: jdbc:postgresql://localhost:5432/boleto_db
    username: postgres
    password: password
    driver-class-name: org.postgresql.Driver

  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
```

### Validate-Boleto (application.yaml)

```yaml
spring:
  kafka:
    bootstrap-servers: kafka-broker-1:9092
    consumer:
      group-id: validate-boleto-group
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: io.confluent.kafka.serializers.KafkaAvroDeserializer
    properties:
      schema.registry.url: http://schema-registry:8081
```

---

## 📊 Monitoramento

### Kafka Control Center
Acesse: `http://localhost:9021`

Você pode visualizar:
- Tópicos criados
- Partições
- Consumer groups
- Lag de consumo
- Mensagens em tempo real

### Verificar Tópicos via CLI

```bash
# Listar tópicos
docker exec kafka-broker-1 kafka-topics --list --bootstrap-server localhost:9092

# Descrever tópico
docker exec kafka-broker-1 kafka-topics --describe --topic boleto-criado --bootstrap-server localhost:9092

# Consumir mensagens
docker exec kafka-broker-1 kafka-console-consumer --topic boleto-criado --bootstrap-server localhost:9092 --from-beginning
```

---

## 🧪 Testando a Aplicação

### Teste Manual com cURL

```bash
# Criar boleto
curl -X POST http://localhost:8080/api/v1/boleto \
  -H "Content-Type: application/json" \
  -d '{"codigoBarras":"12345.67890 12345.678901 12345.678901 1 12345678901234"}'

# Buscar boleto
curl http://localhost:8080/api/v1/boleto/buscar/12345678901234567890123456789
```

---

## 🐛 Troubleshooting

### Kafka não conecta
```bash
# Verificar se os containers estão rodando
docker ps

# Ver logs do Kafka
docker logs kafka-broker-1
```

### Schema Registry não responde
```bash
# Reiniciar o container
docker restart schema-registry
```

### Erro ao compilar Maven
```bash
# Limpar cache
mvn clean

# Redownload de dependências
mvn dependency:resolve
```

---

## 📈 Próximas Melhorias

- [ ] Implementar retry policy para mensagens falhas
- [ ] Adicionar Dead Letter Topic (DLT)
- [ ] Adicionar autenticação JWT
- [ ] Implementar circuit breaker com Resilience4j
- [ ] Adicionar testes de integração
- [ ] Deploy em Kubernetes

---

## 👨‍💻 Desenvolvedor

**Eron Felix**

GitHub: [@eronfelix-js](https://github.com/eronfelix-js)

---

## 📝 Licença

Este projeto está sob licença MIT.

---

## 🤝 Contribuindo

Contribuições são bem-vindas! Por favor:

1. Faça um Fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)
4. Push para a branch (`git push origin feature/NovaFeature`)
5. Abra um Pull Request

---

## 📞 Suporte

Para dúvidas ou problemas, abra uma **Issue** no repositório.

