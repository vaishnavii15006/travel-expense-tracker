# Web-Based Travel Expense Tracker

## About the Project

Travel Expense Tracker is a web-based application developed using Spring Boot and MySQL to help users manage and track their travel expenses efficiently.

The system allows users to record expenses, manage receipts, create reports, organize group expenses, and perform currency conversion for international travel. The main goal of this project is to reduce manual expense tracking and provide a simple way to monitor travel spending.

---

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Swagger UI
- REST API

---

## Features

- User Management
  - Add, update, view and delete users

- Expense Management
  - Record travel expenses
  - Categorize expenses
  - Update and delete expenses

- Receipt Management
  - Store receipt details
  - View and manage receipts

- Group Expense Tracking
  - Create groups
  - Manage shared expenses

- Report Management
  - Generate expense reports
  - View report details

- Currency Conversion
  - Convert expenses between different currencies using an external API

- API Documentation
  - Swagger UI support for testing endpoints

---

## Database Tables

The project contains the following main entities:

- User
- Expense
- Group
- Receipt
- Report

---

## How to Run

### Clone the Repository

```bash
git clone https://github.com/vaishnavii15006/travel-expense-tracker.git
```

### Configure Database

Create a MySQL database:

```sql
CREATE DATABASE project;
```

Update the database credentials in:

```properties
application.properties
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will run on:

```text
http://localhost:8080
```

---

## API Testing

Swagger UI can be accessed at:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Learning Outcomes

Through this project, I gained hands-on experience in:

- Building REST APIs using Spring Boot
- Database operations using JPA and Hibernate
- CRUD implementation
- Pagination and custom queries
- API documentation using Swagger
- Integrating third-party APIs
- Backend application development using Java

---

## Future Improvements

- Budget alerts
- Email notifications
- Mobile application support
- Advanced expense analytics
- PDF report generation

---

## Author

Vaishnavi K
