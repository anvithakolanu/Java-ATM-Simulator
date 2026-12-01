# Java ATM Simulator

## Overview

A console-based ATM Simulator developed using Java that simulates basic banking operations, PIN authentication, transaction validation and account balance management.

## Features

- PIN authentication with a maximum of three attempts.
- Account balance enquiry.
- Cash deposit and withdrawal.
- Minimum balance requirement of Rs. 500.
- Transactions in multiples of Rs. 100.
- Insufficient balance validation.
- Session withdrawal limit of Rs. 20,000.
- Successful transaction tracking.
- Session summary upon exit.

## Technologies Used

- Java
- Scanner class
- Conditional statements
- Switch statements
- Looping statements

## Getting Started

### Prerequisites

Java Development Kit (JDK) 17 or later.

### Compile and Run

    javac ATMSimulator.java
    java ATMSimulator

## Default Account Details

| Parameter | Value |
|---|---|
| Demo PIN | 1234 |
| Initial balance | Rs. 40,000 |
| Minimum balance | Rs. 500 |
| Session withdrawal limit | Rs. 20,000 |

## Sample Output

    Enter your PIN: 1234
    Authentication successful!

    Menu:
    1. Balance enquiry
    2. Deposit
    3. Withdraw
    4. Exit

    Enter choice: 1
    Available balance: 40000.0

## Learning Outcomes

- Implementing interactive console applications.
- Applying conditional statements and loops to real-world problems.
- Managing transaction data.
- Validating user transactions.
- Debugging and improving program logic.

## Current Limitations

- Account data resets when the application restarts.
- PIN authentication uses a hardcoded demonstration PIN.
- Non-numeric input handling is not implemented.
- Monetary calculations use the double data type.

## Future Enhancements

- Multiple user accounts.
- Transaction history.
- Exception handling.
- Object-oriented implementation.
- Database integration.
- Improved monetary precision.

## Purpose

This project was developed for educational purposes to strengthen Java fundamentals and practical problem-solving skills.