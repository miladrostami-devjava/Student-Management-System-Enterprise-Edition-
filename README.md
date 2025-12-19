# 🎓 Student Management System (Enterprise Edition)

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Architecture](https://img.shields.io/badge/Architecture-Layered-purple)

A robust, enterprise-grade Backend application built with **Spring Boot** and **Docker**. This project serves as a comprehensive reference implementation for Enterprise Design Patterns, focusing heavily on **Aspect-Oriented Programming (AOP)**, Layered Architecture, and Clean Code principles.

---

## 🚀 Key Features

### 🏗 Architecture & Design
* **Layered Architecture:** Strict separation of concerns (Controller, Service, Repository, Model).
* **DTO Pattern:** Decoupling of persistence entities from API contracts using `RequestDto` and `ResponseDto`.
* **MapStruct Integration:** High-performance, type-safe mapping between Entities and DTOs.
* **Global Exception Handling:** Centralized error handling using `@RestControllerAdvice` producing standardized JSON responses.
* **Unified API Response:** All API endpoints return a generic `ApiResponse<T>` wrapper for consistency.

### 🛡 Aspect-Oriented Programming (Spring AOP)
Implementation of **12 distinct Aspects** for full-system observability and control:
1.  **Sanitization Aspect:** Validates and cleans input data.
2.  **Controller Audit:** Logs incoming HTTP requests.
3.  **Before Method:** Logs method entry points.
4.  **Parameter Logger:** Inspects and logs method arguments.
5.  **Execution Time:** Measures performance/latency of service methods.
6.  **Service Audit:** Monitors business logic execution.
7.  **Transaction Monitor:** Tracks transactional boundaries.
8.  **Deprecated Alert:** Warns developers when deprecated methods are invoked.
9.  **Repository Monitor:** Observes database read/write operations.
10. **Exception Logger:** Captures and logs exceptions (`@AfterThrowing`).
11. **Success Logger:** Logs successful completions (`@AfterReturning`).
12. **Resource Cleanup:** Handles finalization logic (`@After`).

### 🗄 Database & Queries
* **MySQL 8.0:** Dockerized database instance.
* **Advanced JPA:** Usage of JPQL and Native Queries for complex data retrieval.
* **Batch Operations:** Optimized batch insertion for bulk data processing.

---

## 🛠 Tech Stack

* **Language:** Java 21 (Corretto / Temurin)
* **Framework:** Spring Boot 3.5.9
* **Database:** MySQL 8.0
* **Object Mapping:** MapStruct 1.5.5
* **Containerization:** Docker & Docker Compose
* **Documentation:** SpringDoc OpenAPI (Swagger UI)
* **Logging:** SLF4J with Logback
* **Tools:** Lombok, Maven

---
## 📚 API Documentation (Swagger UI)
Once the application is running, you can access the interactive API documentation:

🔗 URL: http://localhost:7071/swagger-ui.html

Sample JSON for Batch Creation
Endpoint: POST /api/v3/students/create-students
[
{
"name": "John Doe",
"email": "john.doe@example.com",
"nationalCode": "1234567890",
"age": 22,
"major": "Computer Science"
},
{
"name": "Jane Smith",
"email": "jane.smith@example.com",
"nationalCode": "0987654321",
"age": 24,
"major": "Physics"
}
]
---

### ⚙️ Configuration & Logging
To visualize the AOP Aspects in action, the logging level is set to DEBUG and TRACE in application.properties:
# App Logging
logging.level.com.docker=DEBUG
# Aspect Logging
logging.level.com.docker.aspect=TRACE
# Hibernate SQL
logging.level.org.hibernate.SQL=DEBUG
# Console Pattern
logging.pattern.console=%clr(%d{HH:mm:ss.SSS}){faint} %clr(%-5p) %clr(%-40.40logger{39}){cyan} %m%n
---

## 🐳 Docker Setup & Running

This project is optimized for containerized environments.

### Prerequisites
* Docker & Docker Compose installed.
* Java JDK 21 installed.
* Maven installed.

### Option 1: Hybrid Mode (DB in Docker, App in IDE)
Use this mode for active development and debugging in IntelliJ IDEA.

1.  **Start the Database Container:**
    We map port `3307` on the host to `3306` in the container to avoid conflicts with local MySQL instances.
    ```bash
    docker run -d \
      --name student-mysql \
      --network student-net \
      -e MYSQL_ROOT_PASSWORD=rootpass \
      -e MYSQL_DATABASE=student_db \
      -p 3307:3306 \
      mysql:8
    ```

2.  **Run the Application:**
    Start the application via your IDE (IntelliJ). It is configured to listen on port **7071**.

### Option 2: Full Docker Mode (Docker Compose)
To run the entire stack (App + DB) with a single command, create a `docker-compose.yml` file:

```yaml
version: '3.8'
services:
  mysqldb:
    image: mysql:8
    container_name: student-mysql
    ports:
      - "3307:3306"
    environment:
      MYSQL_ROOT_PASSWORD: rootpass
      MYSQL_DATABASE: student_db
    networks:
      - student-net

  app:
    build: .
    container_name: student-app
    ports:
      - "7071:7071"
    depends_on:
      - mysqldb
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysqldb:3306/student_db?allowPublicKeyRetrieval=true&useSSL=false
      SPRING_PROFILES_ACTIVE: docker
    networks:
      - student-net

networks:
  student-net:
    driver: bridge



Here is the comprehensive, professional README.md file in English, as requested. You can place this file in the root directory of your project.

Markdown

# 🎓 Student Management System (Enterprise Edition)

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Architecture](https://img.shields.io/badge/Architecture-Layered-purple)

A robust, enterprise-grade Backend application built with **Spring Boot** and **Docker**. This project serves as a comprehensive reference implementation for Enterprise Design Patterns, focusing heavily on **Aspect-Oriented Programming (AOP)**, Layered Architecture, and Clean Code principles.

---

## 🚀 Key Features

### 🏗 Architecture & Design
* **Layered Architecture:** Strict separation of concerns (Controller, Service, Repository, Model).
* **DTO Pattern:** Decoupling of persistence entities from API contracts using `RequestDto` and `ResponseDto`.
* **MapStruct Integration:** High-performance, type-safe mapping between Entities and DTOs.
* **Global Exception Handling:** Centralized error handling using `@RestControllerAdvice` producing standardized JSON responses.
* **Unified API Response:** All API endpoints return a generic `ApiResponse<T>` wrapper for consistency.

### 🛡 Aspect-Oriented Programming (Spring AOP)
Implementation of **12 distinct Aspects** for full-system observability and control:
1.  **Sanitization Aspect:** Validates and cleans input data.
2.  **Controller Audit:** Logs incoming HTTP requests.
3.  **Before Method:** Logs method entry points.
4.  **Parameter Logger:** Inspects and logs method arguments.
5.  **Execution Time:** Measures performance/latency of service methods.
6.  **Service Audit:** Monitors business logic execution.
7.  **Transaction Monitor:** Tracks transactional boundaries.
8.  **Deprecated Alert:** Warns developers when deprecated methods are invoked.
9.  **Repository Monitor:** Observes database read/write operations.
10. **Exception Logger:** Captures and logs exceptions (`@AfterThrowing`).
11. **Success Logger:** Logs successful completions (`@AfterReturning`).
12. **Resource Cleanup:** Handles finalization logic (`@After`).

### 🗄 Database & Queries
* **MySQL 8.0:** Dockerized database instance.
* **Advanced JPA:** Usage of JPQL and Native Queries for complex data retrieval.
* **Batch Operations:** Optimized batch insertion for bulk data processing.

---

## 🛠 Tech Stack

* **Language:** Java 21 (Corretto / Temurin)
* **Framework:** Spring Boot 3.5.9
* **Database:** MySQL 8.0
* **Object Mapping:** MapStruct 1.5.5
* **Containerization:** Docker & Docker Compose
* **Documentation:** SpringDoc OpenAPI (Swagger UI)
* **Logging:** SLF4J with Logback
* **Tools:** Lombok, Maven

---

## 🐳 Docker Setup & Running

This project is optimized for containerized environments.

### Prerequisites
* Docker & Docker Compose installed.
* Java JDK 21 installed.
* Maven installed.

### Option 1: Hybrid Mode (DB in Docker, App in IDE)
Use this mode for active development and debugging in IntelliJ IDEA.

1.  **Start the Database Container:**
    We map port `3307` on the host to `3306` in the container to avoid conflicts with local MySQL instances.
    ```bash
    docker run -d \
      --name student-mysql \
      --network student-net \
      -e MYSQL_ROOT_PASSWORD=rootpass \
      -e MYSQL_DATABASE=student_db \
      -p 3307:3306 \
      mysql:8
    ```

2.  **Run the Application:**
    Start the application via your IDE (IntelliJ). It is configured to listen on port **7071**.

### Option 2: Full Docker Mode (Docker Compose)
To run the entire stack (App + DB) with a single command, create a `docker-compose.yml` file:

```yaml
version: '3.8'
services:
  mysqldb:
    image: mysql:8
    container_name: student-mysql
    ports:
      - "3307:3306"
    environment:
      MYSQL_ROOT_PASSWORD: rootpass
      MYSQL_DATABASE: student_db
    networks:
      - student-net

  app:
    build: .
    container_name: student-app
    ports:
      - "7071:7071"
    depends_on:
      - mysqldb
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysqldb:3306/student_db?allowPublicKeyRetrieval=true&useSSL=false
      SPRING_PROFILES_ACTIVE: docker
    networks:
      - student-net

networks:
  student-net:
    driver: bridge
Run the stack:



docker-compose up --build -d



