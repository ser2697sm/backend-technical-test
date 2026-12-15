# backend-technical-test
Technical test built with Spring Boot.

You can follow the user stories as they are completed on the Trello board:
https://trello.com/b/GxXooFFw/backend-technical-test

Once the project is running, you can explore and try the API visually on this page: http://localhost:8080/swagger-ui/index.html

# Stack

- Java 21
- Spring Boot
- Spring Security
- Flyway
- Validation
- JWT
- Maven
- PostgreSQL
- JPA

## Environment variables

Create a `.env` file in the root of the project with the following parameters:

```env
POSTGRES_DB=<your database name>
POSTGRES_USER=<username>
POSTGRES_PASSWORD=<password>

JWT_SECRET=your_secret
JWT_EXPIRATION=86400000
```

You need to generate your own `JWT_SECRET`. This is how to do it:

### Windows
Run the following in PowerShell:

```powershell
$bytes = New-Object byte[] 64
[Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
[Convert]::ToBase64String($bytes)
```

### macOS and Linux
Run the following in the terminal:

```bash
openssl rand -base64 64 | tr -d '\n'
```

Copy the generated value into `JWT_SECRET`.


## Run the project with Docker

```bash
docker compose up --build -d
```