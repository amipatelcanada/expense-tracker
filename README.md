# Expense Tracker

Track spending per user, with totals per category and budget alerts.

## Tech
Java 25, Spring Boot (Web, Data JPA, Security, Validation, Cache, Actuator),
PostgreSQL, Flyway, JUnit 5 + Mockito, Docker Compose, GitHub Actions

## Features
- Login with roles (USER, ADMIN)
- Each user sees and deletes only their own expenses
- Totals per category (SQL GROUP BY), cached
- Budget alert event for expenses over $500
- Database changes with Flyway migrations
- Unit tests with JUnit 5 and Mockito
- Runs fully in Docker; CI builds and tests every push

## Run
docker compose up --build  ->  http://localhost:8080  (login: asha / pass123)

## API
POST   /api/expenses          add an expense
GET    /api/expenses          my expenses, newest first
GET    /api/expenses/totals   my totals per category
DELETE /api/expenses/{id}     delete my expense
GET    /api/admin/expenses    all expenses (ADMIN only)
