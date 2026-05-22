# be-demo

`be-demo` is a Spring Boot demo service that wires together three common backend integrations:

- Kafka message production and consumption
- Redis key-value storage
- Elasticsearch product search

The project is useful as a lightweight sandbox for testing local middleware connectivity and basic REST API flows.

## Tech Stack

- Java 17
- Spring Boot 4
- Maven Wrapper (`./mvnw`)
- Kafka
- Redis
- Elasticsearch
- Lombok

## Project Structure

```text
src/main/java/com/example/demo
├── config/       # Elasticsearch client configuration
├── consumer/     # Kafka consumers
├── controller/   # REST endpoints
├── model/        # Request and response models
└── service/      # Integration logic for Kafka, Redis, Elasticsearch
```

## Features

### Kafka

- `POST /send`
- Sends a message to Kafka topic `my-topic`
- Two consumers listen to the same topic with different consumer groups

Request example:

```json
{
  "content": "hello kafka"
}
```

### Redis

- `POST /redis/set`
- `GET /redis/get?key=...`
- Supports simple string key-value write and read

Request example:

```json
{
  "key": "demo:key",
  "value": "hello redis"
}
```

### Elasticsearch

- `GET /products/search`
- Supports optional keyword search and price range filtering
- Queries index `products`

Example:

```bash
curl "http://localhost:8081/products/search?keyword=phone&minPrice=1000&maxPrice=5000"
```

## Local Requirements

Before starting the service, make sure these dependencies are available locally:

- Java 17
- A Kafka broker on `127.0.0.1:9092`
- A Redis server on `127.0.0.1:6379`
- An Elasticsearch node reachable at `https://localhost:9200`

Current application settings live in `src/main/resources/application.properties`. If your local middleware addresses or credentials differ, update that file before running the app.

## Run Locally

Start the application with Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Or run the test suite:

```bash
./mvnw test
```

The app listens on port `8081` by default.

## API Quick Start

Send a Kafka message:

```bash
curl -X POST http://localhost:8081/send \
  -H "Content-Type: application/json" \
  -d '{"content":"hello kafka"}'
```

Write a Redis value:

```bash
curl -X POST http://localhost:8081/redis/set \
  -H "Content-Type: application/json" \
  -d '{"key":"demo:key","value":"hello redis"}'
```

Read a Redis value:

```bash
curl "http://localhost:8081/redis/get?key=demo:key"
```

## Notes

- This repository currently focuses on integration examples rather than production-ready business logic.
- If you want this README to evolve into a fuller onboarding guide, the next useful additions would be sample middleware setup and API response examples.
