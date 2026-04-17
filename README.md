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

## 📸 Screenshots

### 🔐 Login Page
<img width="1002" height="861" alt="image" src="https://github.com/user-attachments/assets/02175f0d-3753-41d4-a95c-8d9b40f79901" />

### 📦 Products Dashboard
<img width="1911" height="490" alt="Screenshot 2026-04-17 200641" src="https://github.com/user-attachments/assets/21e3304e-0ce7-4bc2-9fca-4792db87bbc0" />

<img width="1917" height="400" alt="Screenshot 2026-04-17 200651" src="https://github.com/user-attachments/assets/f3d11cf6-91d6-486f-83fa-af63f3507060" />

### 📄 Swagger API Documentation
<img width="1914" height="1071" alt="Screenshot 2026-04-17 200544" src="https://github.com/user-attachments/assets/a8696f9d-c69f-4b3e-aacf-4c340896a7e7" />

<img width="1919" height="1079" alt="Screenshot 2026-04-17 200610" src="https://github.com/user-attachments/assets/f1efd420-b5b5-45f7-a389-9333a97b5b89" />

## 👨‍💻 Author

Vimlesh Singh
