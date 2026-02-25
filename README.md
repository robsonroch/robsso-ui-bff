# robsso-ui-bff

BFF para o front-admin, agregando UI Schema + preferências e fazendo proxy do Authorization Server com padronização de erros, paginação e headers.

## Requisitos

- Java 21
- Docker + Docker Compose
- AWS CLI + Localstack (awslocal)

## Infra local (Mongo, Redis, Localstack)

Suba os serviços de infraestrutura:

1. Na raiz do projeto, execute o compose localizado em [documentacao/docker-compose-infra.yml](documentacao/docker-compose-infra.yml).

2. Crie os secrets no Localstack:

```bash
awslocal secretsmanager create-secret \
  --name robsso/mongo \
  --secret-string '{"uri":"mongodb://localhost:27017","database":"robsso_ui_bff"}'

awslocal secretsmanager create-secret \
  --name robsso/redis \
  --secret-string '{"host":"localhost","port":6379}'
```

## Authorization Server

Execute o Authorization Server localmente (porta 8087) conforme o projeto correspondente.

## BFF

1. Gere os sources do OpenAPI:

```bash
./mvnw clean generate-sources
```

2. Suba o BFF:

```bash
./mvnw spring-boot:run
```

O BFF estará disponível em:

- Base URL: `http://localhost:8080/robsso-ui-bff`
- Swagger UI: `http://localhost:8080/robsso-ui-bff/swagger-ui.html`

## Observabilidade

- Actuator + Prometheus: `/actuator/prometheus`
- Tracing habilitado com amostragem 100%

## UI Schema

O seed inicial do schema fica em [src/main/resources/ui-schema/modules.json](src/main/resources/ui-schema/modules.json) e é carregado automaticamente no MongoDB quando a coleção `ui_schemas` está vazia.

## Notas

- O front **sempre** consome o BFF. Os DataSources do schema apontam para endpoints do próprio BFF.
- Todas as chamadas ao Authorization Server passam por OpenFeign com Resilience4j.
