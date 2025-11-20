# Library Management System

## Overview

The **Library Management System** is a console-based Java application that demonstrates core **Object-Oriented Programming (OOP) principles** including classes, objects, inheritance, polymorphism, and encapsulation. The system simulates real-world library operations, enabling users to manage books and employees, track inventory, and calculate salaries based on employee roles.

This project serves as both a learning tool and a practical implementation of Java fundamentals, OOP concepts, and collections framework—providing a functional workflow for library management operations.

---

## Features

### Employee Management
- Create and manage employees across multiple roles: **Employee**, **Manager**, **Developer**, and **Librarian**
- Role-based privileges and access control
- Dynamic salary calculation based on employee type using polymorphism

### Book Management
- Add new books to the library inventory
- Search for books by title, author, or ISBN
- Delete books from the system
- View complete book listings with availability status

### Inventory Tracking
- Real-time tracking of all books in the library
- Monitor book availability and circulation status
- Maintain accurate inventory records

### Advanced Features
- **Role-Based Access Control**: Managers can manage Librarians and update their salary information
- **Polymorphic Salary Calculation**: Different salary computation logic for each employee role
- **Dynamic Data Storage**: Leverages Java Collections (ArrayList, HashMap) for efficient data management
- **Interactive Console Interface**: User-friendly menu system for seamless operation navigation

---

## Technologies Used

### Core Technologies
- **Java** (Core Java, OOP, Collections Framework)
- **Git & GitHub** for version control and collaboration
- **IntelliJ IDEA** as the development environment

### Object-Oriented Programming Concepts
- **Classes & Objects**: Fundamental building blocks of the application
- **Inheritance**: Hierarchical employee role structure
- **Polymorphism**: Role-specific behavior implementation
- **Encapsulation**: Data hiding and controlled access

### Data Structures
- **ArrayList**: Dynamic arrays for flexible data storage
- **HashMap**: Key-value pairs for efficient data retrieval

---

## Project Structure
```
LibraryManagementSystem/
├── src/
│   ├── models/
│   │   ├── Employee.java
│   │   ├── Manager.java
│   │   ├── Developer.java
│   │   ├── Librarian.java
│   │   └── Book.java
│   ├── services/
│   │   ├── EmployeeService.java
│   │   └── BookService.java
│   └── Main.java
├── README.md
└── .gitignore
```

---

## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Git (for cloning the repository)
- IntelliJ IDEA or any Java IDE (optional)

### Steps to Run

1. **Clone the repository**
```bash
   git clone https://github.com/yourusername/LibraryManagementSystem.git
   cd LibraryManagementSystem
```

2. **Compile the project**
```bash
   javac -d bin src/**/*.java
```

3. **Run the application**
```bash
   java -cp bin Main
```

4. **Follow the on-screen menu** to interact with the system

---

## Usage

Upon running the application, you'll be presented with an interactive menu:
```
=== Library Management System ===
1. Add Employee
2. Add Book
3. Search Book
4. Delete Book
5. List All Books
6. Calculate Employee Salary
7. Manager Operations
8. Exit
```

Select an option by entering the corresponding number and follow the prompts.

---

## Learning Outcomes

This project demonstrates:
- ✅ Practical application of OOP principles in Java
- ✅ Effective use of inheritance hierarchies and polymorphism
- ✅ Working with Java Collections Framework
- ✅ Building console-based interactive applications
- ✅ Code organization and project structure
- ✅ Version control with Git and GitHub

---

## Future Enhancements

- [ ] Implement file-based persistence (save/load data)
- [ ] Add database integration (MySQL/PostgreSQL)
- [ ] Create a graphical user interface (JavaFX/Swing)
- [ ] Implement book borrowing and return functionality
- [ ] Add user authentication and authorization
- [ ] Generate reports and analytics
- [ ] Implement logging and error handling

---

## License

This project is open source and available under the [MIT License](LICENSE).

---

## Contact

 -Ibrahem Sakr
 -email: ibrahem.magdy.sakr@gmail.com 
 -LinkedIn: www.linkedin.com/in/ibrahemmagdy

---

## Acknowledgments

- Inspired by real-world ERP management systems
- Built as a learning project to master Java and OOP concepts
- Thanks to the Java community for excellent documentation and resources