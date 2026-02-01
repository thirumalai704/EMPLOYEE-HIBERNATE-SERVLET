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
