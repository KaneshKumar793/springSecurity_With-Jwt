# 🔐 Spring Boot Security Demo

A secure backend application built using **Spring Boot** and **Spring Security**, implementing authentication, authorization, and layered architecture with JPA.

---

## 🚀 Features

- User Registration with encrypted password storage
- Secure Login using Spring Security
- Role-based authentication setup
- Protected REST APIs
- CSRF protection (session-based security)
- Custom UserDetailsService implementation
- BCrypt password encryption
- Clean layered architecture

---

## 🏗 Project Architecture

### 📌 Controllers
- `UserController` → Handles user registration
- `StudentController` → Manages student APIs
- `HelloController` → Secure test endpoints

### 📌 Service Layer
- Business logic implementation
- User registration with password encryption

### 📌 DAO Layer
- Spring Data JPA repository
- Database operations for User entity

### 📌 Security Layer
- Custom `SecurityConfig`
- `DaoAuthenticationProvider`
- BCrypt password encoder (strength 12)
- SecurityFilterChain configuration

### 📌 Entity Layer
- JPA entity mapping for `User`
- Student model for API testing

---

## 🔐 Security Flow

1. User registers → password encrypted using BCrypt
2. Stored in database via JPA repository
3. On login → Spring Security validates credentials
4. User authenticated via `UserDetailsService`
5. Secure endpoints accessible only after authentication

---

## 🛠 Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs
- PostgresSql (or any relational DB)
- BCrypt Password Encoder

---

## 📌 Endpoints

### Public
- `POST /register` → Register new user

### Secure
- `GET /hello` → Secure greeting API
- `GET /details` → Secure details API
- `GET /students` → Get students list
- `POST /student` → Add student

---

## 🧠 Key Learnings

- Spring Security filter chain internals
- Authentication vs Authorization flow
- Role of UserDetailsService
- Password hashing best practices
- Layered backend architecture design

---

## 👨‍💻 Author

**Kanesh Kumar**  
Java Backend Developer | Spring Boot Enthusiast

---

## ⭐ Purpose

This project was built for learning and practicing **real-world backend security concepts using Spring Boot**.