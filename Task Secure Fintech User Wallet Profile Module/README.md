# Secure ATM Account System using Encapsulation

## 📌 Overview

The Secure ATM Account System is a Java-based mini project developed to demonstrate the concept of **Encapsulation**, one of the four pillars of Object-Oriented Programming (OOP).

This project simulates basic ATM operations while protecting sensitive information such as account balance and PIN from unauthorized access.

The system allows users to:

- Check account balance
- Deposit money
- Withdraw money
- Update ATM PIN with validation

---

## 🎯 Objective

The objective of this project is to understand how **Encapsulation (Data Hiding & State Protection)** helps secure sensitive financial information and prevents invalid or unauthorized modifications.

---

## 🛡️ OOP Concept Used: Encapsulation

Encapsulation is the process of hiding an object's internal data and providing controlled access through public methods.

In this project:

- `balance` is declared as `private`
- `pin` is declared as `private`
- Users cannot directly modify these values
- Changes are performed only through methods with proper validation

This ensures better security and maintains data integrity.

---

## 🔒 Why Encapsulation is Important

Without encapsulation, external classes could directly modify sensitive values:

```java
account.balance = -5000;
account.pin = "12";
```

This can lead to:

- Security vulnerabilities
- Invalid account states
- Data corruption
- Difficult debugging

Encapsulation prevents these issues by allowing the object to control its own data.

---

## ⚙️ Features Implemented

### 1. Check Balance
Allows users to safely view their current account balance.

### 2. Deposit Money
Accepts only positive amounts.

Example:

```java
user1.deposit(2000);
```

Negative deposits are rejected.

---

### 3. Withdraw Money
Allows withdrawal only if:

- Amount is positive
- Sufficient balance is available

Example:

```java
user1.withdraw(3000);
```

---

### 4. PIN Update with Validation
PIN can only be updated if it contains exactly four digits.

Exa
## 📄 Files Description

### ATMAccount.java
Contains:

- Private variables
- Constructor
- Getter method
- Deposit method
- Withdraw method
- PIN validation method

### Main.java
Contains:

- Object creation
- Method calls
- Example transactions
- Demonstration of encapsulation and validation

---

## 💡 Real-World Analogy

An ATM machine protects your money and PIN from direct access.

Customers cannot open the ATM machine and manually change their balance. Instead, they interact through secure operations like:

- Deposit
- Withdrawal
- PIN change

Similarly, Encapsulation hides sensitive data and allows access only through controlled methods.

---

## 🧪 Sample Operations Performed

- Initial Balance = ₹10000
- Deposit ₹2000
- Reject Deposit ₹-500
- Withdraw ₹3000
- Reject Withdrawal ₹15000
- Update PIN to 5678
- Reject invalid PIN 12

---

## 📚 Concepts Covered

- Classes and Objects
- Constructors
- Methods
- Access Modifiers
- Encapsulation
- Data Hiding
- State Protection
- Input Validation
- Business Logic

---

## 🚀 Conclusion

This project demonstrates how Encapsulation helps protect sensitive financial information by restricting direct access and enforcing validation through public methods. It improves security, reliability, and maintainability of software systems.