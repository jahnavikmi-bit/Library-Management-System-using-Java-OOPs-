# 📚 Library Management System

> A console-based Library Management System built in Java, demonstrating core Object-Oriented Programming (OOP) concepts including Abstraction, Inheritance, Polymorphism, and Encapsulation.

---

## 🚀 Features

### 👤 Admin
- View all books in the catalogue
- Add / Delete books
- Search books by title, author, or genre
- View all borrow orders across users
- Delete all system data

### 📖 Normal User
- Browse & search available books
- Borrow books (auto-generates order with due date)
- View personal borrow history
- Calculate fine for overdue books (₹5/day)
- Return books with fine payment confirmation

---

## 🏗️ Project Structure


```
src/
└── Library/
    ├── User.java          # Abstract base class
    ├── Admin.java         # Extends User — admin privileges
    ├── NormalUser.java    # Extends User — member privileges
    ├── Book.java          # Book entity with copy tracking
    ├── Order.java         # Borrow record with fine calculation
    ├── Database.java      # In-memory data store
    ├── Main.java          # Entry point
    └── package-info.java
```

---

## 🧠 OOP Concepts Used
| Concept | Where Applied |
|---|---|
| **Abstraction** | `User` is abstract; `menu()` is abstract |
| **Inheritance** | `Admin` and `NormalUser` extend `User` |
| **Polymorphism** | `handleMenu()` dispatched by runtime type |
| **Encapsulation** | Private fields with public getters in all classes |

---

## ⚙️ Getting Started

### Prerequisites
- Java 8 or higher
- Eclipse IDE (or any Java IDE)

### Run in Eclipse
1. **File → New → Java Project** → name it `LibraryManagementSystem`
2. Right-click `src` → **New → Package** → name it `Library`
3. Create each class and paste the respective code
4. Right-click `Main.java` → **Run As → Java Application**

### Default Admin Login
```
Phone : 0000000000
Email : admin@lib.com
```

---

## 📋 Sample Flow
 ```
[Start]
  ├── Login → (Admin)     → Add books, view orders, manage users
  └── Register → (User)  → Browse, borrow, return, calculate fine
```

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
