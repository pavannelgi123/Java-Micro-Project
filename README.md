login-attempt-manager-62

Micro project on Login Attempt Manager

Login Attempt Manager

OOP with Java – Micro-Project

Course Code: 1BCS302
Project Title: Login Attempt Manager
Problem Number: 62
Difficulty Level: Easy

---

1. Team Details

Name| USN| Roll No.| GitHub Username
Pavan| 2BL25CS073| 68| pavannelgi123

GitHub Repository: https://github.com/pavannelgi123/Java-Micro-Project

---

2. Problem Statement

The objective of this project is to develop a Java application that demonstrates Exception Handling, Custom Exceptions, and Nested Try-Catch-Finally blocks.

The program implements a login system that allows a maximum of three login attempts. If the user enters incorrect credentials three times, the account gets locked by throwing a custom "AccountLockedException".

The program performs the following operations:

1. Accepts username and password from the user.
2. Validates the entered login credentials.
3. Allows a maximum of three login attempts.
4. Throws "InvalidCredentialsException" when incorrect credentials are entered.
5. Throws "AccountLockedException" after three failed attempts.
6. Uses a nested try-catch-finally structure to handle exceptions.
7. Ensures that the session log is always closed using the finally block.

The project demonstrates how Java handles program flow using exception handling and resource cleanup.

---

3. Objectives

- To understand exception handling in Java.
- To create custom exception classes.
- To use "try", "catch", "finally", "throw" and "throws".
- To understand nested try-catch-finally blocks.
- To implement a maximum login attempt limit.
- To demonstrate inheritance using custom exceptions.
- To understand resource management using the finally block.

---

4. Concepts Used

Concept| Description| Implemented In
Exception Handling| Handling errors using try-catch blocks.| LoginAttemptManager.java
Custom Exceptions| Creating user-defined exceptions by extending Exception.| AccountLockedException, InvalidCredentialsException
Nested Try Blocks| Using a try block inside another try block.| LoginAttemptManager.java
Finally Block| Executes cleanup code whether login succeeds or fails.| Session log cleanup
Inheritance| Custom exception classes extend the Exception class.| Exception classes
Encapsulation| Using private fields, constructors and getters.| SessionLog, LoginManager
Control Flow| Using while loops, if conditions and counters.| LoginManager
Scanner| Accepting username and password from the user.| LoginAttemptManager.java

---

5. Project Structure

Login-Attempt-Manager/
│
├── README.md
│
├── src/
│   └── LoginAttemptManager.java
│
├── output/
│   └── output.txt
│
├── .gitignore
│
└── 

---

6. Description of Java Classes

LoginAttemptManager.java

This is the main Java file of the project.

Responsibilities:

- Accepts username and password.
- Controls the login process.
- Handles exceptions.
- Displays login success or failure messages.
- Ensures that the session log is closed.

Custom Exception Classes

- "AccountLockedException" – Thrown when the maximum number of failed login attempts is reached.
- "InvalidCredentialsException" – Thrown when the username or password is incorrect.

Other Classes

- "SessionLog" – Records login events and manages the session log resource.
- "LoginManager" – Validates login credentials and counts failed attempts.

---

7. Algorithm

1. Start the program.
2. Create the LoginManager object and initialize the maximum attempts to 3.
3. Open the session log.
4. Read the username and password from the user.
5. Check whether the entered credentials are correct.
6. If the credentials are correct, display the login success message.
7. If the credentials are incorrect, increment the failed-attempt counter.
8. If the failed attempts are less than 3, throw "InvalidCredentialsException".
9. If the failed attempts reach 3, throw "AccountLockedException".
10. Handle the exceptions using appropriate catch blocks.
11. Execute the finally block to close the session log.
12. Stop the program.

---

8. How to Compile and Run

Requirements

- Java Development Kit (JDK 8 or higher).
- Visual Studio Code or any Java-supported IDE.
- Windows PowerShell or Command Prompt.

Step 1: Open the project folder

Open the terminal inside the main project directory.

Step 2: Navigate to the src folder

cd src

Step 3: Compile the Java file

javac LoginAttemptManager.java

Step 4: Execute the program

java LoginAttemptManager

Default Login Credentials:

- Username: "admin"
- Password: "java123"

---

9. Sample Input and Expected Output

Test Case 1: Account Locked After Three Failed Attempts

Input:

Username: admin
Password: wrong

Username: root
Password: 123

Username: admin
Password: abc

Expected Output:

[LOG] Session log opened.

[LOG] #1 Failed attempt 1
Error: Wrong username or password. Attempts left: 2

[LOG] #2 Failed attempt 2
Error: Wrong username or password. Attempts left: 1

[LOG] #3 Account locked
LOCKED: Too many failed attempts (3). Account locked.

[LOG] Session log closed (3 entries).

Test Case 2: Successful Login

Input:

Username: admin
Password: bad

Username: admin
Password: java123

Expected Output:

[LOG] Session log opened.

[LOG] #1 Failed attempt 1
Error: Wrong username or password. Attempts left: 2

[LOG] #2 Login successful for user admin
Login successful. Welcome, admin!

[LOG] Session log closed (2 entries).

Test Case 3: Maximum Login Attempts

Expected Output:

LOCKED: Too many failed attempts (3). Account locked.
[LOG] Session log closed (3 entries).

---

10. Features of the Project

- Allows a maximum of three login attempts.
- Validates username and password.
- Uses custom exception classes.
- Demonstrates nested try-catch-finally blocks.
- Locks the account after repeated failed attempts.
- Records login activities using a session log.
- Ensures resource cleanup using the finally block.
- Uses simple and reusable Java classes.

---

11. Conclusion

The Login Attempt Manager project demonstrates the concepts of exception handling and custom exceptions in Java.

Through this project, we learned how to create user-defined exceptions, use nested try-catch-finally blocks, validate login credentials and restrict the number of login attempts.

We also understood the importance of the finally block in ensuring that resources such as session logs are properly closed, whether the login succeeds or fails.

---

12. References

1. Herbert Schildt, Java: The Complete Reference, McGraw-Hill.
2. Class notes and laboratory manual, OOP with Java (1BCS302).

---

Project: Login Attempt Manager
Course: OOP with Java (1BCS302)
GitHub: pavannelgi123
