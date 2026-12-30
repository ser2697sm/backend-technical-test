# backend-technical-test
Technical test built with Spring Boot.

You can follow the user stories as they are completed on the Trello board:
https://trello.com/b/GxXooFFw/backend-technical-test

Once the project is running, you can explore and try the API visually on this page: http://localhost:8080/swagger-ui/index.html

## Stack

- Java 21
- Spring Boot
- Spring Security
- Flyway
- Validation
- Maven
- PostgreSQL
- JPA

## Environment variables

Create a `.env` file in the root of the project with the following parameters:

```env
POSTGRES_DB=<your database name>
POSTGRES_USER=<username>
POSTGRES_PASSWORD=<password>
```

## Run the project

Requirements: Docker. You also need Java 21 for option 2.

First, create your `.env` file:

```bash
cp .env.example .env
```

### Option 1: Run everything with Docker

Starts the API and PostgreSQL:

```bash
docker compose up --build -d
```

### Option 2: Run the API locally

PostgreSQL starts automatically, but Docker must be running:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

> Do not use both options at the same time: both need port 8080.

### Stop the project

```bash
docker compose down
```

Add `-v` to also delete the database data.

## Design decisions
- If a payment is higher than the remaining amount, it is rejected with a 400 error.
- If a student changes courses and the amount they have paid exceeds the cost of the course, the difference is refunded.The API returns it in `refundAmount`, but the refund is made outside the application.