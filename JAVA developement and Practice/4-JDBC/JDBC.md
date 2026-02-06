# Java Database Connectivity (JDBC)

**JDBC** is a Java API used to connect and execute queries with a database. It acts as an abstraction layer between your Java application and the database.

---

## 📑 Core Concepts

### 1. What is an API?
An **Application Programming Interface (API)** is a collection of classes and interfaces that enables two software components to communicate with each other.

### 2. Why JDBC over ODBC?
Before JDBC, **ODBC (Open Database Connectivity)** was used. However, Java developers shifted to JDBC for several reasons:

| Feature | ODBC | JDBC |
| :--- | :--- | :--- |
| **Language** | Written in C | Written in Java |
| **Platform** | Platform Dependent | Platform Independent |
| **Security** | Less Secure | Highly Secure |

---

## 🚀 6 Steps to Connectivity

Follow these steps to establish a connection and interact with a database:
-->implimenttion "E:\programming Practice\java\JAVA developement and Practice\4-JDBC\JDBC1\src\Main.java"

### 1. Import Required Packages
To use JDBC classes, you must import the `java.sql` package.
```java
import java.sql.*;
```
### 2. Load the Driver
You need to register the driver class. For MySQL, use:

Class Name:
```
com.mysql.cj.jdbc.Driver
```
### 3. Create a Connection
Establish a physical connection with the database.

Java
```
Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_name", "user", "password");
```
### 4. Create a Statement
Create a statement object to carry your SQL query to the database.

Java
```
Statement stmt = con.createStatement();
```
### 5. Execute Queries
There are two primary methods used for execution:

    1. executeQuery(sql):
        Used for SELECT queries. - Returns a ResultSet object.

    2. executeUpdate(sql):
        I. Used for DML (Data Manipulation Language) like INSERT, UPDATE, DELETE.

        II. Used for DDL (Data Definition Language) like CREATE, ALTER, DROP.

Returns an integer representing the number of rows affected.

### 6. Close Connection
Always close the connection to release database resources.

Java
```
con.close();
```

PreparedStatement -> a PreparedStatement is a pre-compiled SQL statement. it is a subinterface of Statement. Prepare Statement object have some useful additional featurs than Statement objects. Instead of hard coding queries. preparedStatement object provides a feacher to execute a parameterized query.

