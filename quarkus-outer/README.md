# Quarkus Starter (Java 17, MySQL, Kafka, Lombok)

## Requirements
- Java 17
- Maven 3.9+
- Docker & Docker Compose
- IntelliJ IDEA (import as Maven project)

## Quickstart

```bash
# 1) Start infra (MySQL, Kafka, Zookeeper)
docker compose -f docker/docker-compose.yml up -d

# 2) Build & run
mvn quarkus:dev

# 3) Test
curl http://localhost:8080/hello
```

## Database
- JDBC URL: `jdbc:mysql://localhost:3306/testing?createDatabaseIfNotExist=true`
- user: `root`
- password: *(empty)*

## Notes
- Jackson `ObjectMapper` is provided via CDI (`ObjectMapperProducer`).
- Lombok is included; enable Lombok plugin in IntelliJ and "Enable annotation processing".
- Kafka client library (`org.apache.kafka:kafka-clients`) is on the classpath so you can produce/consume programmatically.
