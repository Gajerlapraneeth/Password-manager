# 🔐 Password Manager Project

A simple Password Manager application developed using Java and MySQL.  
This project allows users to securely store and manage website credentials.

---

# 📌 Features

✅ User Login  
✅ Add Passwords  
✅ View Saved Passwords  
✅ MySQL Database Connectivity  
✅ Simple Java GUI  
✅ JDBC Integration  

---

# 🛠️ Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- OOP Concepts

---

# 📂 Project Structure

```text
PasswordManager/
│
├── Main.java
├── Login.java
├── Dashboard.java
├── AddPassword.java
├── ViewPassword.java
├── DBConnection.java
│
├── database/
│   └── password_manager.sql
│
└── lib/
    └── mysql-connector.jar
```

---

# 🔗 File Description

| File Name | Description |
|---|---|
| Main.java | Starts the application |
| Login.java | Handles user login |
| Dashboard.java | Main dashboard after login |
| AddPassword.java | Adds new passwords |
| ViewPassword.java | Displays saved passwords |
| DBConnection.java | Connects Java with MySQL |

---

# 🗄️ Database Setup

## Create Database

```sql
CREATE DATABASE password_manager;
```

---

## Create Table

```sql
USE password_manager;

CREATE TABLE passwords(
    id INT PRIMARY KEY AUTO_INCREMENT,
    website VARCHAR(100),
    username VARCHAR(100),
    password VARCHAR(100)
);
```

---

# ⚙️ Database Connection

Update database credentials inside:

```text
DBConnection.java
```

Example:

```java
String url = "jdbc:mysql://localhost:3306/password_manager";
String user = "root";
String password = "1234";
```

---

# ▶️ How to Run

## 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/password-manager.git
```

---

## 2️⃣ Open Project

Open project in:
- Eclipse
- IntelliJ IDEA
- NetBeans

---

## 3️⃣ Add MySQL Connector JAR

Add:

```text
mysql-connector-j.jar
```

to project libraries.

---

## 4️⃣ Run Main.java

Start application using:

```text
Main.java
```

---

# 🔄 Project Flow

```text
Main.java
   ↓
Login.java
   ↓
Dashboard.java
   ↓
Add / View Passwords
   ↓
MySQL Database
```

---

# 🎯 Future Enhancements

- Password Encryption
- User Registration
- Password Generator
- Search Feature
- Cloud Database Hosting

---

# 👨‍💻 Author

Gajerla Praneeth

---

# ⭐ GitHub

If you like this project, give it a ⭐ on GitHub.