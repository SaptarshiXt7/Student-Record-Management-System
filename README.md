# Student Record Management System

A menu-driven console application built with Core Java. It supports the basic operations needed to maintain student records and stores data locally in a CSV file.

## Features

- Add a student record
- View all saved records, sorted by student ID
- Search by student ID, name, course, or email
- Update an existing record
- Delete a record by student ID
- Validate required fields, semester range, email format, and duplicate IDs or email addresses
- Persist records between runs using a UTF-8 CSV file

## Technology

- **Language:** Java
- **JDK:** 17 or later
- **Storage:** Local CSV file
- **Dependencies:** Java standard library only

## Project structure

```text
Student-Record-Management-System/
├── data/students.csv
├── docs/
│   ├── INTERVIEW_NOTES.md
│   └── PROJECT_REPORT.md
├── scripts/smoke-test.sh
├── src/main/java/com/example/studentmanagement/
│   ├── CsvStudentRepository.java
│   ├── Main.java
│   ├── Student.java
│   ├── StudentRepository.java
│   └── StudentService.java
├── .gitignore
├── run.bat
└── run.sh
```

## Run the application

Install JDK 17 or later and make sure `java` and `javac` are available from your terminal.

### Windows

Open Command Prompt in the project folder and run:

```bat
run.bat
```

### macOS / Linux

Open a terminal in the project folder and run:

```bash
bash run.sh
```

The application creates `data/students.csv` if it does not exist. Back up this file before moving or deleting the project folder.

## Class responsibilities

| Class | Responsibility |
|---|---|
| `Student` | Holds a student's ID, name, course, semester, and email. |
| `StudentRepository` | Defines the storage operations used by the application. |
| `CsvStudentRepository` | Reads and writes student records in CSV format. |
| `StudentService` | Applies validation, duplicate checks, search, and record-management rules. |
| `Main` | Displays the menu, accepts console input, and calls the service layer. |

## Documentation

- [Project report](docs/PROJECT_REPORT.md)
- [Interview preparation notes](docs/INTERVIEW_NOTES.md)

## Verification

Compile the project and run the smoke-test script on macOS/Linux:

```bash
bash scripts/smoke-test.sh
```

The script compiles the source code in a temporary directory and exercises the add, view, search, update, delete, and persistence flows without changing the sample CSV in the repository.

## Scope and limitations

This is a learning project intended for local, single-user use. It does not include authentication, role-based access, a shared database, or production-grade security. Do not use real or sensitive student information when testing.

No open-source license is included. All rights remain with the repository owner unless a license is added separately.
