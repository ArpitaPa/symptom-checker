<div align="center">

# 🏥 Symptom Checker
### Spring Boot + MySQL + Vanilla JS

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

A web application that takes symptom input from a user and returns the most likely disease using a Spring Boot REST API backed by a MySQL database.

</div>

---

## ✨ Features

- 🔍 Enter symptoms and get an instant disease match
- 🗄️ 66 diseases pre-loaded in MySQL database
- 🌐 REST API built with Spring Boot
- 💻 Clean glassmorphism frontend UI
- ✅ Postman-tested API endpoint

---

## 🗂️ Project Structure

```
symptom-checker/
├── mai-backend/                          # Spring Boot Backend
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/net/javaguides/mai/
│           │   ├── MaiBackendApplication.java
│           │   ├── entity/
│           │   │   └── Disease.java
│           │   ├── repository/
│           │   │   └── DiseaseRepository.java
│           │   └── controller/
│           │       ├── SymptomController.java
│           │       └── SymptomRequest.java
│           └── resources/
│               ├── application.properties
│               ├── schema.sql             ← Run this in MySQL Workbench first
│               └── static/
│                   ├── index.html
│                   └── css/style.css
└── frontend/
    └── index.html                        # Standalone fancy UI
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17
- Maven
- MySQL 8.0
- IntelliJ IDEA (recommended)

### Step 1 — Set Up MySQL Database

Open **MySQL Workbench** and run the contents of `schema.sql`:

```sql
CREATE DATABASE symptom_checker;
USE symptom_checker;
-- (rest of the script creates the table and inserts 66 diseases)
```

### Step 2 — Configure Database Password

Open `src/main/resources/application.properties` and update if needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/symptom_checker
spring.datasource.username=root
spring.datasource.password=your_password_here
```

### Step 3 — Run the Backend

```bash
cd mai-backend
mvn spring-boot:run
```

Server starts at: `http://localhost:8080`

### Step 4 — Open the Frontend

Open `frontend/index.html` directly in your browser. Type symptoms and click **Check Disease**.

---

## 🧪 Testing with Postman

| Field | Value |
|-------|-------|
| Method | `POST` |
| URL | `http://localhost:8080/api/check-disease` |
| Header | `Content-Type: application/json` |
| Body (raw JSON) | `{ "symptoms": "fever, headache" }` |

**Expected Response:**
```json
"Flu"
```

---

## 🧠 How It Works

1. User enters symptoms in the frontend UI
2. JavaScript sends a `POST` request to `/api/check-disease`
3. `SymptomController` receives the request and queries the DB
4. `DiseaseRepository` runs a `LIKE` query on the symptoms column
5. Matching disease name is returned as a plain string response

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Backend | Spring Boot 3.4.0, Java 17 |
| Database | MySQL 8.0, Spring Data JPA, Hibernate |
| Frontend | HTML, CSS, Vanilla JavaScript |
| Build Tool | Maven |
| ORM | JPA + Lombok |

---

<div align="center">Made with ❤️ — Symptom Checker Project 2025</div>
