package com.library.service;

import com.library.datastructures.*;
import com.library.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibraryService {
    
    private final CustomHashMap<String, Book> bookCatalog;
    private final BinarySearchTree<Book> bookSearchTree;
    private final CustomArrayList<Member> members;
    private final CustomQueue<CheckoutRequest> checkoutQueue;
    private final CustomArrayList<IssuedBook> issuedBooks;
    
    private int issueIdCounter = 1;
    
    public LibraryService() {
        this.bookCatalog = new CustomHashMap<>();
        this.bookSearchTree = new BinarySearchTree<>();
        this.members = new CustomArrayList<>();
        this.checkoutQueue = new CustomQueue<>();
        this.issuedBooks = new CustomArrayList<>();
        
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch", "Programming", 3, LocalDate.of(2018, 1, 6)));
        addBook(new Book("978-0596009205", "Head First Java", "Kathy Sierra", "Programming", 2, LocalDate.of(2005, 2, 9)));
        addBook(new Book("978-0132350884", "Clean Code", "Robert Martin", "Software Engineering", 4, LocalDate.of(2008, 8, 1)));
        addBook(new Book("978-0201633610", "Design Patterns", "Gang of Four", "Software Engineering", 2, LocalDate.of(1994, 10, 31)));
        addBook(new Book("978-0137081073", "The Clean Coder", "Robert Martin", "Professional Development", 3, LocalDate.of(2011, 5, 23)));
        
        addMember(new Member("M001", "Alice Johnson", "alice@email.com", "555-0101", LocalDate.now().minusMonths(6)));
        addMember(new Member("M002", "Bob Smith", "bob@email.com", "555-0102", LocalDate.now().minusMonths(4)));
        addMember(new Member("M003", "Charlie Brown", "charlie@email.com", "555-0103", LocalDate.now().minusMonths(2)));
    }
    
    public void addBook(Book book) {
        bookCatalog.put(book.getIsbn(), book);
        bookSearchTree.insert(book);
    }
    
    public Book getBookByIsbn(String isbn) {
        return bookCatalog.get(isbn);
    }
    
    public List<Book> getAllBooks() {
        return bookCatalog.getAllValues();
    }
    
    public List<Book> searchBooksByTitle(String titlePrefix) {
        if (titlePrefix == null || titlePrefix.trim().isEmpty()) {
            return bookSearchTree.inOrderTraversal();
        }
        return bookSearchTree.searchByPrefix(titlePrefix);
    }
    
    public void updateBook(Book book) {
        Book oldBook = bookCatalog.get(book.getIsbn());
        if (oldBook != null) {
            bookSearchTree.delete(oldBook);
        }
        bookCatalog.put(book.getIsbn(), book);
        bookSearchTree.insert(book);
    }
    
    public void deleteBook(String isbn) {
        Book book = bookCatalog.remove(isbn);
        if (book != null) {
            bookSearchTree.delete(book);
        }
    }
    
    public void addMember(Member member) {
        members.add(member);
    }
    
    public Member getMemberById(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            Member member = members.get(i);
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
    
    public List<Member> getAllMembers() {
        return members.toList();
    }
    
    public void updateMember(Member member) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId().equals(member.getMemberId())) {
                members.set(i, member);
                break;
            }
        }
    }
    
    public void deleteMember(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId().equals(memberId)) {
                members.remove(i);
                break;
            }
        }
    }
    
    public void addCheckoutRequest(CheckoutRequest request) {
        checkoutQueue.enqueue(request);
    }
    
    public List<CheckoutRequest> getAllCheckoutRequests() {
        return checkoutQueue.toList();
    }
    
    public CheckoutRequest processNextCheckoutRequest() {
        CheckoutRequest request = checkoutQueue.dequeue();
        if (request != null) {
            request.setStatus("PROCESSED");
            
            Book book = getBookByIsbn(request.getIsbn());
            Member member = getMemberById(request.getMemberId());
            
            if (book != null && member != null && book.isAvailable()) {
                String issueId = "ISS" + String.format("%04d", issueIdCounter++);
                IssuedBook issuedBook = new IssuedBook(
                    issueId,
                    member.getMemberId(),
                    member.getName(),
                    book.getIsbn(),
                    book.getTitle(),
                    LocalDate.now()
                );
                
                issuedBooks.add(issuedBook);
                
                book.setAvailableCopies(book.getAvailableCopies() - 1);
                updateBook(book);
                
                member.setBorrowedBooksCount(member.getBorrowedBooksCount() + 1);
                updateMember(member);
            }
        }
        return request;
    }
    
    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBooks.toList();
    }
    
    public List<IssuedBook> getActiveIssuedBooks() {
        return issuedBooks.toList().stream()
            .filter(ib -> ib.getReturnDate() == null)
            .collect(Collectors.toList());
    }
    
    public IssuedBook getIssuedBookById(String issueId) {
        for (int i = 0; i < issuedBooks.size(); i++) {
            IssuedBook issuedBook = issuedBooks.get(i);
            if (issuedBook.getIssueId().equals(issueId)) {
                return issuedBook;
            }
        }
        return null;
    }
    
    public double returnBook(String issueId) {
        IssuedBook issuedBook = getIssuedBookById(issueId);
        
        if (issuedBook != null && issuedBook.getReturnDate() == null) {
            issuedBook.setReturnDate(LocalDate.now());
            issuedBook.calculateFine();
            
            Book book = getBookByIsbn(issuedBook.getIsbn());
            if (book != null) {
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                updateBook(book);
            }
            
            Member member = getMemberById(issuedBook.getMemberId());
            if (member != null) {
                member.setBorrowedBooksCount(member.getBorrowedBooksCount() - 1);
                updateMember(member);
            }
            
            return issuedBook.getFine();
        }
        
        return 0.0;
    }
    
    public int getTotalBooks() {
        return bookCatalog.size();
    }
    
    public int getAvailableBooks() {
        return (int) getAllBooks().stream()
            .filter(Book::isAvailable)
            .count();
    }
    
    public int getTotalMembers() {
        return members.size();
    }
    
    public int getPendingCheckouts() {
        return checkoutQueue.size();
    }
    
    public int getActiveIssues() {
        return (int) getActiveIssuedBooks().size();
    }
}
