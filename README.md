# Library Management API

A production-ready Spring Boot application for managing a library: books, authors, genres, students, loans/returns, users, JWT authentication, and role-based access control (RBAC) backed by MySQL.

## Features

- CRUD for authors, books, genres, students
- Borrow/return flow with loan tracking and status (BORROWED, RETURNED, LATE)
- User and role management (RBAC)
- JWT-based stateless authentication
- Input validation and password hashing (BCrypt)
- JPA/Hibernate persistence with MySQL

## Tech Stack

- Java 21, Spring Boot 3
- Spring Web, Spring Data JPA, Spring Security
- JJWT (io.jsonwebtoken)
- MySQL, HikariCP
- Lombok

## Prerequisites

- Java 21
- Maven 3.9+
- MySQL 8+

## Configuration

Create a MySQL database and configure credentials:

- Database: `biblio_db` (or any name)
- User/password: update in `src/main/resources/application.properties`

Required properties:

- `spring.datasource.url=jdbc:mysql://localhost:3306/biblio_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
- `spring.datasource.username=<your-username>`
- `spring.datasource.password=<your-password>`
- `security.jwt.secret=<at-least-32-characters-secret>`
- `security.jwt.expiration=3600000`

The JWT secret must be at least 32 characters for HS256.

## Run

- Dev: `./mvnw spring-boot:run`
- Build: `./mvnw clean package`

The API runs on `http://localhost:8080`.

## Authentication

- Issue tokens via the auth endpoints under `/api/auth/**` (e.g., `/api/auth/register`, `/api/auth/login`).
- Send `Authorization: Bearer <token>` on protected endpoints.

Example login request:

```
POST /api/auth/login
Content-Type: application/json

{ "username": "admin", "password": "admin" }
```

Response returns a JWT to use in the Authorization header.

## RBAC

Roles (e.g., `ROLE_ADMIN`, `ROLE_USER`) determine access. Security is configured stateless with JWT. Method security is enabled; use `@PreAuthorize` on controllers/services for fine-grained rules.

## REST Endpoints (core)

- Authors: `GET/POST /api/authors`, `GET/PUT/DELETE /api/authors/{id}`
- Books: `GET/POST /api/books`, `GET/PUT/DELETE /api/books/{id}`
- Genres: `GET/POST /api/genres`, `GET/PUT/DELETE /api/genres/{id}`
- Students: `GET/POST /api/students`, `GET/PUT/DELETE /api/students/{id}`
- Loans: `GET/POST /api/loans`, `GET/PUT /api/loans/{id}`, domain-specific actions for borrow/return

Some read-only GET endpoints are publicly accessible; others require authentication.

## Data Model (high level)

- Author (name, bio, books)
- Genre (name, books)
- Book (title, isbn, publishedAt, authors, genre, loans)
- Student (firstName, lastName, email)
- Loan (book, student, borrowedAt, dueAt, returnedAt, status)
- User (username, email, password, roles)
- Role (name)

## Data Structures Usage

- Lists: ordered collections for loans and other aggregations
- Sets: unique authors per book, roles per user
- Maps: mapping lookups in services and DTO assembly
- Queues: workflow tasks and notifications (extensible)
- Arrays and Strings: DTO payloads, token/claim handling, and utilities

## Database Migrations

Schema is managed by JPA `ddl-auto=update` in development. For production, use a migration tool (e.g., Flyway/Liquibase).

## Testing

- Run tests: `./mvnw test`

## Health and Troubleshooting

- Ensure MySQL is running and reachable
- Use a 32+ char `security.jwt.secret`
- Check logs at startup for entity scanning and repository registration

## License

MIT (or your preferred license)
