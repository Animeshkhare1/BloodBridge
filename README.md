# 🩸 BloodBridge — Emergency Blood Donor Finder & Request System

**Symbiosis Institute of Technology, Pune | AIML 2024-28**
**Course: Programming Logic with Java (Flexi Credit)**

---

## 🏗️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | HTML + CSS + JavaScript |
| Backend | Java 17 + Spring Boot 3.2 |
| Database | MySQL 8 + Spring Data JPA (JDBC) |
| Testing | JUnit 5 |

---

## ⚡ Setup Instructions (Step by Step)

### Step 1 — Install Requirements
- Java JDK 17: https://adoptium.net
- Maven: https://maven.apache.org
- MySQL 8: https://dev.mysql.com/downloads
- IntelliJ IDEA (recommended)

### Step 2 — Setup Database
1. Open MySQL Workbench or terminal
2. Run the file: `database/schema.sql`
```sql
source /path/to/bloodbridge/database/schema.sql
```

### Step 3 — Configure Database Password
Open: `backend/src/main/resources/application.properties`
Change this line:
```
spring.datasource.password=your_mysql_password
```
Replace `your_mysql_password` with your actual MySQL password.

### Step 4 — Run the Backend
```bash
cd backend
mvn spring-boot:run
```
Backend runs at: http://localhost:8080

### Step 5 — Open the Frontend
Simply open `frontend/index.html` in your browser.
That's it — the full stack app is running! 🎉

---

## 🧪 Run Tests
```bash
cd backend
mvn test
```
16 test cases covering all OOP concepts and business logic.

---

## 📁 Project Structure

```
bloodbridge/
├── frontend/
│   └── index.html          ← Full frontend UI
├── backend/
│   ├── pom.xml             ← Maven dependencies
│   └── src/
│       ├── main/java/com/bloodbridge/
│       │   ├── model/
│       │   │   ├── User.java              ← Abstract base class (ABSTRACTION)
│       │   │   ├── Donor.java             ← Extends User (INHERITANCE)
│       │   │   ├── Requester.java         ← Extends User (INHERITANCE)
│       │   │   ├── BloodRequest.java      ← Implements Trackable
│       │   │   ├── BloodCompatibility.java← Matching logic (ENCAPSULATION)
│       │   │   ├── Matchable.java         ← Interface (ABSTRACTION)
│       │   │   └── Trackable.java         ← Interface (ABSTRACTION)
│       │   ├── repository/               ← JDBC/JPA layer
│       │   ├── service/
│       │   │   └── MatchingService.java  ← Core matching engine
│       │   └── controller/
│       │       └── BloodBridgeController.java ← REST API
│       └── test/
│           └── BloodBridgeTests.java     ← 16 JUnit test cases
└── database/
    └── schema.sql           ← MySQL schema
```

---

## 🎯 OOP Concepts Demonstrated

| Concept | Where |
|---------|-------|
| **Encapsulation** | All model fields are private with getters/setters |
| **Inheritance** | Donor & Requester extend abstract User |
| **Polymorphism** | getRole() and displayProfile() overridden in each subclass |
| **Abstraction** | Abstract class User, interfaces Matchable & Trackable |

---

## 👥 Team Division

| Member | Module |
|--------|--------|
| Member 1 | Frontend — UI (index.html) |
| Member 2 | Models — User, Donor, Requester |
| Member 3 | Backend — Controller, MatchingService |
| Member 4 | Database — Schema, Repository, Tests |

---

## 📊 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/register/donor | Register as donor |
| POST | /api/register/requester | Register as requester |
| POST | /api/login | Login |
| GET | /api/requests | Get all requests (priority sorted) |
| POST | /api/requests | Post new blood request |
| PUT | /api/requests/{id}/status | Update request status |
| GET | /api/donors | Get all donors |
| GET | /api/donors/match/{requestId} | Find compatible donors |
| PUT | /api/donors/{id}/toggle | Toggle availability |
| GET | /api/stats | Dashboard statistics |

---

*BloodBridge — Because the right blood, at the right time, saves a life.*
