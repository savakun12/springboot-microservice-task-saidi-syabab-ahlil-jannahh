# Book Management Microservice

> A comprehensive RESTful backend microservice for managing book records, demonstrating core CRUD operations, database persistence, and partial update (PATCH) implementation.

**Author:** Saidi Syabab Ahlil Jannah  
**Assessment:** Junior Java Developer Technical Assessment

---

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Project Structure](#project-structure)
- [Database Schema](#database-schema)
- [API Endpoints](#api-endpoints)
- [API Testing](#api-testing)
- [Error Handling](#error-handling)
- [Building & Deployment](#building--deployment)

---

## Overview

This microservice provides a complete REST API for managing a book library. It implements all standard CRUD operations with full database persistence using JPA/Hibernate on PostgreSQL.

**Key Features:**
- ✅ Complete CRUD Operations (Create, Read, Update, Delete)
- ✅ Partial Updates (PATCH support)
- ✅ RESTful API design
- ✅ JPA/Hibernate ORM integration
- ✅ Exception handling & validation
- ✅ Maven build configuration

## Tech Stack

| Component | Version |
|-----------|---------|
| **Java** | 25 (LTS) |
| **Spring Boot** | 3.5.10 |
| **Framework** | Spring Web, Spring Data JPA |
| **Database** | PostgreSQL 16 |
| **ORM** | Hibernate 6.x |
| **Build Tool** | Maven 3.8+ |
| **Additional** | Lombok, JUnit 5 |

## Prerequisites

Before running this application, ensure you have:

- **Java 25** (OpenJDK or Amazon Corretto)
- **PostgreSQL 16** (installed and running)
- **Maven 3.8+** or use the bundled Maven wrapper

Verify installations:
```bash
java -version
psql --version
mvn --version
```

## Installation & Setup

### 1. Clone/Extract Project
```bash
cd d:\Project\buat test\book-service
```

### 2. Create Database

Open PostgreSQL and execute:
```sql
CREATE DATABASE book_db;
```

Or using psql command line:
```bash
psql -U postgres -c "CREATE DATABASE book_db;"
```

### 3. Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=book-service
spring.datasource.url=jdbc:postgresql://localhost:5432/book_db
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
server.port=8080
```

### 4. Run the Application

**Option A: Using Maven Wrapper (Windows)**
```bash
.\mvnw clean spring-boot:run
```

**Option B: Using Maven Wrapper (Linux/Mac)**
```bash
./mvnw clean spring-boot:run
```

**Option C: Build and Run JAR**
```bash
mvn clean package
java -jar target/book-service-0.0.1-SNAPSHOT.jar
```

The application will start at: **http://localhost:8080**

---

## Project Structure

```
book-service/
├── src/
│   ├── main/
│   │   ├── java/com/saidi/book_service/
│   │   │   ├── BookServiceApplication.java      (Main Spring Boot entry point)
│   │   │   ├── controller/
│   │   │   │   └── BookController.java          (REST API endpoints)
│   │   │   ├── model/
│   │   │   │   └── Book.java                    (Entity model)
│   │   │   ├── repository/
│   │   │   │   └── BookRepository.java          (Spring Data JPA interface)
│   │   │   └── service/
│   │   │       └── BookService.java             (Business logic layer)
│   │   └── resources/
│   │       └── application.properties           (Configuration file)
│   └── test/
│       └── java/com/saidi/book_service/
│           └── BookServiceApplicationTests.java (Unit tests)
├── pom.xml                                      (Maven dependencies)
├── README.md                                    (This file)
└── Book_API_Collection.json                     (Postman collection)
```

## Database Schema

## Database Schema

The `books` table structure is auto-created by Hibernate:

```mermaid
erDiagram
    BOOKS ||--o{ NULL : contains
    BOOKS {
        bigserial id PK "Primary Key (Auto-increment)"
        varchar title UK "Book Title (Not null)"
        varchar author "Author Name (Not null)"
        varchar isbn UK "ISBN - Unique Identifier (Not null)"
        date published_date "Publication Date (Not null)"
    }
```

**SQL Schema:**
```sql
CREATE TABLE books (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) UNIQUE NOT NULL,
    published_date DATE
);
```

---

## API Endpoints

### Response Format

All successful responses return HTTP 200 with JSON payload.

| Method | Endpoint | Description | Status |
|--------|----------|-------------|--------|
| **POST** | `/api/books` | Create a new book | 201 Created |
| **GET** | `/api/books` | Get all books | 200 OK |
| **GET** | `/api/books/{id}` | Get specific book | 200 OK |
| **PUT** | `/api/books/{id}` | Update entire book | 200 OK |
| **PATCH** | `/api/books/{id}` | Partial update | 200 OK |
| **DELETE** | `/api/books/{id}` | Delete book | 204 No Content |

### Request & Response Examples

#### 1. Create Book (POST)
**Request:**
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publishedDate": "2008-08-01"
  }'
```

**Response (201):**
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publishedDate": "2008-08-01"
}
```

#### 2. Get All Books (GET)
**Request:**
```bash
curl -X GET http://localhost:8080/api/books
```

**Response (200):**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publishedDate": "2008-08-01"
  },
  {
    "id": 2,
    "title": "Testing Buku",
    "author": "Heri",
    "isbn": "978-623-09",
    "publishedDate": "2026-02-13"
  }
]
```

#### 3. Get Specific Book (GET by ID)
**Request:**
```bash
curl -X GET http://localhost:8080/api/books/1
```

**Response (200):**
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publishedDate": "2008-08-01"
}
```

#### 4. Update Entire Book (PUT)
**Request:**
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code - 2nd Edition",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publishedDate": "2018-08-01"
  }'
```

**Response (200):**
```json
{
  "id": 1,
  "title": "Clean Code - 2nd Edition",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publishedDate": "2018-08-01"
}
```

#### 5. Partial Update (PATCH)
**Request:**
```bash
curl -X PATCH http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code - Updated"
  }'
```

**Response (200):**
```json
{
  "id": 1,
  "title": "Clean Code - Updated",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publishedDate": "2018-08-01"
}
```

#### 6. Delete Book (DELETE)
**Request:**
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

**Response (204):** No content returned.

---

## Error Handling

### Error Response Format
```json
{
  "timestamp": "2024-02-13T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Gagal menghapus. Buku dengan ID 999 tidak ditemukan",
  "path": "/api/books/999"
}
```

### Common HTTP Status Codes

| Status | Scenario |
|--------|----------|
| **200** | Successful GET, PUT, PATCH request |
| **201** | Resource created successfully (POST) |
| **204** | Successful DELETE (no content) |
| **400** | Bad request (invalid data) |
| **404** | Book not found |
| **409** | Conflict (duplicate ISBN) |
| **500** | Internal server error |

---

## API Testing

### Using Postman

A Postman collection is provided: **Book_API_Collection.json**

**Import steps:**
1. Open Postman
2. Click **Import** → Select `Book_API_Collection.json`
3. All endpoints are pre-configured and ready to use

### Using cURL

All endpoints are shown above with cURL examples. Copy and paste directly in terminal.

### Using VS Code REST Client

Install the "REST Client" extension and create a file (e.g., `requests.http`):

```http
### Create Book
POST http://localhost:8080/api/books
Content-Type: application/json

{
  "title": "Spring in Action",
  "author": "Craig Walls",
  "isbn": "978-1617294945",
  "publishedDate": "2018-10-10"
}

### Get All Books
GET http://localhost:8080/api/books

### Get Book by ID
GET http://localhost:8080/api/books/1

### Update Book (PUT)
PUT http://localhost:8080/api/books/1
Content-Type: application/json

{
  "title": "Spring in Action - 6th Edition",
  "author": "Craig Walls",
  "isbn": "978-1617294945",
  "publishedDate": "2022-01-20"
}

### Partial Update (PATCH)
PATCH http://localhost:8080/api/books/1
Content-Type: application/json

{
  "author": "Craig Walls (Updated)"
}

### Delete Book
DELETE http://localhost:8080/api/books/1
```

---

## Error Handling

### Error Response Format
```json
{
  "timestamp": "2024-02-13T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Gagal menghapus. Buku dengan ID 999 tidak ditemukan",
  "path": "/api/books/999"
}
```

### Common HTTP Status Codes

| Status | Scenario |
|--------|----------|
| **200** | Successful GET, PUT, PATCH request |
| **201** | Resource created successfully (POST) |
| **204** | Successful DELETE (no content) |
| **400** | Bad request (invalid data) |
| **404** | Book not found |
| **409** | Conflict (duplicate ISBN) |
| **500** | Internal server error |

---

## Building & Deployment

### Clean Build
```bash
mvn clean package
```

### Run Tests
```bash
mvn test
```

### Generate JAR Package
```bash
mvn clean package -DskipTests
```

The JAR file will be created at: `target/book-service-0.0.1-SNAPSHOT.jar`

### Run JAR Application
```bash
java -jar target/book-service-0.0.1-SNAPSHOT.jar
```

---

## Development Notes

### Tech Details

- **Spring Boot Version:** 3.5.10 (Latest LTS)
- **Java Version:** 25 (Latest LTS)
- **JPA Implementation:** Hibernate 6.x
- **Lombok:** Used for reducing boilerplate (@Data annotation)
- **Database:** PostgreSQL 16 with auto-schema creation

### Key Classes

| Class | Purpose |
|-------|---------|
| `BookServiceApplication.java` | Spring Boot entry point |
| `BookController.java` | REST endpoints mapping |
| `BookService.java` | Business logic & validation |
| `BookRepository.java` | Data access layer (JPA) |
| `Book.java` | Entity model (ORM mapping) |

### Additional Configurations

The application is configured with:
- ✅ Hibernate auto-schema generation (DDL auto)
- ✅ SQL logging enabled for debugging
- ✅ PostgreSQL dialect configuration
- ✅ JPA show_sql enabled

---

## Troubleshooting

### Issue: Connection refused error
**Solution:** Ensure PostgreSQL is running
```bash
# Windows
"C:\Program Files\PostgreSQL\16\bin\psql.exe" -U postgres

# Linux
sudo service postgresql status
```

### Issue: Database not found
**Solution:** Create the database
```sql
CREATE DATABASE book_db;
```

### Issue: Lombok not working
**Solution:** Ensure Lombok is installed in your IDE
- IntelliJ: Install Lombok plugin
- VS Code: Install Lombok Annotations Support extension

### Issue: Port 8080 already in use
**Solution:** Change port in `application.properties`:
```properties
server.port=8081
```

---

## Author & Assessment

**Developer:** Saidi Syabab Ahlil Jannah  
**Assessment Type:** Junior Java Developer Technical Assessment  
**Date:** February 13, 2026

---

## Test Evidence

All API endpoints and application functionalities have been tested using Postman and direct database verification.

Test documentation and screenshots are available at the following link:

**Test Evidence Document:**  
https://docs.google.com/document/d/1ZV7bF9kb1Ul96cHYRJzhsU_OdSdjnPghikHB3ULfdSE/edit


---

### License

This project is created for assessment purposes.

---

**Last Updated:** February 13, 2026  
**Status:** ✅ Ready for Production




