# 🚀 Employee Management System (Full Stack)

A full-stack web application built using **Spring Boot + React** with secure authentication, role-based authorization, Redis caching, and REST APIs.

---

## 🔥 Features

* 🔐 JWT Authentication & Authorization
* 👥 Role-Based Access Control (ADMIN / USER)
* 📦 Product Management (CRUD Operations)
* ⚡ Redis Caching for Performance
* 📊 Swagger API Documentation
* 📝 Centralized Logging
* 🌐 React Frontend with Protected Routes
* 🔁 RESTful APIs

---

## 🛠️ Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* Redis
* JWT (jjwt)
* Swagger (OpenAPI)

### Frontend

* React (Vite)
* Axios
* React Router

---

## 🔐 Authentication Flow

1. User registers/login
2. Backend generates JWT token
3. Token stored in frontend (localStorage)
4. Token sent in Authorization header
5. Backend validates token for every request

---

## 🔑 Role-Based Access

| API            | USER | ADMIN |
| -------------- | ---- | ----- |
| View Products  | ✅    | ✅     |
| Create Product | ❌    | ✅     |
| Update Product | ❌    | ✅     |
| Delete Product | ❌    | ✅     |

---

## 📦 API Endpoints

### Auth APIs

* `POST /api/v1/auth/register`
* `POST /api/v1/auth/login`

### Product APIs

* `GET /api/v1/products`
* `POST /api/v1/products`
* `PUT /api/v1/products/{id}`
* `DELETE /api/v1/products/{id}`

---

## 📄 Swagger UI

Access API documentation:

http://localhost:8086/swagger-ui/index.html

---

## ⚡ Redis Caching

* Cached: `GET /products`
* Improves performance by reducing DB calls

---

## 📝 Logging

* Implemented using SLF4J
* Log levels: INFO, DEBUG, ERROR

---

## 🌐 Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

---

## 🔧 Backend Setup

```bash
mvn clean install
mvn spring-boot:run
```

---


## 🗄️ Database

* MySQL
* Configure in `application.properties`

---

## 🚀 Future Enhancements

* Dockerization
* Microservices architecture
* CI/CD pipeline
* Role-based UI rendering

---


## 🎥 Demo Video
This video demonstrates authentication, role-based access, and product CRUD operations.
Watch Project Demo: https://drive.google.com/file/d/15CM57iIWxs8YgfLHfUF4yD5_pgLqCBKk/view?usp=sharing

## 👨‍💻 Author

Vimlesh Singh
