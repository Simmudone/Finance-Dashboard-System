#  Finance Data Processing and Access Control Backend

##  Overview

This project is a backend system for a finance dashboard that manages financial records, user roles, and access control. It is designed to demonstrate backend development skills including API design, data modeling, business logic implementation, and role-based access control.

The system allows different users (Admin, Analyst, Viewer) to interact with financial data based on their permissions.

---

##  Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Data JPA**
* **MySQL**
* **REST APIs**

---

##  Features

###  User Management

* Create users
* Assign roles (ADMIN, ANALYST, VIEWER)
* Manage user status (active/inactive)

---

###  Financial Records Management

* Create financial records (income/expense)
* View records
* Delete records
* Each record contains:

    * Amount
    * Type (INCOME / EXPENSE)
    * Category
    * Date
    * Description

---

###  Dashboard Summary

* Total Income
* Total Expense
* Net Balance

---

###  Role-Based Access Control

The system enforces access restrictions based on user roles:

| Role    | Permissions                          |
| ------- | ------------------------------------ |
| VIEWER  | Read-only access                     |
| ANALYST | Read + summary access                |
| ADMIN   | Full access (create, delete, manage) |

---

###  Validation & Error Handling

* Amount must be positive
* Invalid operations are restricted based on roles
* Proper error responses for unauthorized access

---

##  Project Structure

```
controller/     -> REST API endpoints  
service/        -> Business logic  
repository/     -> Database interaction  
model/          -> Entities & enums  
util/           -> Access control logic  
```

---

##  API Endpoints

###  Users

* `POST /users` → Create user
* `GET /users` → Get all users

---

###  Financial Records

* `POST /records?role=ADMIN` → Create record
* `GET /records?role=VIEWER` → View records
* `DELETE /records/{id}?role=ADMIN` → Delete record

---

###  Summary

* `GET /records/summary?role=ANALYST` → Get financial summary

---

##  Setup Instructions

### 1. Clone the Repository

```
git clone <your-repo-link>
cd project-folder
```

---

### 2. Create Database

```sql
CREATE DATABASE finance_db;
```

---

### 3. Configure `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

---

### 4. Run the Application

* Run `DemoApplication.java`
  OR


```
mvn spring-boot:run

OR 

.\mvnw spring-boot:run  
```

---

### 5. Test APIs

Use Postman or browser:

```
http://localhost:8080
```

---

##  Assumptions

* Role is passed as a query parameter (e.g., `?role=ADMIN`)
* Authentication is not implemented to keep the solution simple
* Only core CRUD and summary features are implemented

---

##  Design Decisions

* Used layered architecture (Controller → Service → Repository)
* Simple role validation implemented via utility class
* Focused on clarity and maintainability over complexity

---

##  Evaluation Coverage

This project demonstrates:

* Backend design and structure
* Role-based access control
* API development
* Data modeling with JPA
* Validation and error handling
* Clean and maintainable code

---

##  Conclusion

This backend system fulfills the core requirements of the assignment by providing a structured, maintainable, and functional implementation of a finance dashboard backend with role-based access control and summary analytics.

---

##  Author

Developed as part of Backend Developer Intern Assignment
