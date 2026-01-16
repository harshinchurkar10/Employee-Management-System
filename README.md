# Employee Management System

A Java Swing desktop application for managing employee records with SQLite database integration. This application provides a user-friendly interface to perform CRUD operations (Create, Read, Update, Delete) on employee data.

## Features

✅ **Add Employee** - Create new employee records with comprehensive details
✅ **View Employees** - Display all employees in a table format with search functionality
✅ **Update Employee** - Modify existing employee information
✅ **Delete Employee** - Remove employee records from the database
✅ **Print Support** - Print employee data
✅ **Auto-Increment ID** - Unique employee IDs starting from 1
✅ **Data Persistence** - All data stored in SQLite database

## Technology Stack

- **Language**: Java (JDK 17)
- **GUI Framework**: Swing (Java AWT)
- **Database**: SQLite 3.44.0.0
- **Date Picker**: JCalendar 1.4
- **Build System**: Apache Ant
- **Logging**: SLF4J

## Project Structure

```
Employee-Management-System/
├── src/                              # Source Code
│   └── employee/management/system/
│       ├── Home.java                # Main landing page
│       ├── Login.java               # Login screen
│       ├── Splash.java              # Splash screen
│       ├── AddEmployee.java         # Add employee form
│       ├── ViewEmployee.java        # View/search employees
│       ├── UpdateEmployee.java      # Update employee details
│       ├── RemoveEmployee.java      # Delete employee
│       ├── Conn.java                # Database connection
│       └── DbUtils.java             # Database utilities
│
├── build/                           # Compiled classes
│   └── classes/
│
├── lib/                             # External libraries
│   ├── jcalendar.jar
│   ├── sqlite-jdbc.jar
│   ├── slf4j-api.jar
│   └── slf4j-simple.jar
│
├── src/icons/                       # Image assets
│
├── build.xml                        # Ant build configuration
├── manifest.mf                      # JAR manifest
└── README.md                        # This file
```

## Database Schema

### Employee Table

```sql
CREATE TABLE employee (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    fname TEXT,
    dob TEXT,
    salary TEXT,
    address TEXT,
    phone TEXT,
    email TEXT,
    education TEXT,
    designation TEXT,
    aadhar TEXT UNIQUE
)
```

## Installation & Setup

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- 512MB RAM minimum
- Windows, Linux, or macOS

### Steps to Run

1. **Clone the repository**

   ```bash
   git clone https://github.com/YOUR_USERNAME/Employee-Management-System.git
   cd Employee-Management-System
   ```

2. **Run the application**

   **Option 1: Using PowerShell**

   ```powershell
   cd Employee-Management-System
   java -Xmx512m -cp "build/classes;lib/jcalendar.jar;lib/sqlite-jdbc.jar;lib/slf4j-api.jar;lib/slf4j-simple.jar" employee.management.system.Home
   ```

   **Option 2: Using Batch File (Windows)**
   - Double-click `run.bat` if you've created one

3. **Login**
   - Use the login screen to access the application

## Usage Guide

### Adding an Employee

1. Click "Add Employee" button
2. Fill in all required details
3. Select date of birth using the calendar widget
4. Click "Submit" to save

### Viewing Employees

1. Click "View Employee" button
2. View all employees in table format
3. Search by employee ID for specific employee
4. Click print button to print records

### Updating Employee

1. Click "Update Employee" button
2. Select employee ID from dropdown
3. Modify the desired fields
4. Click "Update Details" to save changes

### Deleting Employee

1. Click "Remove Employee" button
2. Select employee ID to delete
3. Confirm deletion
4. Employee record will be removed from database

## Key Classes

| Class                 | Purpose                           |
| --------------------- | --------------------------------- |
| `Home.java`           | Main landing page with navigation |
| `Conn.java`           | Database connection management    |
| `AddEmployee.java`    | Employee registration form        |
| `ViewEmployee.java`   | Employee listing and search       |
| `UpdateEmployee.java` | Edit employee details             |
| `RemoveEmployee.java` | Delete employee records           |

## Database File

- **Location**: `employeemanagementsystem.db` (created automatically)
- **Type**: SQLite 3
- **Auto-created**: Yes (on first run)

## Compilation

To recompile the project:

```bash
cd src
javac -cp "../lib/jcalendar.jar;../lib/sqlite-jdbc.jar;." -d ../build/classes employee/management/system/*.java
```

## System Requirements

| Requirement      | Details                |
| ---------------- | ---------------------- |
| Java Version     | JDK 17 or higher       |
| RAM              | 512MB minimum          |
| Storage          | 50MB                   |
| Operating System | Windows, Linux, macOS  |
| Database Server  | None (SQLite embedded) |

## Improvements Made

✅ Migrated from MySQL to SQLite for easier setup
✅ Fixed data persistence issues
✅ Corrected auto-increment sequence
✅ Added proper error handling
✅ Implemented SLF4J logging
✅ Cleaned up project structure

## License

This project is open source and available under the MIT License.

## Author

Developed as an Employee Management System for educational and business purposes.

## Contact & Support

For issues, questions, or suggestions, please open an issue on the GitHub repository.

## Changelog

### Version 1.0 (Current)

- Initial release
- Full CRUD functionality
- SQLite database integration
- GUI with Swing framework
- Auto-increment employee ID system
- Print functionality

---

**Happy Managing! 🎉**
