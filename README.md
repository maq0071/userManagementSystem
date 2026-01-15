

---

# 🚀 User Management System – Spring Boot REST API

A **User Management System** built using **Spring Boot**, **Spring Data JPA**, and **MySQL**, providing RESTful APIs for managing users with proper layering, global exception handling, and clean architecture.

This project is suitable for:

* Spring Boot learning & training
* REST API development practice
* Interview preparation
* Enterprise application reference

---

## 🛠️ Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **MySQL**
* **Hibernate**
* **RESTful APIs**
* **Maven**

---

## 📂 Project Structure

```
com.example.usermanagement
│
├── controller        → REST Controllers
├── model             → JPA Entities
├── repository        → Data Access Layer
├── service           → Business Logic
├── exception         → Custom & Global Exception Handling
└── UserManagementApplication.java
```

---

## ✨ Features

* ✅ Create, Read, Update, Delete (CRUD) Users
* ✅ RESTful API design
* ✅ MySQL database persistence
* ✅ Global exception handling using `@RestControllerAdvice`
* ✅ Clean layered architecture
* ✅ Uses `ResponseEntity` for proper HTTP responses

---

## 🧑‍💻 User Entity

| Field | Type   |
| ----- | ------ |
| id    | Long   |
| name  | String |
| email | String |
| role  | String |

---

## 🔗 REST API Endpoints

| HTTP Method | Endpoint          | Description       |
| ----------- | ----------------- | ----------------- |
| POST        | `/api/users`      | Create a new user |
| GET         | `/api/users/{id}` | Get user by ID    |
| GET         | `/api/users`      | Get all users     |
| PUT         | `/api/users/{id}` | Update user       |
| DELETE      | `/api/users/{id}` | Delete user       |

---



Just tell me 😊

