# Library Spring 📚

A professional and modular Library Management System built with **Java Spring Boot**. This project demonstrates the practical application of software engineering principles, MVC architecture, and the implementation of fundamental data structures in a real-world scenario.

---

## 🚀 Overview

The **Library Spring** is a full-stack web application designed to streamline library operations. It manages book catalogs, member registrations, book issue/return workflows, and automated fine calculations. 

Built with a focus on modern software engineering practices, it leverages **Spring Data JPA** for robust persistence and **H2 Database** for efficient data management.

## 🛠️ Technology Stack

- **Backend:** Java 17, Spring Boot 3.2.0, Spring Data JPA
- **Database:** H2 (In-Memory)
- **Frontend:** Thymeleaf, Bootstrap 5, HTML5, CSS3
- **Build Tool:** Maven

---

## ✨ Features

### 📖 Book Management
- Full CRUD (Create, Read, Update, Delete) operations for books.
- Track ISBN, Title, Author, Category, and available copies.
- Efficient searching by title.

### 👥 Member Management
- Register and manage library members.
- Track borrower details and current book counts.
- Member profile updates and management.

### 📥 Checkout System
- **FIFO Request Processing:** Checkout requests are processed sequentially.
- Automated availability checks before processing.
- Real-time updates to book stock and member status.

### 💸 Issue & Return
- Automated due date calculation (14-day period).
- **Fine System:** Automatic calculation of overdue fines (Rs. 10 per day).
- Detailed issue history and active borrowing tracking.

### 📊 Dashboard
- Real-time statistics on total books, members, and active issues.
- Quick access to pending checkout requests.

---

## 🏗️ Technical Architecture

The project follows the standard **MVC (Model-View-Controller)** pattern for clean separation of concerns:

- **Controllers:** Handle HTTP requests and UI routing.
- **Services:** Implement business logic and data processing.
- **Repositories:** Interface with Spring Data JPA for persistence.
- **Models:** Define the core entities (Book, Member, IssuedBook, CheckoutRequest).

---

## 📂 Project Structure

```bash
library-management-system/
├── src/main/java/com/library/
│   ├── controller/      # Web Controllers
│   ├── service/         # Business Logic
│   ├── repository/      # JPA Data Access
│   └── model/           # Entity Classes
├── src/main/resources/
│   ├── templates/       # Thymeleaf HTML Templates
│   ├── static/          # CSS/JS Assets
│   └── data.sql         # Seed Data
└── pom.xml              # Maven Configuration
```

---

## 🚦 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Run Locally
1. Clone the repository:
   ```bash
   git clone https://github.com/shuja-tech/LibrarySpring-refactor.git
   ```
2. Navigate to the project directory:
   ```bash
   cd LibrarySpring-refactor
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Access the dashboard:
   Open `http://localhost:5000` in your browser.

---

## 📝 License
This project was developed for the SSUET Software Engineering DSA Lab (Fall 2025).

**Developed by:** Shuja (shuja-tech)
