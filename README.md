# Barber Management System

A full-stack barber shop management system built with Spring Boot, Spring Data JPA and MySQL.

## Features

* Customer Management

  * Add customer
  * List customers
  * Update customer
  * Delete customer

* Employee Management

  * Add employee
  * List employees
  * Update employee
  * Delete employee

* Operation Management

  * Add operation
  * List operations
  * Update operation
  * Delete operation

* Appointment Management

  * Create appointments
  * List appointments
  * Update appointments
  * Delete appointments

## Technologies

* Java 25
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Bean Validation

## Project Structure

```text
Controller
Service
Repository
Entity
DTO
Exception Handler
```

## Database Relationships

```text
Customer 1 ---- * Appointment
Employee 1 ---- * Appointment
Operation 1 --- * Appointment
```

## Setup

1. Create a MySQL database.
2. Open `application.properties`.
3. Configure your database information.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD_HERE
```

4. Run the application.
5. Open:

```text
http://localhost:8080
```

## Notes

The backend was developed by me using Spring Boot and MySQL.

The frontend interface was generated with the assistance of OpenAI Codex and integrated into the project.

## Screenshots

### Dashboard

![Dashboard](Display Display.png)


### Customers

![Customers](Display Customer.png)

### Employees

![Employees](Display Employee.png)

### Operations

![Operations](Display Operation.png)

### Appointments

![Appointments](Display Appointment.png)
