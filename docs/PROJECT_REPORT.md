# Student Record Management System
## Project Report

**Project type:** Console-based application  
**Language:** Core Java  
**Required JDK:** 17 or later  
**Storage:** Local UTF-8 CSV file

---

## 1. Project Overview

The Student Record Management System is a small Java console application for maintaining basic student information. It provides a menu through which a user can add a record, view saved records, search for a student, update details, or remove a record. The application stores information in a local CSV file, so records remain available after the program is closed and opened again.

### Objectives

- Provide a clear menu for common student-record operations.
- Keep each record identifiable through a unique student ID.
- Allow records to be searched and updated without editing the data file manually.
- Retain records between application sessions using file handling.
- Validate user input and display understandable error messages.

## 2. Main Features

| Feature | Description |
|---|---|
| Add student | Save a new record with ID, name, course, semester, and email. |
| View records | Display all saved records in a readable table, sorted by ID. |
| Search | Find records using student ID, name, course, or email. |
| Update | Edit the details of an existing student without changing the ID. |
| Delete | Remove a record by entering its student ID. |
| Data persistence | Read from and write to a local CSV file. |
| Input validation | Check required values, semester range, email format, and duplicate entries. |

## 3. Application Design

The application separates user interaction, application rules, and file storage.

```text
Main (menu and input)
        |
        v
StudentService (validation and rules)
        |
        v
StudentRepository (storage contract)
        |
        v
CsvStudentRepository (file operations)
        |
        v
data/students.csv (saved records)
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Student` | Represents a student with ID, name, course, semester, and email fields. |
| `StudentRepository` | Defines the operations required for reading, adding, updating, and deleting records. |
| `CsvStudentRepository` | Implements the repository interface and performs CSV file operations. |
| `StudentService` | Contains validation rules, duplicate checks, search logic, and record-management operations. |
| `Main` | Displays the console menu, accepts user input, and calls the service methods. |

### Data Fields

| Field | Type | Purpose |
|---|---|---|
| id | Integer | Unique identifier for a student |
| name | Text | Student name |
| course | Text | Course or programme name |
| semester | Integer | Current semester (1 to 8) |
| email | Text | Contact email; duplicate email addresses are not allowed |

CSV was selected to keep the project lightweight and easy to run. Values containing commas or quotes are escaped when written and parsed when read.

## 4. Java Concepts Applied

| Java concept | Application |
|---|---|
| Classes and objects | Model and service classes represent separate parts of the application. |
| Encapsulation | Student fields are private and accessed through methods. |
| Abstraction | The repository interface hides CSV implementation details from the service. |
| Interface-based design | The service depends on the repository interface. |
| Collections | Lists are used to work with records loaded from the CSV file. |
| Exception handling | File and input-validation errors are handled with readable messages. |
| File handling | The NIO Files API reads and writes UTF-8 data. |
| Streams and lambdas | Stream operations are used for filtering and sorting records. |

## 5. Validation Rules

- Student ID must be a positive whole number and must be unique.
- Name and course cannot be blank.
- Semester must be between 1 and 8.
- Email must follow a basic email format and must be unique.
- Search text cannot be empty.

## 6. Running the Application

Install JDK 17 or later. No third-party libraries or database installation are required.

### Windows

Run from Command Prompt in the project folder:

```bat
run.bat
```

### macOS / Linux

Run in a terminal:

```bash
bash run.sh
```

### Menu Options

| Option | Action |
|---|---|
| 1 | Add student |
| 2 | View all students |
| 3 | Search student |
| 4 | Update student |
| 5 | Delete student |
| 0 | Exit |

## 7. Verification

The project was compiled with JDK 21 and exercised through scripted console input. The smoke test checks compilation, add, view, search, update, delete, and persistence between application runs.

Run the test on macOS/Linux:

```bash
bash scripts/smoke-test.sh
```

Expected result:

```text
PASS: compile, add, persistence, view, search, update, and delete smoke checks.
```

## 8. Limitations and Future Improvements

The current version is intended for local, single-user use. It does not include authentication, role-based access, a shared database, an audit history, or a graphical interface.

Possible future enhancements include:
- Connect to MySQL or PostgreSQL using JDBC.
- Add login and role-based access.
- Build a graphical interface using JavaFX or a web interface using Spring Boot.
- Add marks, attendance, course registration, and report-generation modules.
- Introduce unit tests and detailed logging.

## 9. Conclusion

The Student Record Management System demonstrates how Core Java can be used to build a practical, menu-driven application. It brings together object-oriented design, interfaces, collections, validation, exception handling, and file persistence in one small solution. The separation between the console interface, service layer, and repository also provides a straightforward path for adding a database or a different user interface later.

**Project summary:** A Core Java console application that performs basic student record management and saves records locally in CSV format.
