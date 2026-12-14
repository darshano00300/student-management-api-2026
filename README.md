# Student Management REST API

A RESTful backend application built using **Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL**. This project provides CRUD operations to manage student records through REST APIs.

## Features

- Add new students
- Retrieve all students
- Retrieve a student by ID
- Update student information
- Delete student records
- Automatic ID generation
- MySQL database integration
- Layered architecture (Controller, Service, Repository)

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Database |
| Maven | Dependency management |

## Project Structure

```text
src/main/java/com/darshan/studentmanagement/
│
├── StudentmanagementApplication.java
├── Student.java
├── StudentController.java
│
├── repository/
│   └── StudentRepository.java
│
└── service/
    └── StudentService.java
```

## Database Configuration

1. Install and start MySQL.
2. Create a database:

```sql
CREATE DATABASE java_backend_db;
```

3. Configure your database credentials using environment variables.

In `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/java_backend_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set `DB_PASSWORD` to your local MySQL password. Never commit your actual password to GitHub.

## Running the Project

1. Clone this repository:

```bash
git clone https://github.com/darshano00300/student-management-api-2026.git
```

2. Open the project in IntelliJ IDEA.

3. Configure your MySQL database and `DB_PASSWORD` environment variable.

4. Run `StudentmanagementApplication.java`.

5. The application starts at:

```text
http://localhost:8080
```

## API Endpoints

Base URL: `http://localhost:8080/students`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |

## Sample API Requests

### 1. Add Student

`POST /students`

```json
{
  "name": "Kiran",
  "age": 22,
  "course": "Java",
  "marks": 88.5
}
```

### 2. Get All Students

`GET /students`

### 3. Get Student by ID

`GET /students/1`

### 4. Update Student

`PUT /students/1`

```json
{
  "name": "Kiran",
  "age": 22,
  "course": "Spring Boot",
  "marks": 92
}
```

### 5. Delete Student

`DELETE /students/1`

## Concepts Practiced

- REST API development
- Spring Boot annotations
- Dependency Injection
- Layered architecture
- JPA and Hibernate
- Entity mapping
- CRUD operations
- MySQL integration
- JSON request and response handling

## Author

**Darshan O**

GitHub: https://github.com/darshano00300

---

*This project was developed as part of my learning journey in Java Backend Development.*
