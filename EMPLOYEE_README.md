# Employee CRUD

## Overview

This module provides a simple Employee CRUD API backed by an embedded H2 database.

## Endpoints

Base path: `/api/employees`

- **GET** `/api/employees`: list employees
- **GET** `/api/employees/{id}`: get employee by id (404 if missing)
- **POST** `/api/employees`: create employee (returns 201)
- **PUT** `/api/employees/{id}`: update employee
- **DELETE** `/api/employees/{id}`: delete employee (returns 204, 404 if missing)

## Default data (startup seed)

- Ada Lovelace (`ada@example.com`)
- Grace Hopper (`grace@example.com`)
- Linus Torvalds (`linus@example.com`)

## Authentication (JWT)

All Employee endpoints require a JWT. Get a token: `POST /api/auth/login` with `{"username":"user","password":"password"}`. Send it as `Authorization: Bearer <token>` on each request.

## Testing with Swagger UI

Open `http://localhost:8080/swagger-ui.html`. Use **Authorize** with value `Bearer <your-token>` (get the token from `/api/auth/login` first) to call Employee CRUD.

## Example requests (PowerShell)

```powershell
# 1. Get token
$login = Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/login -ContentType "application/json" -Body '{"username":"user","password":"password"}'
$token = $login.token

# 2. Call API with Bearer token
$headers = @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/employees -Headers $headers -ContentType "application/json" -Body '{"firstName":"Ada","lastName":"Lovelace","email":"ada@example.com"}'
Invoke-RestMethod -Method Get -Uri http://localhost:8080/api/employees -Headers $headers
```

## H2 Console

- `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:demo`
- User: `sa`
- Password: (empty)
