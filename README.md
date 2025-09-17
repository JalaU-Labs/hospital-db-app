# 🏥 Hospital Management System

A Java 21 application to demonstrate database connectivity using JDBC, implementing **DAO** and **Singleton** design patterns.
The project also includes an investigation into the importance of **Object-Relational Mappers (ORMs)** with code examples.

---

## 📑 Table of Contents

1. [Project Requirements](#-project-requirements)
2. [Database Setup](#-database-setup)
3. [Project Structure](#-project-structure)
4. [Design Patterns](#-design-patterns)
5. [JDBC Functionality](#-jdbc-functionality)
6. [The Importance of ORMs](#-the-importance-of-orms)
7. [ORM Code Examples](#-orm-code-examples)
8. [License](#-license)

---

## ⚙️ Project Requirements

* **Platform:** Java 21 with Maven
* **Database:** MySQL 8.0
* **Connectivity:** JDBC for CRUD operations and stored procedure calls
* **Design:** DAO + Singleton + exception handling
* **Database Normalization:** Schema is normalized
* **Documentation:** Includes class diagram & detailed docs
* **License:** MIT License

---

## 🗄️ Database Setup

The project includes an SQL script to set up the database, tables, users, and stored procedure.

**Steps:**

1. Ensure **MySQL 8.0** is running.
2. Open your MySQL client (Workbench, CLI, etc.).
3. Run the script:

```bash
mysql -u root -p < src/main/resources/database.sql
```

This will:

* Create the `hospital_db` database
* Create required tables
* Create a dedicated user
* Add the stored procedure `get_prescriptions_for_adult_patients`

---

## 📂 Project Structure

```
.
├── pom.xml
└── src
    ├── main
    │   ├── java
    │   │   └── com/github/JalaULabs
    │   │       ├── App.java
    │   │       ├── config
    │   │       │   └── DBConnection.java
    │   │       ├── dao
    │   │       │   └── AppointmentDAO.java
    │   │       └── models
    │   │           ├── Appointment.java
    │   │           └── Patient.java
    │   └── resources
    │       └── database.sql
    └── test
        └── java/com/github/JalaULabs
```

---

## 🧩 Design Patterns

* **Singleton Pattern**

    * Implemented in `DBConnection.java`
    * Ensures a single DB connection instance across the app

* **DAO Pattern**

    * Implemented in `AppointmentDAO.java`
    * Separates persistence logic from business logic

---

## 🔌 JDBC Functionality

The main entry point is **`App.java`**, which demonstrates:

* **Connection Management:** via `DBConnection`
* **CRUD Operations:** handled by `AppointmentDAO`
* **Stored Procedure Calls:** `get_prescriptions_for_adult_patients`

---

## 📖 The Importance of ORMs

**Object-Relational Mappers (ORMs)** bridge the gap between object-oriented programming and relational databases.

✅ **Benefits of ORMs:**

* Increased productivity (less boilerplate SQL)
* Database independence (easily switch DB engines)
* Simplified data access code
* Built-in SQL injection prevention
* Easier transaction management

---

## 💻 ORM Code Examples

### 🔹 Hibernate (Java)

```java
// Save
Session session = sessionFactory.openSession();
session.beginTransaction();
session.save(newAppointment);
session.getTransaction().commit();
session.close();

// Retrieve
Appointment appointment = session.get(Appointment.class, appointmentId);

// Update
appointment.setReason("Follow-up check");
session.update(appointment);

// Delete
session.delete(appointment);
```

### 🔹 Entity Framework (C#)

```csharp
// Save
using (var context = new HospitalContext())
{
    context.Appointments.Add(newAppointment);
    context.SaveChanges();
}

// Retrieve
using (var context = new HospitalContext())
{
    var appointment = context.Appointments.Find(appointmentId);
}

// Update
var appointmentToUpdate = context.Appointments.Find(appointmentId);
appointmentToUpdate.Reason = "Follow-up check";
context.SaveChanges();
```

---

## 📜 License

This project is licensed under the **MIT License**.
See the [LICENSE](./LICENSE) file for more details.

---
