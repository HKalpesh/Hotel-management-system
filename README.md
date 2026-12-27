# Hospital Management System

## About the Project

The Hospital Management System is a console-based Java application that I developed from scratch to understand how Java applications interact with databases and how object-oriented programming can be used to solve practical problems.

The application provides basic functionalities for doctors and patients. Doctors can register themselves and view patient records based on their situation, while patients can register, book appointments, request emergency services, and manage their bills.

I used JDBC to connect the application with a MySQL database so that doctor and patient information remains stored even after the application is closed.

## Features

### Doctor Module
- Doctor registration.
- Check whether a doctor is already registered using their contact number.
- Store doctor details such as name, age, contact number, and specialization.
- View patients with booked appointments.
- View patients marked as emergency cases.
- View all registered patients.

### Patient Module
- Patient registration.
- Retrieve existing patient records using their contact number.
- Store patient details such as name, age, contact number, and health issue.
- Book a regular appointment.
- Request emergency services.
- View current billing information.
- Make bill payments.
- Track pending balance and payment status.

### Billing Management
- Consultation fee for regular appointments.
- Emergency consultation fee.
- Update patient billing records.
- Validate payment amounts.
- Calculate the remaining balance after payment.
- Maintain payment status.

## Technology Stack

- **Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **SQL:** MySQL Queries
- **Concepts:** Object-Oriented Programming, Inheritance, Encapsulation
- **IDE:** IntelliJ IDEA

## Project Structure

```text
Hospital-Management-System/
│
└── src/
    ├── Main.java
    └── Details.java
```

### File Description

- **Main.java:** Contains the main application logic, menu-driven interface, database connection, doctor and patient operations, and SQL queries.
- **Details.java:** Contains the Details parent class and its Doctor and Patient subclasses. It handles doctor information, patient information, appointment booking, emergency requests, and billing operations.

## Database Configuration

This project uses MySQL as its database.

Create a database named:

```sql
CREATE DATABASE hospital_db;
```

The application expects two tables:

**1. doctors**

Stores doctor information:
- number
- name
- age
- specialist

**2. patients**

Stores patient information:
- number
- name
- age
- health_issue
- situation
- billing
- is_bill_paid

The database connection is configured in `Main.java`. Update the database username, password, and connection URL according to your local MySQL setup.

## How to Run the Project

1. Clone this repository:

```bash
git clone https://github.com/HKalpesh/Hotel-management-system.git
```

2. Open the project in your preferred Java IDE.

3. Make sure Java and MySQL are installed.

4. Create the `hospital_db` database and the required tables.

5. Add the MySQL JDBC driver to your project.

6. Update the database connection credentials in `Main.java`.

7. Run `Main.java` to start the application.

## Concepts I Practiced

While developing this project independently, I got practical experience with:

- Java classes and objects.
- Inheritance and constructor usage.
- Encapsulation and object-oriented design.
- Menu-driven console applications.
- JDBC database connectivity.
- SQL queries and CRUD operations.
- PreparedStatement for executing parameterized SQL queries.
- ResultSet for retrieving database records.
- Exception handling using SQLException.
- Try-with-resources for managing database resources.
- Updating and retrieving persistent records from MySQL.

## Future Improvements

- Add a graphical user interface or web-based interface.
- Introduce separate login and authentication for doctors and patients.
- Add appointment scheduling with dates and times.
- Maintain detailed patient medical history.
- Add doctor availability and appointment management.
- Improve billing with invoices and transaction history.
- Add input validation and more robust error handling.

---

**Project Status:** Basic implementation completed. Further improvements are planned.

**Developed independently as a hands-on project to strengthen my Core Java, OOP, JDBC, and MySQL fundamentals.**
