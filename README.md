# Lawyer Case Management System

A Spring Boot starter project for managing lawyers, clients, legal cases, and court sessions.

## Tech stack

- Java 17
- Spring Boot 4.0.5
- Spring MVC + Thymeleaf
- Spring Data JPA
- Spring Security
- H2 database
- Spring Mail

## Features included

- Secure login page
- Dashboard with case overview
- Case listing, case details, and case creation form
- JPA entities for lawyers, clients, cases, and sessions
- Seed data for quick demo use
- Notification service scaffold for upcoming sessions
- Global exception handling

## Default login

- Username: `user`
- Password: `password`

## Run

If Maven is installed on your machine:

```bash
mvn spring-boot:run
```

Then open `http://localhost:8080`.

## Notes

- The project uses an in-memory H2 database by default.
- The H2 console is available at `http://localhost:8080/h2-console`.
- Email notifications are disabled by default until real SMTP credentials are configured.
