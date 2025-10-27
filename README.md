# 🏦 ATM System with MySQL (Java OOP Project)

A complete console-based ATM project using Java and MySQL database.

## Features
- ✅ Account login with PIN authentication
- ✅ Deposit & Withdraw (₹500 multiples)
- ✅ Mini-statement / Transaction history (last 5 transactions)
- ✅ Persistent storage using MySQL
- ✅ OOP principles: Encapsulation, Classes, Methods

## Database Setup
1. Create a database `atm_db` in MySQL.
2. Create tables `accounts` and `transactions` (see SQL file above).
3. Insert some sample accounts.

## How to Run
1. Open terminal in `src` folder.
2. Compile all Java files:
   ```bash
   cd src
   
   javac *.java
   ```
3. Run main class:
   ```bash
   java ATM
   java -cp ".;mysql-connector.jar" ATM
   ```


## Download MySQL Connector/J

You need the MySQL JDBC driver (Connector/J).
🔗 Download it here:
👉 https://dev.mysql.com/downloads/connector/j/

Choose Platform Independent ZIP

Extract it — inside, you’ll find a file like:

`mysql-connector-j-8.4.0.jar`