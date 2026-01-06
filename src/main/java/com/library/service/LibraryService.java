package com.library.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.model.Book;
import com.library.model.CheckoutRequest;
import com.library.model.IssuedBook;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.CheckoutRequestRepository;
import com.library.repository.IssuedBookRepository;
import com.library.repository.MemberRepository;

@Service
public class LibraryService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final CheckoutRequestRepository checkoutRequestRepository;
    private final IssuedBookRepository issuedBookRepository;

    private int issueIdCounter = 1; // Note: In a real app, use DB sequence or UUID

    @Autowired
    public LibraryService(BookRepository bookRepository,
            MemberRepository memberRepository,
            CheckoutRequestRepository checkoutRequestRepository,
            IssuedBookRepository issuedBookRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.checkoutRequestRepository = checkoutRequestRepository;
        this.issuedBookRepository = issuedBookRepository;
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        // Data initialized via data.sql usually, but we can verify here or add logic
    }

    // Kept for backward compatibility or explicit unchecked testing if needed
    public void initializeSampleData() {
        // No-op or check DB
    }

    public void addBook(Book book) {
        bookRepository.save(book);
    }

    public Book getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn).orElse(null);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> searchBooksByTitle(String titlePrefix) {
        if (titlePrefix == null || titlePrefix.trim().isEmpty()) {
            return bookRepository.findAll();
        }
        // Using "Containing" instead of prefix for better search, as per plan
        return bookRepository.findByTitleContainingIgnoreCase(titlePrefix);
    }

    public void updateBook(Book book) {
        // JPA save does update if ID exists
        bookRepository.save(book);
    }

    public void deleteBook(String isbn) {
        bookRepository.deleteById(isbn);
    }

    public void addMember(Member member) {
        memberRepository.save(member);
    }

    public Member getMemberById(String memberId) {
        return memberRepository.findById(memberId).orElse(null);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public void updateMember(Member member) {
        memberRepository.save(member);
    }

    public void deleteMember(String memberId) {
        memberRepository.deleteById(memberId);
    }

    public void addCheckoutRequest(CheckoutRequest request) {
        request.setStatus("PENDING");
        checkoutRequestRepository.save(request);
    }

    public List<CheckoutRequest> getAllCheckoutRequests() {
        return checkoutRequestRepository.findAll();
    }

    public CheckoutRequest processNextCheckoutRequest() {
        // Find oldest PENDING request
        CheckoutRequest request = checkoutRequestRepository.findFirstByStatusOrderByRequestTimeAsc("PENDING");

        if (request != null) {
            request.setStatus("PROCESSED");
            checkoutRequestRepository.save(request); // Update status first to avoid re-processing if multiple threads
                                                     // (basic optimistic locking)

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
                        LocalDate.now());

                issuedBookRepository.save(issuedBook);

                book.setAvailableCopies(book.getAvailableCopies() - 1);
                updateBook(book);

                member.setBorrowedBooksCount(member.getBorrowedBooksCount() + 1);
                updateMember(member);
            }
        }
        return request;
    }

    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBookRepository.findAll();
    }

    public List<IssuedBook> getActiveIssuedBooks() {
        return issuedBookRepository.findByReturnDateIsNull();
    }

    public IssuedBook getIssuedBookById(String issueId) {
        return issuedBookRepository.findById(issueId).orElse(null);
    }

    public double returnBook(String issueId) {
        IssuedBook issuedBook = getIssuedBookById(issueId);

        if (issuedBook != null && issuedBook.getReturnDate() == null) {
            issuedBook.setReturnDate(LocalDate.now());
            issuedBook.calculateFine();
            issuedBookRepository.save(issuedBook); // Save the return date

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
        return (int) bookRepository.count();
    }

    public int getAvailableBooks() {
        // This would be better as a custom query: select count(b) from Book b where
        // b.availableCopies > 0
        // doing in-memory for now to match current logic style, but stream on findAll
        // is inefficient for large data
        return (int) getAllBooks().stream()
                .filter(Book::isAvailable)
                .count();
    }

    public int getTotalMembers() {
        return (int) memberRepository.count();
    }

    public int getPendingCheckouts() {
        return checkoutRequestRepository.findByStatus("PENDING").size(); // Could be countByStatus
    }

    public int getActiveIssues() {
        return getActiveIssuedBooks().size();
    }
}
