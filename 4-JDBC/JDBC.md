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
-->implimenttion "E:\programming Practice\java\JAVA developement and Practice\4-JDBC\src\JDBCConnection.java"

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

## PreparedStatement
a PreparedStatement is a pre-compiled SQL statement. it is a subinterface of Statement. Prepare Statement object have some useful additional featurs than Statement objects. Instead of hard coding queries. preparedStatement object provides a feacher to execute a parameterized query.

whene PreparedStatement is created, the SQL query is passed as a parameter. this Prepared Statement contains a pre-compliled SQl query. so whene the PreparedStatement is executed, DBMS can just run the query instead of first compiling it.

```
setInt(int, int)
setString(int, string)
setFloat(int, float)
setDouble(int, double)
executeUpdate()
executeQuery()
```

An important advantage of PreparedStatement is that they prevent SQL injection attacks.

### SQL Injection
SQL injection is a code injection technique that might destroy your database.

SQL injection is one of the most comman web hacking techniques.

### ResultSet 
ResultSet is an datatype which can strore the relationas 
```
ResultSet rs = stmt.executeQuery();
```
Initialy rs points to Before first row (BFR)
## some important methods of ResultSet

1. Cursor Navigation Methods

    By default, a ResultSet only moves forward. But if you create a Scrollable ResultSet, you get access to these amazing navigation methods:

    ```next()```: Moves the pointer down to the next row. Returns true if a row exists, false if the end is reached.

    ```previous()```: Moves the pointer up to the previous row.

    ```first()```: Jumps straight to the very first row of the table.

    ```last()```: Jumps straight to the very last row.

    ```absolute(int row)```: Jumps to a specific row number. For example, rs.absolute(5) takes you directly to the 5th row.

    ```beforeFirst()```: Pushes the cursor back to the starting point (index 0), right before the first row.

2. Data Extraction (Getter Methods)

    Once your pointer is on a specific row, you need to extract the data from the columns. You can do this by passing either the column index (starts at 1) or the column name (String).
    
    |Method Name|What it does|Example|
    |:--|:--|:--|
    |```getInt()```|Extracts an integer value.|```rs.getInt(1) or rs.getInt("emp_id")```|
    |```getString()```|Extracts text/string value.|```rs.getString(2) or rs.getString("emp_name")```|
    |```getDouble()```|Extracts decimal/float values.|```rs.getDouble("salary")```|
    |```getDate()```|Extracts a SQL Date object.|```rs.getDate("joining_date")```|
    |```getObject()```|Extracts the value as a generic Java Object. Useful when you don't know the exact data type beforehand.|```rs.getObject(3)```|

3. Modifying Data (Updatable ResultSet)

    Normally, we use INSERT, UPDATE, or DELETE SQL queries to change data. But if you create an Updatable ResultSet, you can modify the table directly through Java!

    ```updateString(int columnIndex, String x)```: Updates the value of a specific column in the current row. (There are also updateInt(), updateDouble(), etc.)

    ```updateRow()```: Saves the updates you just made to the actual database.

    ```deleteRow()```: Deletes the current row from the database.

    ```insertRow()```: Inserts a brand new row into the database.

4. Important Utility Methods

    ```getMetaData()```: This is incredibly powerful. It returns a ```ResultSetMetaData``` object, which gives you structural info about the table (like how many columns there are, what their names are, and their data types) without knowing them in advance.

    ```close()```: Closes the ResultSet object and frees up memory and database resources. Always good practice to call this when you are done!

  ---  

# Revisite 

1) load the driver

	method 1 -> ```class.forName("com.mysql.jdbc.Driver");```

	method 2 -> ```DriverManager.registerDriver(new com.mysql.jdbc.Driver());```

2) Create a connection
```
	connection con = DriverManager.getConnection("URL", "USERNAME", "PASSWORD");
```
3) Create query, Statement, PreparedStetement, CallableStatement

eg. 
```
	String q = "SELECT * FROM students";
	
	Stetement stmt = con.createStatement();

	ReasultSet set = stmt.executeQuery(q);
```
4) Process the data
```
	while(set.next()){
		int id = set.getInt("studentID");// you can write column name or number of that coulumn in database
		Stirng name = set.getString("studentName); // dont spell wrong 
	}
```

5) close the connection 
```
	con.close();
```
<img src="jdbc.jpeg" width="800"/>