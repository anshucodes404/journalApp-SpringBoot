# JournalApp

> A simple, secure personal journaling Spring Boot application with MongoDB and Redis support.

## Features

- Create, read, update, and delete journal entries
- User management and authentication
- Cached data via Redis for faster reads
- Weather lookup integration

## Tech Stack

- Java 21
- Spring Boot 3.x
- MongoDB (data storage)
- Redis (optional caching)
- Maven (build)

## Prerequisites

- Java 21 installed
- Maven or use the bundled wrapper `./mvnw`
- MongoDB instance (Atlas or local)
- Redis instance (optional, for caching)

## Quick Start

1. Clone the repository

```bash
git clone <your-repo-url>
cd journalApp
```

2. Configure the application

Edit `src/main/resources/application.yml` or set environment variables for MongoDB and Redis. Example minimal settings:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://username:password@localhost:27017/journaldb
  redis:
    host: localhost
    port: 6379
```

3. Run the app (development)

```bash
./mvnw spring-boot:run
```

4. Build and run the jar (production-like)

```bash
./mvnw package -DskipTests
java -jar target/*.jar
```

## Tests

Run unit and integration tests with:

```bash
./mvnw test
```

## Configuration

- `src/main/resources/application.yml` — main configuration
- `src/main/resources/application.properties` — alternate properties

Environment variables take precedence. Keep secrets out of the repo.

## Troubleshooting

- If the application fails to start, check that MongoDB credentials and network access are correct.
- If Redis caching is enabled but unavailable, the app can fall back to direct DB reads; check `spring.redis` settings.

## Contributing

Contributions are welcome. Fork the repo, create a branch for your change, add tests if applicable, and open a pull request.

Suggested workflow:

```bash
git checkout -b feature/your-feature
# implement
./mvnw test
git push
```

## License

This project is provided under the MIT License. See `LICENSE` for details (create one if needed).

## Contact

Maintainer — codes404 (local workspace)
