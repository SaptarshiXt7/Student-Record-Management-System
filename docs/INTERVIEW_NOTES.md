# Quick Project Explanation

Use these notes to study the project. Explain it in your own words and only describe it as your work if you have actually run it, understood it, and are comfortable answering questions about it.

## A Simple 30-Second Explanation

"This is a console-based Student Record Management System built with Core Java. It allows a user to add, view, search, update and delete student records. I separated the code into classes for the student model, business rules and data storage. The application uses a repository interface, with a CSV-file implementation for saving records locally. I also added validation for student IDs, semester values and email addresses. I used CSV storage to keep the project simple to run without setting up a database."

## Common Follow-up Questions

### 1. Why did you use an interface for the repository?

It separates storage operations from the rest of the program. If the project later uses MySQL, a different repository implementation can be added without changing the service layer much.

### 2. How does the application keep data after it closes?

The repository reads records from `data/students.csv` and writes changes back to the same file. The file remains on disk after the program exits.

### 3. Which object-oriented concepts are used?

Encapsulation is used in the `Student` class through private fields and methods. Abstraction is used through the `StudentRepository` interface. The application is also divided into classes with separate responsibilities.

### 4. What validation is included?

The ID must be positive and unique, the name and course cannot be blank, the semester must be from 1 to 8, and the email must have a basic valid format and be unique.

### 5. What would you improve next?

I would add a relational database using JDBC, login and role-based access, automated unit tests, and a graphical or web interface.

## Run It Before an Interview

- Windows: run `run.bat` from the project folder.
- macOS/Linux: run `bash run.sh` from the project folder.
- Try adding one record, searching for it, updating it, closing the program and reopening it to verify that the record remains saved.
