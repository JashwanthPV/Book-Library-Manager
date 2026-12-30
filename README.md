# Leaf & Spine — Book Library Manager

Day 03 of building and shipping one project every day. A small library manager demonstrating React, Spring Boot microservices, and service-to-service communication.

## Stack

- React + Vite
- Java 17+ + Spring Boot 3
- `book-service` for book CRUD and search
- `borrow-service` for borrowing and returning books
- H2 file databases

## Run locally

Open three terminals from the `book-library-manager` folder.

### Book service

```bash
.\mvnw.cmd -f book-service\pom.xml spring-boot:run
```

Runs on `http://localhost:8084` and seeds three books.

### Borrow service

```bash
.\mvnw.cmd -f borrow-service\pom.xml spring-boot:run
```

Runs on `http://localhost:8085`. It calls `book-service` before changing availability.

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5175`.

## API endpoints

Book service: `GET /api/books?search=`, `GET /api/books/{id}`, `POST /api/books`, `PUT /api/books/{id}`, `DELETE /api/books/{id}`

Borrow service: `GET /api/borrows`, `POST /api/borrows`, `PUT /api/borrows/{id}/return`

## Next steps

- Add member authentication
- Add due dates and overdue reminders
- Add an API gateway
- Move H2 to PostgreSQL with Docker Compose
