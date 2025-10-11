# Library Management System

A comprehensive Java-based library management system with MySQL database integration. This application allows librarians to manage books, members, and loan transactions through an intuitive console interface.

## Features

### Book Management
- Add new books to the library
- View all books in the collection
- Search books by title
- View available books for borrowing
- Delete books from the system
- Automatic availability tracking

### Member Management
- Register new library members
- View all registered members
- Search members by name
- Update member information
- Delete member records
- Track member join dates

### Loan Management
- Process book borrowing with custom loan periods
- Handle book returns
- View all active loans
- Track overdue loans
- View loan history by member
- Automatic book availability updates

## Technology Stack

- **Language:** Java 23
- **Build Tool:** Maven 3.9.11
- **Database:** MySQL 8.0
- **JDBC Driver:** MySQL Connector/J 8.2.0
- **Testing:** JUnit Jupiter 5.10.0

## Project Structure

```
LibraryManagementSystem/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── josh/
│   │               ├── Book.java              # Book domain model
│   │               ├── Member.java            # Member domain model
│   │               ├── Loan.java              # Loan domain model
│   │               ├── BookService.java       # Book business logic
│   │               ├── MemberService.java     # Member business logic
│   │               ├── LoanService.java       # Loan business logic
│   │               ├── DatabaseHelper.java    # Database connection utility
│   │               └── LibraryApp.java        # Main application UI
│   └── test/
│       └── java/
│           └── com/
│               └── josh/
├── pom.xml                                    # Maven configuration
└── README.md
```

## Database Schema

### Books Table
```sql
CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(100) NOT NULL,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Members Table
```sql
CREATE TABLE members (
    member_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    join_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Loans Table
```sql
CREATE TABLE loans (
    loan_id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    loan_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);
```

## Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK) 21 or higher**
- **Apache Maven 3.6+**
- **MySQL 8.0+**
- **Git** (for cloning the repository)

## Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/LibraryManagementSystem.git
cd LibraryManagementSystem
```

### 2. Set Up MySQL Database

Start MySQL and create the database:
```bash
mysql -u root -p
```

Then execute:
```sql
CREATE DATABASE librarydb;
USE librarydb;

-- Create tables (use the schema provided above)
```

### 3. Configure Database Connection

Open `src/main/java/com/josh/DatabaseHelper.java` and update the database credentials:
```java
private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

### 4. Build the Project
```bash
mvn clean compile
```

### 5. Run the Application
```bash
mvn exec:java
```

## Usage

When you run the application, you'll see the main menu:

```
╔════════════════════════════════════════╗
║   Library Management System v1.0      ║
╚════════════════════════════════════════╝

═══════════════ MAIN MENU ═══════════════
1. Book Management
2. Member Management
3. Loan Management
4. Exit
═════════════════════════════════════════
Enter your choice:
```

### Example Workflow

1. **Add a Book**
   - Select option 1 (Book Management)
   - Choose "Add New Book"
   - Enter title, author, and ISBN

2. **Register a Member**
   - Select option 2 (Member Management)
   - Choose "Add New Member"
   - Enter name, email, and phone

3. **Borrow a Book**
   - Select option 3 (Loan Management)
   - Choose "Borrow a Book"
   - Enter book ID, member ID, and loan period

4. **Return a Book**
   - Select option 3 (Loan Management)
   - Choose "Return a Book"
   - Enter loan ID

## OOP Principles Demonstrated

This project showcases fundamental Object-Oriented Programming principles:

### Encapsulation
All domain classes (`Book`, `Member`, `Loan`) use **private fields** with **public getters and setters**, hiding internal implementation details and controlling access to data.

```java
public class Book {
    private String title;      // Private - can't be accessed directly
    private String author;
    
    public String getTitle() { // Controlled access
        return title;
    }
    
    public void setTitle(String title) { // Controlled modification
        this.title = title;
    }
}
```

### Abstraction
The **service layer** abstracts complex database operations behind simple, intuitive method calls. The UI layer doesn't need to know SQL or database connection details—it simply calls methods like `bookService.addBook(book)`.

```java
// LibraryApp (UI) doesn't see the complexity
bookService.addBook(book);

// BookService handles SQL, connections, error handling internally
public boolean addBook(Book book) {
    // Complex database logic hidden here
}
```

### Separation of Concerns
The application follows a **three-layer architecture**:
- **Model Layer**: `Book`, `Member`, `Loan` - Define data structure and domain objects
- **Service Layer**: `BookService`, `MemberService`, `LoanService` - Implement business logic and database operations
- **UI Layer**: `LibraryApp` - Handle user interaction and display

Each layer has a distinct responsibility, making the code maintainable, testable, and easy to extend.

### Single Responsibility Principle
Each class has **one clear purpose**:
- `BookService` → Manages books only
- `MemberService` → Manages members only  
- `LoanService` → Coordinates borrowing and returns
- `DatabaseHelper` → Manages database connections only

This makes the codebase easier to understand, test, and modify.

### Method Overloading (Polymorphism)
Domain classes demonstrate **compile-time polymorphism** through multiple constructors:

```java
public Book() { }  // Default constructor

public Book(String title, String author, String isbn) { 
    // Constructor for creating new books
}

public Book(int bookId, String title, String author, String isbn, 
            boolean available, LocalDateTime createdAt) { 
    // Constructor for loading from database
}
```

## Key Design Patterns

### Service Layer Pattern
Business logic is separated into dedicated service classes:
- `BookService` - Handles all book operations
- `MemberService` - Handles all member operations
- `LoanService` - Coordinates book borrowing and returns

### Repository Pattern
Database operations are abstracted through service methods with clean interfaces.

### Singleton Connection Helper
`DatabaseHelper` provides centralized database connection management.

### Data Transfer Objects (DTOs)
Domain models (`Book`, `Member`, `Loan`) represent database entities as Java objects.

## Development

### Running Tests
```bash
mvn test
```

### Building JAR File
```bash
mvn package
```

The executable JAR will be created in the `target/` directory.

### Database Connection Testing
To test database connectivity:
```bash
mvn exec:java -Dexec.mainClass="com.josh.DatabaseTest"
```

## Future Enhancements

- [ ] Add fine calculation for overdue books
- [ ] Implement user authentication and roles
- [ ] Add book reservation system
- [ ] Generate reports (most borrowed books, active members, etc.)
- [ ] Add email notifications for due dates
- [ ] Implement book categories and genres
- [ ] Create a graphical user interface (GUI)
- [ ] Add barcode scanning support
- [ ] Export data to CSV/PDF

## Troubleshooting

### MySQL Connection Issues
If you encounter connection errors:
1. Verify MySQL is running: `mysql -u root -p`
2. Check database exists: `SHOW DATABASES;`
3. Confirm credentials in `DatabaseHelper.java`
4. Ensure MySQL connector dependency is in `pom.xml`

### Maven Build Failures
```bash
# Clean and rebuild
mvn clean install

# Force update dependencies
mvn clean install -U
```

### Class Not Found Errors
Ensure files are in correct directory: `src/main/java/com/josh/`

