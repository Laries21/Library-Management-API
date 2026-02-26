# Library Management API

## 📌 Description
A Spring Boot REST API to manage book categories and books.

## ⚙️ Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## 🏗️ Architecture
- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer

## 🛠️ Setup Instructions

### 1️⃣ Clone the Repository
```
git clone https://github.com/Laries21/my-portfolio.git
```

### 2️⃣ Create MySQL Database
```
CREATE DATABASE library_db;
```

### 3️⃣ Configure Database
Update `application.properties`:

```
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4️⃣ Run the Application
```
mvn spring-boot:run
```

Application runs at:
```
http://localhost:8080
```

---

## 📌 API Endpoints

### Category APIs
- GET /categories
- GET /categories/{id}
- POST /categories
- PUT /categories/{id}
- DELETE /categories/{id}

### Book APIs
- GET /books
- GET /books/{id}
- GET /books/category/{categoryId}
- POST /books
- PUT /books/{id}
- DELETE /books/{id}

---

## ✅ Validations Implemented
- Unique Category Name
- Unique ISBN
- Required Fields Validation
- Category Existence Validation