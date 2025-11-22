# Library Management System

## Overview
A comprehensive Library Management System built with Java Spring Boot, implementing custom data structures as required by the SSUET Software Engineering Lab Project Guidelines (Fall 2025).

**Date Created:** November 22, 2025  
**Technology Stack:** Java 17, Spring Boot 3.2.0, Maven, Thymeleaf, Bootstrap 5

## Project Purpose
This project demonstrates the practical implementation of fundamental data structures (HashMap, Queue, Binary Search Tree, ArrayList) in a real-world library management application. The system manages books, members, checkout requests, and book issues with automated fine calculation.

## Features Implemented

### 1. Book Management (HashMap + Binary Search Tree)
- Add new books with ISBN, title, author, category, and copy information
- Search books by title using Binary Search Tree for efficient lookup
- Update book details and available copies
- Delete books from the catalog
- View complete book catalog with availability status

### 2. Member Management (ArrayList)
- Register new library members with unique member IDs
- Store member information: name, email, phone, join date
- Track borrowed books count per member
- Update member information
- Delete members from the system

### 3. Checkout Queue System (Queue)
- Create checkout requests and add them to a FIFO queue
- Process checkout requests in order
- Automatically issue books when processed
- Update book availability and member borrowing count

### 4. Book Issue & Return System
- Track all issued books with issue ID, dates, and status
- Calculate due dates (14 days from issue)
- Automated fine calculation (Rs. 10 per day overdue)
- Return books and calculate fines
- View active issues and complete history

### 5. Dashboard
- Real-time statistics: total books, available books, total members
- Pending checkout requests and active issues count
- Quick action buttons for common operations

## Data Structures Implementation

### 1. CustomHashMap<K, V>
**Purpose:** Fast O(1) book catalog lookup by ISBN  
**Location:** `src/main/java/com/library/datastructures/CustomHashMap.java`
- Uses array of linked lists for collision handling
- Dynamic resizing with 0.75 load factor
- Implements put, get, remove, containsKey operations

### 2. CustomQueue<T>
**Purpose:** FIFO checkout request management  
**Location:** `src/main/java/com/library/datastructures/CustomQueue.java`
- Linked list-based implementation
- Enqueue, dequeue, peek operations
- Used for processing book checkout requests in order

### 3. BinarySearchTree<T>
**Purpose:** Efficient book search by title  
**Location:** `src/main/java/com/library/datastructures/BinarySearchTree.java`
- Generic BST implementation with Comparable interface
- Insert, search, delete operations
- In-order traversal for sorted book list
- Prefix search for title-based queries

### 4. CustomArrayList<T>
**Purpose:** Dynamic member storage and management  
**Location:** `src/main/java/com/library/datastructures/CustomArrayList.java`
- Dynamic array with automatic resizing
- Add, get, set, remove operations
- Index-based access for members

## Project Structure

```
library-management-system/
├── src/main/java/com/library/
│   ├── LibraryManagementApplication.java (Main Spring Boot application)
│   ├── datastructures/
│   │   ├── CustomHashMap.java
│   │   ├── CustomQueue.java
│   │   ├── BinarySearchTree.java
│   │   └── CustomArrayList.java
│   ├── model/
│   │   ├── Book.java
│   │   ├── Member.java
│   │   ├── CheckoutRequest.java
│   │   └── IssuedBook.java
│   ├── service/
│   │   └── LibraryService.java (Business logic layer)
│   └── controller/
│       ├── HomeController.java
│       ├── BookController.java
│       ├── MemberController.java
│       ├── CheckoutController.java
│       └── IssueController.java
├── src/main/resources/
│   ├── application.properties
│   └── templates/ (Thymeleaf HTML templates)
│       ├── index.html
│       ├── books/
│       ├── members/
│       ├── checkout/
│       └── issues/
└── pom.xml (Maven dependencies)
```

## How to Run
The application is configured to run automatically on Replit:
1. The workflow "Start application" runs `mvn spring-boot:run`
2. Application starts on port 5000
3. Access via the webview panel

## Sample Data
The system initializes with sample data:
- 5 programming books (Effective Java, Head First Java, Clean Code, etc.)
- 3 library members (Alice Johnson, Bob Smith, Charlie Brown)

## Technical Highlights

1. **Modular Architecture:** Separation of concerns with MVC pattern
2. **Custom Data Structures:** All required data structures implemented from scratch
3. **No Database:** Uses in-memory data structures as per project requirements
4. **Responsive UI:** Bootstrap 5 for mobile-friendly interface
5. **Real-time Statistics:** Dashboard shows live library metrics

## Data Structures Usage Summary

| Data Structure | Purpose | Operations Used |
|---------------|---------|-----------------|
| HashMap | Book catalog (ISBN → Book) | put, get, remove, getAllValues |
| Queue | Checkout request queue | enqueue, dequeue, peek, toList |
| Binary Search Tree | Book title search | insert, search, delete, searchByPrefix |
| ArrayList | Member management | add, get, set, remove, contains |

## Project Compliance

✓ **4 Data Structures:** HashMap, Queue, BST, ArrayList  
✓ **Java Backend:** All logic in Java  
✓ **Web Application:** Spring Boot + Thymeleaf  
✓ **Custom Implementation:** All data structures coded from scratch  
✓ **Modular Code:** Proper separation and organization  
✓ **Functional Features:** Complete CRUD operations for all entities

## Future Enhancements
- Book reservation system with priority queue
- Advanced search filters (author, category, year)
- Member borrowing history analytics
- Email notifications for due dates
- Book recommendation engine
