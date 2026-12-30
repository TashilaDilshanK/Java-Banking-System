# Console Banking System (Java)

A console-based **Banking Application** built in Java to practice core Object-Oriented Programming (OOP) principles.

## Features
- **Create Account** with unique account number validation and non-negative initial balance check
- **Deposit & Withdraw** with input validation and insufficient balance protection
- **Safe Fund Transfers** between accounts (checks account existence, prevents self-transfer, and verifies withdrawal success before depositing)
- **Check Balance & List All Accounts**

## Concepts Practiced
- **Encapsulation:** Protecting `balance` through private fields and controlled methods (`deposit`, `withdraw`)
- **Collections:** Using `HashMap<String, Account>` for fast account lookups by account number
- **Method Delegation:** Separating responsibilities across `Account`, `BankSystem`, and `Main`
