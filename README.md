# 📚 Library Management System (Spring Boot MVC)

A simple Library Management Web Application built using **Spring Boot MVC and Thymeleaf**.

The application allows users to register, login, and manage books using **in-memory storage (ArrayList)** instead of a database.

---

## 🚀 Features

- User Registration
- User Login
- Dashboard
- Add Book
- View All Books
- View Book Details
- Delete Book
- Form Validation
- Global Exception Handling

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring MVC
- Thymeleaf
- Maven
- HTML
- CSS

---

## 📂 Project Structure

```
com.example.librarymanagement
│
├── controller
│   ├── UserController.java
│   └── BookController.java
│
├── model
│   ├── User.java
│   └── Book.java
│
├── service
│   ├── UserService.java
│   └── BookService.java
│
├── exception
│   ├── BookNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── LibraryManagementApplication.java
```

---

## 📸 Application Screenshots

### View Books Page
![View Books](screenshots/view-books.png)

### Book Details Page
![Book Details](screenshots/book-details.png)

### Add Book Page
![Add Book](screenshots/add-book.png)

---

## ⚙️ How to Run

1. Clone the repository

```
git clone https://github.com/yourusername/library-management-springboot.git
```

2. Open the project in **IntelliJ / Eclipse**

3. Run

```
LibrarymanagementApplication.java
```

4. Open browser and navigate to

```
http://localhost:8080/users/register
```

---

## 📌 Note

This project uses **ArrayList as in-memory storage**, so data will reset when the application restarts.