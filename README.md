
# Spring Boot API (Java) - Modular Template with JWT Auth

## Overview
This project is a minimal Spring Boot application that demonstrates a modular structure similar to an Express + TypeScript project.
Features:
- User registration and login (JWT)
- In-memory user storage (no DB)
- Security filter that validates JWT on protected endpoints
- Modular layout: controllers, service, filter, util, dto, model

## Run
Requirements: Java 11+, Maven
1. Build: `mvn clean package`
2. Run: `mvn spring-boot:run` or `java -jar target/spring-boot-api-1.0.0.jar`
3. Server starts on `http://localhost:8080` (configurable in application.properties)

## Endpoints
- `POST /api/auth/register` : register user -> body: { "username": "...", "password": "..." }
- `POST /api/auth/login` : login -> returns { "token": "..." }
- `GET /api/users/me` : protected, requires header `Authorization: Bearer <token>`

## Notes
- JWT secret is in `src/main/resources/application.properties` as `jwt.secret`. Change for production!
