# Bank Management System

A robust console-based Banking Management System built using Java, JDBC, and MySQL. This project demonstrates Object-Oriented Programming (OOP), JDBC database connectivity, transaction management, DAO design pattern, and clean coding practices.

---

## Project Overview

The JDBC Banking Management System allows users to manage customer bank accounts and perform banking operations through a console interface. The application uses MySQL as the database and JDBC for database connectivity.

The system supports customer account management, deposits, withdrawals, money transfers, balance inquiries, and transaction history tracking while ensuring data consistency through JDBC transaction management.

---

## Features

### Customer Account Management

* Create New Customer Account
* View All Customer Accounts
* Search Customer by Account ID
* Update Customer Information
* Delete Customer Account

### Banking Operations

* Deposit Money
* Withdraw Money
* Transfer Money Between Accounts
* Check Account Balance
* View Transaction History

### Transaction Management

* JDBC Commit and Rollback Support
* Atomic Money Transfer Operations
* Data Consistency and Integrity
* Graceful Exception Handling

### Database Features

* MySQL Database Integration
* PreparedStatement Usage
* Transaction Recording
* Foreign Key Relationships

---

## Technologies Used

| Technology   | Purpose                      |
| ------------ | ---------------------------- |
| Java 17+     | Core Application Development |
| JDBC         | Database Connectivity        |
| MySQL        | Relational Database          |
| Maven        | Dependency Management        |
| OOP          | Software Design              |
| DAO Pattern  | Data Access Layer            |
| Git & GitHub | Version Control              |

---

## Project Architecture

The application follows a layered architecture:

```text
Presentation Layer
        │
        ▼
Service Layer
        │
        ▼
DAO Layer
        │
        ▼
MySQL Database
```

### Layers

#### Presentation Layer

Handles user interaction through the console menu.

#### Service Layer

Contains business logic such as:

* Deposit validation
* Withdrawal validation
* Fund transfer processing
* Transaction management

#### DAO Layer

Responsible for database operations using JDBC.

#### Database Layer

Stores customer and transaction information.

---

## Project Structure

```text
jdbc-banking-system/
│
├── pom.xml
│
├── database.sql
│
├── README.md
│
└── src
    └── main
        └── java
            └── com.bank
                │
                ├── app
                │   └── Main.java
                │
                ├── model
                │   ├── Customer.java
                │   └── Transaction.java
                │
                ├── dao
                │   ├── CustomerDAO.java
                │   └── TransactionDAO.java
                │
                ├── service
                │   └── BankingService.java
                │
                └── util
                    └── DBConnection.java
```

---

## Database Setup

### Step 1: Create Database

```sql
CREATE DATABASE banking_system;
```

### Step 2: Use Database

```sql
USE banking_system;
```

### Step 3: Create Customers Table

```sql
CREATE TABLE customers (
    account_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    balance DECIMAL(12,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Step 4: Create Transactions Table

```sql
CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    account_id INT NOT NULL,
    type VARCHAR(20) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    description VARCHAR(255),
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id)
        REFERENCES customers(account_id)
        ON DELETE CASCADE
);
```

---

## MySQL Configuration

Update database credentials inside:

```java
DBConnection.java
```

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/banking_system";

private static final String USER = "root";

private static final String PASSWORD = "root";
```

Replace with your MySQL username and password.

---

## Maven Dependency

Add the MySQL JDBC Driver dependency to your `pom.xml`.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.2.0</version>
</dependency>
```

---

## How to Run the Application

### Clone Repository

```bash
git clone https://github.com/your-username/jdbc-banking-system.git
```

### Navigate to Project

```bash
cd jdbc-banking-system
```

### Install Dependencies

```bash
mvn clean install
```

### Run Application

```bash
mvn exec:java
```

Or run:

```text
Main.java
```

from your IDE.

---

## Console Menu

```text
========== BANK MENU ==========

1. Create Account
2. View All Accounts
3. Search Account
4. Update Account
5. Delete Account
6. Deposit
7. Withdraw
8. Transfer
9. Check Balance
10. Transaction History
0. Exit
```

---

## Sample Execution

### Create Account

```text
Choice: 1

Name: John Smith
Email: john@gmail.com
Phone: 9876543210
Initial Balance: 10000

Account Created
```

### Deposit

```text
Choice: 6

Account ID: 1
Amount: 5000

Deposit Successful
```

### Withdraw

```text
Choice: 7

Account ID: 1
Amount: 2000

Withdrawal Successful
```

### Transfer Funds

```text
Choice: 8

From Account: 1
To Account: 2
Amount: 3000

Transfer Successful
```

### Transaction History

```text
1 | DEPOSIT | 5000.00 | Amount Deposited
2 | WITHDRAW | 2000.00 | Amount Withdrawn
3 | TRANSFER_OUT | 3000.00 | Transferred To Account 2
```

---

## JDBC Transaction Management

Money transfer operations are implemented using JDBC transaction control.

### Process

1. Disable Auto Commit
2. Debit Sender Account
3. Credit Receiver Account
4. Insert Transaction Records
5. Commit Transaction

If any step fails:

```java
connection.rollback();
```

This guarantees:

* Atomicity
* Consistency
* Reliability

---

## Key Concepts Demonstrated

### Core Java

* Classes and Objects
* Encapsulation
* Constructors
* Collections
* Exception Handling

### JDBC

* Driver Loading
* Connection Management
* PreparedStatement
* ResultSet
* Transactions
* Commit and Rollback

### Design Patterns

* DAO Pattern
* Service Layer Pattern
* Separation of Concerns

### Database Concepts

* CRUD Operations
* Foreign Keys
* Data Integrity
* Relational Design

---

## Future Enhancements

* User Authentication
* Admin Dashboard
* Interest Calculation
* Account Types (Savings/Current)
* Monthly Statements
* Logging Framework Integration
* Unit Testing with JUnit
* REST API using Spring Boot
* Web-Based Interface

---

## Learning Outcomes

This project provides practical experience with:

* Java OOP Design
* JDBC Programming
* MySQL Integration
* Transaction Management
* Layered Architecture
* Enterprise Application Development
* Clean Coding Practices

---

## Author

**Developer:** Sham Johari

**Project:** Bank Management System

**Technology Stack:** Java, JDBC, MySQL

**Version:** 1.0

---

## License

This project is developed for educational and learning purposes.
