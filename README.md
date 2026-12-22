# Login Attempt Manager

## 1. About the Project

The **Login Attempt Manager** is a console-based Java mini project that allows only a fixed number of login tries (3). The user enters a username and password repeatedly until the login succeeds. After too many failures, a custom `AccountLockedException` is thrown and the account is locked.

A nested `try` block is used so that the session log (a resource) is always closed, whether the login succeeds or fails.

| Detail | Information |
| ------ | ----------- |
| Course | OOP with Java |
| Course Code | 1BCS302 |
| Project Title | Login Attempt Manager |
| Problem Number | 62 |
| College | BLDEA's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur |

---

## 2. Objectives

- To create custom exception classes (`AccountLockedException` and `InvalidCredentialsException`) by extending `Exception`.
- To use a nested try-catch-finally structure so the session log is always cleaned up, even when login fails.
- To apply control flow (while loop, if conditions, counters) to limit the number of login attempts.

---

## 3. Student Details

| Detail | Information |
| ------ | ----------- |
| Name | Pavan |
| USN | 2BL25CS073 |
| Roll No. | 68 |
| Class | 3rd Semester - A |
| Batch | A2 |
| Course Coordinator | Prof. Pratap Solapur |

---

## 4. Concepts Used

- Exception handling: `try`, `catch`, `finally`, `throw` and `throws`
- Nested try blocks (outer try for the resource, inner try for each attempt)
- Custom (user-defined) exceptions using inheritance (`extends Exception`)
- Classes, objects and encapsulation (private fields, constructor, getter)
- Control flow: `while` loop, `if` statements and a failed-attempt counter
- `Scanner` for console input

---

## 5. Project Structure

```text
Login-Attempt-Manager/
│
├── src/
│   └── LoginAttemptManager.java
│
├── output/
│   └── output.txt
│
├── .gitignore
└── README.md
```

---

## 6. System Design / Logic

| Class | Purpose |
| ----- | ------- |
| `AccountLockedException` | Custom checked exception thrown when the account is locked |
| `InvalidCredentialsException` | Custom checked exception thrown for a wrong username or password |
| `SessionLog` | Represents a resource: the constructor opens it, `write()` records an event and `close()` closes it |
| `LoginManager` | Checks the username and password and counts failed attempts (maximum 3) |
| `LoginAttemptManager` | Contains `main()`; the outer try guards the log and the inner try handles one attempt |

`AccountLockedException` is not caught by the inner try, so it passes to the outer catch, which reports the lock. The `finally` block then always closes the session log.

---

## 7. Algorithm

1. Start the program, create the `LoginManager` (maximum 3 attempts) and open the session log.
2. Enter the outer try block and start a loop that runs until the login is successful.
3. In the inner try block, read the username and password.
4. Call `login()`. If the credentials match, log the success and exit the loop.
5. If they do not match, increment the failed-attempt counter.
6. If the counter is less than 3, throw `InvalidCredentialsException`; the inner catch prints the attempts left and the loop repeats.
7. If the counter reaches 3, throw `AccountLockedException`; the outer catch prints that the account is locked.
8. The `finally` block always closes the session log, then the program stops.

---

## 8. How to Compile and Run

### Requirements

- Java Development Kit (JDK 8 or higher)
- Visual Studio Code or any Java-supported IDE
- Command Prompt, PowerShell or Terminal

### Steps

```bash
# 1. Go to the src folder
cd src

# 2. Compile the program
javac LoginAttemptManager.java

# 3. Run the program
java LoginAttemptManager
```

The correct login is **Username:** `admin` and **Password:** `java123`.

---

## 9. Sample Input and Output

### Run 1 - Account gets locked

```text
[LOG] Session log opened.

Username: admin
Password: wrong
[LOG] #1 Failed attempt 1
Error: Wrong username or password. Attempts left: 2

Username: root
Password: 123
[LOG] #2 Failed attempt 2
Error: Wrong username or password. Attempts left: 1

Username: admin
Password: abc
[LOG] #3 Account locked
LOCKED: Too many failed attempts (3). Account locked.
[LOG] Session log closed (3 entries).
```

### Run 2 - Login succeeds on the second attempt

```text
[LOG] Session log opened.

Username: admin
Password: bad
[LOG] #1 Failed attempt 1
Error: Wrong username or password. Attempts left: 2

Username: admin
Password: java123
[LOG] #2 Login successful for user admin
Login successful. Welcome, admin!
[LOG] Session log closed (2 entries).
```

In both runs the line `Session log closed` is printed last, which shows that the `finally` block cleans up the resource whether the login succeeds or fails.

---

## 10. Test Cases

| No. | Input / Condition | Expected Output |
| --- | ----------------- | --------------- |
| 1 | Correct username and password on 1st try | Login successful, log closed |
| 2 | 1 wrong attempt, then correct | Attempts left: 2, then login successful |
| 3 | 2 wrong attempts, then correct (boundary) | Attempts left: 2, 1, then login successful |
| 4 | 3 wrong attempts in a row | `AccountLockedException`, account locked |
| 5 | Correct username, wrong password | Invalid credentials, attempts left shown |
| 6 | Wrong username, correct password | Invalid credentials, attempts left shown |
| 7 | Empty username and password | Counted as a failed attempt |
| 8 | Login fails and account locks | Session log still closed (`finally` runs) |

---

## 11. Conclusion

I developed a console-based Login Attempt Manager in Java that allows a fixed number of login tries and locks the account by throwing a custom `AccountLockedException` after too many failures. While building it I practised custom exceptions, nested try-catch-finally blocks and control flow. I also learned that a `finally` block guarantees that a resource such as a session log is always released, even when the login fails.

---

## 12. References

1. Herbert Schildt, *Java: The Complete Reference*, McGraw-Hill.
2. Class notes and lab manual, OOP with Java (1BCS302).

---

**Project:** Login Attempt Manager | **Course:** OOP with Java (1BCS302)
