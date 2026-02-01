# EMPLOYEE-TASK Management System

A Java-based web application for managing employees and their tasks.  
This project follows a layered architecture using **Controller, DAO, and Entity** packages.

---

## 📌 Features

- Employee registration and login
- Manager registration
- Add, update, view, and delete employees
- Assign tasks to employees
- View tasks
- Change task status
- Password update
- Email verification
- Role-based operations (Manager / Employee)

---

## 🏗️ Project Structure
```
EMPLOYEE-TASK
│
├── src/main/java
│ ├── com.emp.controller
│ │ ├── AddDeveloper.java
│ │ ├── AssignTask.java
│ │ ├── CreateTask.java
│ │ ├── DeleteDeveloper.java
│ │ ├── Login.java
│ │ ├── RegisterManager.java
│ │ ├── StatusChange.java
│ │ ├── UpdatePassword.java
│ │ ├── UpdateDeveloper.java
│ │ ├── VerifyEmail.java
│ │ ├── ViewAllDeveloper.java
│ │ └── ViewTask.java
│ │
│ ├── com.emp.dao
│ │ ├── EmployeeDao.java
│ │ └── TaskDao.java
│ │
│ └── com.emp.entity
│ ├── Employee.java
│ ├── Task.java
│ └── Status.java
│
└── README.md
```

---

## 🧠 Architecture

- **Controller Layer**
  - Handles HTTP requests and responses
  - Acts as a bridge between UI and business logic

- **DAO Layer**
  - Contains database-related operations
  - Responsible for CRUD operations

- **Entity Layer**
  - Represents database tables
  - Uses Java classes for data mapping

---

## 🛠️ Technologies Used

- Java
- Servlets
- JDBC / Hibernate (DAO pattern)
- Eclipse IDE
- Git & GitHub
- Apache Tomcat (or any servlet container)

---

## 🚀 How to Run the Project

1. Clone the repository
   ```bash
   git clone https://github.com/thirumala704/EMPLOYEE-HIBERNATE-SERVLET.git
2. Import the project into Eclipse

File → Import → Existing Maven / Dynamic Web Project

3. Configure:

Database connection --postgresql

Server (Tomcat)

4. Run the project on the server
