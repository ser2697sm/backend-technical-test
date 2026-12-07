# backend-technical-test
Prueba tecnica realizada en Spring boot

Dejo por aqui el trello para ver las historias de usuario que se van realizando:
https://trello.com/b/GxXooFFw/backend-technical-test

Una vez el proyecto levantado podemos ver visualmente las consultas mediante esta pagina: http://localhost:8080/swagger-ui/index.html

# Stack

- Java 21
- Spring Boot
- Spring Security
- JWT
- Maven
- PostgreSQL
- JPA

## Variables de entorno

Crea un archivo `.env` en la raiz del proyecto con los siguientes parametros:

```env
POSTGRES_DB=<nombre de tu base de datos>
POSTGRES_USER=<nombre de usuario>
POSTGRES_PASSWORD=<contraseña>

JWT_SECRET=your_secret
JWT_EXPIRATION=86400000
```
## Ejecutar el proyecto con docker

```bash
docker compose up --build -d
```

