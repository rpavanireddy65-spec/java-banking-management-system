Java Banking Management System
Project Overview

The Java Banking Management System is a console-based application developed using Java. It allows users to manage bank accounts and perform basic banking operations such as deposits, withdrawals, money transfers, and account statement generation.

The project demonstrates Object-Oriented Programming (OOP) concepts, exception handling, collections, and unit testing using JUnit 5.

Features
Open Savings Account.
Open Current Account.
Deposit money into an account.
Withdraw money from an account.
Transfer money between accounts.
Maintain minimum balance in savings accounts.
Support overdraft facilities in current accounts.
Calculate savings account interest.
Maintain individual transaction history.
Generate account statements.
Handle insufficient funds using a custom exception.
Test banking operations using JUnit 5.
Technologies Used
Java
Object-Oriented Programming
Java Collections Framework
Exception Handling
LocalDateTime API
JUnit 5
Project Structure
text
BankingSystem/
│
├── src/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── CurrentAccount.java
│   ├── Transaction.java
│   ├── Bank.java
│   ├── InsufficientFundsException.java
│   └── Main.java
│
├── test/
│   └── BankTest.java
│
├── README.md
└── test_scienerios.md

Account Types
1. Savings Account
Maintains a minimum balance.
Supports deposits and withdrawals.
Provides interest calculation.
Prevents withdrawals that violate the minimum balance.
2. Current Account
Supports deposits and withdrawals.
Provides an overdraft facility.
Allows withdrawals within the permitted overdraft limit.
Banking Operations
Open Savings Account.
Open Current Account.
Deposit Money.
Withdraw Money.
Transfer Money.
Print Account Statement.
Add Savings Interest.
Exit.
Exception Handling

A custom exception named InsufficientFundsException is implemented to handle withdrawals that exceed the permitted balance or overdraft limit.

Invalid deposit and withdrawal amounts are also handled using IllegalArgumentException.

Transaction History

Each account maintains its own transaction history containing:

Transaction date and time.
Transaction type.
Transaction amount.
Account balance after the transaction.
How to Run
Clone the repository:
bash
git clone https://github.com/your-username/java-banking-management-system.git

Open the project in IntelliJ IDEA, Eclipse, or NetBeans.
Compile the Java source files.
Run Main.java.
Follow the menu displayed in the console.
Running JUnit Tests

Add JUnit 5 to your project.

Run BankTest.java using your IDE's JUnit test runner.

The test class contains 8 test cases covering deposits, withdrawals, overdraft restrictions, and money transfers.

OOP Concepts Used
Abstraction: Account is an abstract class.
Inheritance: SavingsAccount and CurrentAccount inherit Account.
Polymorphism: Both account types implement their own withdrawal logic.
Encapsulation: Account information is managed through class properties and methods.
Exception Handling: Custom exception handles insufficient funds.
Future Enhancements
Add a graphical user interface.
Store account information in a database.
Add customer login and authentication.
Generate downloadable account statements.
Add transaction IDs.
Improve transaction security and concurrency handling.
Author

Java Banking Management System Project.
