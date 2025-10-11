package com.josh;

import java.time.LocalDate;
import java.util.List;

public class TestServices {
    public static void main(String[] args) {
        BookService bookService = new BookService();
        MemberService memberService = new MemberService();
        LoanService loanService = new LoanService();
        
        System.out.println("=== Testing Library Management System Services ===\n");
        
        // Test 1: Add books
        System.out.println("1. Adding books...");
        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928227");
        Book book2 = new Book("1984", "George Orwell", "978-0451524935");
        Book book3 = new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084");
        
        bookService.addBook(book1);
        bookService.addBook(book2);
        bookService.addBook(book3);
        System.out.println("✅ Books added successfully!\n");
        
        // Test 2: Display all books
        System.out.println("2. All books in library:");
        List<Book> allBooks = bookService.getAllBooks();
        for (Book book : allBooks) {
            System.out.println("   " + book);
        }
        System.out.println();
        
        // Test 3: Add members
        System.out.println("3. Adding members...");
        Member member1 = new Member("Josh Mullin", "josh@example.com", "555-1234", LocalDate.now());
        Member member2 = new Member("Alice Smith", "alice@example.com", "555-5678", LocalDate.now());
        
        memberService.addMember(member1);
        memberService.addMember(member2);
        System.out.println("✅ Members added successfully!\n");
        
        // Test 4: Display all members
        System.out.println("4. All library members:");
        List<Member> allMembers = memberService.getAllMembers();
        for (Member member : allMembers) {
            System.out.println("   " + member);
        }
        System.out.println();
        
        // Test 5: Borrow a book
        System.out.println("5. Borrowing books...");
        if (!allBooks.isEmpty() && !allMembers.isEmpty()) {
            int bookId = allBooks.get(0).getBookId();
            int memberId = allMembers.get(0).getMemberId();
            
            boolean borrowed = loanService.borrowBook(bookId, memberId, 14);
            if (borrowed) {
                System.out.println("✅ Book borrowed successfully!");
            }
        }
        System.out.println();
        
        // Test 6: Display active loans
        System.out.println("6. Active loans:");
        List<Loan> activeLoans = loanService.getActiveLoans();
        for (Loan loan : activeLoans) {
            System.out.println("   " + loan);
        }
        System.out.println();
        
        // Test 7: Search for books
        System.out.println("7. Searching for books with 'The' in title:");
        List<Book> searchResults = bookService.searchBooksByTitle("The");
        for (Book book : searchResults) {
            System.out.println("   " + book);
        }
        System.out.println();
        
        // Test 8: Display available books
        System.out.println("8. Available books:");
        List<Book> availableBooks = bookService.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println("   " + book);
        }
        System.out.println();
        
        System.out.println("=== All tests completed! ===");
    }
}