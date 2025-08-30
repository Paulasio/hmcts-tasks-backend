Backend README.md (hmcts_task/backend/README.md)
# HMCTS Tasks API (Backend)

Spring Boot REST API for managing caseworker tasks.

GitHub Repository: (https://github.com/Paulasio/hmcts-tasks-backend)

---

## Features
- Create, read, update, delete tasks
- Status tracking
- H2 database with Flyway migrations
- Swagger/OpenAPI docs

---

## Requirements
- Java 21 (Microsoft OpenJDK)
- Maven 3.9+
- PowerShell / IntelliJ IDEA Community Edition

---

## Running Locally

```powershell
cd backend
mvn spring-boot:run


App runs at: http://localhost:8080

Swagger docs: http://localhost:8080/swagger-ui/index.html

Example Endpoints
Create Task
Invoke-RestMethod -Method POST http://localhost:8080/api/tasks `
  -Headers @{ "Content-Type" = "application/json" } `
  -Body '{"title":"Check bundle","description":"Case #123","dueDateTime":"2025-09-01T15:30"}'

List All
Invoke-RestMethod http://localhost:8080/api/tasks