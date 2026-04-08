# Employee Management System (EMS)

## 📌 Project Overview

The **Employee Management System (EMS)** is a web-based CRUD application developed using **Spring Boot** and **Thymeleaf**. It enables efficient management of employee records through a clean and interactive user interface.

The application follows a layered architecture with **Controller, Service, Repository, and Model layers**, ensuring scalability and maintainability.

---

## 🚀 Features

* ➕ Add new employee records
* 📋 View all employees in a structured table
* ✏️ Update employee details
* 🗑️ Delete individual employee records
* ❌ Delete all employees at once
* ⚠️ Confirmation dialogs before deletion
* 🎯 Clean UI using Thymeleaf templates

---

## 🛠️ Tech Stack

### Backend:

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA / Hibernate

### Frontend:

* Thymeleaf Template Engine
* HTML, CSS, Bootstrap

### Build Tool:

* Maven

### Database:

* MySQL

---

## 📂 Project Structure

```bash
emp/
│
├── src/main/java/com/org/emp/
│   ├── controller/        # Handles HTTP requests
│   ├── model/             # Entity classes (Employee)
│   ├── repo/              # Repository interfaces (JPA)
│   ├── service/           # Service interfaces
│   ├── service/impl/      # Service implementations
│
├── src/main/resources/
│   ├── static/            # CSS, JS, images
│   ├── templates/         # Thymeleaf HTML files
│   │   ├── index.html
│   │   ├── new_emp.html
│   │   ├── update_emp.html
│   ├── application.properties
│
├── pom.xml                # Maven dependencies
```

---

## 📸 Application Modules

### 1. Employee Dashboard

* Displays list of all employees
* Columns:

  * First Name
  * Last Name
  * Email
  * Department
* Includes actions: Edit, Delete

### 2. Add Employee

* Form to create a new employee
* Fields:

  * First Name
  * Last Name
  * Email
  * Department

### 3. Update Employee

* Pre-filled form for editing employee details

### 4. Delete Operations

* Delete single employee with confirmation
* Delete all employees with confirmation popup

---

## 🔁 CRUD Operations

| Operation | Description                  |
| --------- | ---------------------------- |
| Create    | Add new employee             |
| Read      | Display employee list        |
| Update    | Modify existing employee     |
| Delete    | Remove employee (single/all) |

---

## ⚙️ Key Functionalities

* Follows **MVC Architecture**
* Uses **Spring Data JPA** for database operations
* Implements **Service Layer abstraction**
* Uses **Thymeleaf** for dynamic UI rendering
* Confirmation dialogs for safe delete operations
* Clean separation of concerns (Controller → Service → Repository)

---

## 👨‍💻 Author

**Pruthviraj Patil**

---
