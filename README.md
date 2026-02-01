# Spring Boot Demo

## Requirements

- Java 21+
- Maven 3.9+

## Run

```bash
mvn spring-boot:run
```

Then open:

- `http://localhost:8080/` (should return `OK`)
- `http://localhost:8080/hello?name=World` (should return `Hello, World!`)
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **Actuator**: `http://localhost:8080/actuator/health`, `http://localhost:8080/actuator/info`

## Security and JWT

- **Login**: `POST /api/auth/login` with JSON `{"username":"user","password":"password"}` returns a JWT.
- **Protected endpoints** (e.g. `/api/employees`) require header: `Authorization: Bearer <token>`.
- Public: `/`, `/hello`, Swagger UI, actuator, `/api/auth/login`. Override `jwt.secret` in production (e.g. `JWT_SECRET` env).

## Embedded database (H2)

- **JDBC URL**: `jdbc:h2:mem:demo`
- **H2 console**: `http://localhost:8080/h2-console`
  - **JDBC URL**: `jdbc:h2:mem:demo`
  - **User**: `sa`
  - **Password**: (empty)

## Employee CRUD

See `EMPLOYEE_README.md` for full Employee CRUD API documentation and examples.

## Test

```bash
mvn test
```

