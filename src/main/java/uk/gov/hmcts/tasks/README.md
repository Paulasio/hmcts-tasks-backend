# HMCTS Tasks API (Backend)

Spring Boot REST API for managing HMCTS caseworker tasks.

## Features
- Create, retrieve, update, delete tasks
- Validation & error handling
- H2 database + Flyway migrations
- Swagger UI for API documentation

## Prerequisites
- Java 21+
- Maven 3.9+

## Run Locally

```bash
cd backend
mvn clean package -DskipTests
mvn spring-boot:run

Backend will start at:
 http://localhost:8080
 API Documentation

 Swagger UI → http://localhost:8080/swagger-ui.html

 List all tasks
 Invoke-RestMethod http://localhost:8080/api/tasks

 Update task status
 Invoke-RestMethod -Method PATCH http://localhost:8080/api/tasks/{id}/status `
   -Headers @{ "Content-Type" = "application/json" } `
   -Body '{"value":"DONE"}'

 Delete a task
 Invoke-RestMethod -Method DELETE http://localhost:8080/api/tasks/{id}

 Run Tests
 mvn test

 🗄ech Stack

 Java 21

 Spring Boot 3.3.x (Web, Data JPA, Validation)

 H2 Database + Flyway

 Maven

 Swagger (springdoc-openapi)