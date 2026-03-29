 Student Management System (REST API + Java Collections)

A backend Student Management System built using Java and Spring Boot. This project demonstrates RESTful API development, CRUD operations, and efficient data handling using the Java Collections Framework.

---

Features

- RESTful API architecture
- CRUD operations for student management
- HashMap used for fast student lookup
- HashSet used to retrieve unique courses
- Queue (LinkedList) used for sequential processing
- Spring Data JPA with H2                                                                                                                                                                                       in-memory database
- Request handling using @RequestBody and @PathVariable
- API testing using Postman

---

API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/students | Retrieve all students |
| GET | /api/students/{id} | Retrieve student by ID |
| POST | /api/students | Create new student |
| DELETE | /api/students/{id} | Delete student |
| GET | /api/students/names | Get all student names |
| GET | /api/students/unique-courses | Get unique courses |
| GET | /api/students/map | Get student map |

---

Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Postman
- Eclipse IDE

---




