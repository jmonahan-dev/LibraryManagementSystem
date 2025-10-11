package com.josh;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private static Scanner scanner = new Scanner(System.in);
    private static BookService bookService = new BookService();
    private static MemberService memberService = new MemberService();
    private static LoanService loanService = new LoanService();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   Library Management System v1.0      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    bookMenu();
                    break;
                case 2:
                    memberMenu();
                    break;
                case 3:
                    loanMenu();
                    break;
                case 4:
                    System.out.println("\nThank you for using the Library Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("═══════════════ MAIN MENU ═══════════════");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Loan Management");
        System.out.println("4. Exit");
        System.out.println("═════════════════════════════════════════");
    }

    // ==================== BOOK MENU ====================
    private static void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n───────── BOOK MANAGEMENT ─────────");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books by Title");
            System.out.println("4. View Available Books");
            System.out.println("5. Delete Book");
            System.out.println("6. Back to Main Menu");
            System.out.println("───────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    searchBooks();
                    break;
                case 4:
                    viewAvailableBooks();
                    break;
                case 5:
                    deleteBook();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice.\n");
            }
        }
    }

    private static void addBook() {
        System.out.println("\n──── ADD NEW BOOK ────");
        String title = getStringInput("Enter book title: ");
        String author = getStringInput("Enter author name: ");
        String isbn = getStringInput("Enter ISBN: ");

        Book book = new Book(title, author, isbn);
        if (bookService.addBook(book)) {
            System.out.println("Book added successfully!\n");
        } else {
            System.out.println("Failed to add book.\n");
        }
    }

    private static void viewAllBooks() {
        System.out.println("\n──── ALL BOOKS ────");
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book book : books) {
                System.out.println("─────────────────────────────────────");
                System.out.println("ID: " + book.getBookId());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println("Status: " + (book.isAvailable() ? "Available ✓" : "Borrowed ✗"));
            }
            System.out.println("─────────────────────────────────────");
        }
        System.out.println();
    }

    private static void searchBooks() {
        System.out.println("\n──── SEARCH BOOKS ────");
        String searchTerm = getStringInput("Enter title to search: ");
        List<Book> books = bookService.searchBooksByTitle(searchTerm);

        if (books.isEmpty()) {
            System.out.println("No books found matching '" + searchTerm + "'.\n");
        } else {
            System.out.println("\nFound " + books.size() + " book(s):");
            for (Book book : books) {
                System.out.println("─────────────────────────────────────");
                System.out.println("ID: " + book.getBookId());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Status: " + (book.isAvailable() ? "Available ✓" : "Borrowed ✗"));
            }
            System.out.println("─────────────────────────────────────\n");
        }
    }

    private static void viewAvailableBooks() {
        System.out.println("\n──── AVAILABLE BOOKS ────");
        List<Book> books = bookService.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("No books available for borrowing.");
        } else {
            for (Book book : books) {
                System.out.println("─────────────────────────────────────");
                System.out.println("ID: " + book.getBookId());
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
            }
            System.out.println("─────────────────────────────────────");
        }
        System.out.println();
    }

    private static void deleteBook() {
        System.out.println("\n──── DELETE BOOK ────");
        int bookId = getIntInput("Enter book ID to delete: ");
        
        Book book = bookService.getBookById(bookId);
        if (book == null) {
            System.out.println("Book not found.\n");
            return;
        }

        System.out.println("Are you sure you want to delete: " + book.getTitle() + "?");
        String confirm = getStringInput("Type 'yes' to confirm: ");
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (bookService.deleteBook(bookId)) {
                System.out.println("Book deleted successfully!\n");
            } else {
                System.out.println("Failed to delete book.\n");
            }
        } else {
            System.out.println("Deletion cancelled.\n");
        }
    }

    // ==================== MEMBER MENU ====================
    private static void memberMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n───────── MEMBER MANAGEMENT ─────────");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Members by Name");
            System.out.println("4. Update Member Info");
            System.out.println("5. Delete Member");
            System.out.println("6. Back to Main Menu");
            System.out.println("─────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    viewAllMembers();
                    break;
                case 3:
                    searchMembers();
                    break;
                case 4:
                    updateMember();
                    break;
                case 5:
                    deleteMember();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice.\n");
            }
        }
    }

    private static void addMember() {
        System.out.println("\n──── ADD NEW MEMBER ────");
        String name = getStringInput("Enter member name: ");
        String email = getStringInput("Enter email: ");
        String phone = getStringInput("Enter phone number: ");

        Member member = new Member(name, email, phone, LocalDate.now());
        if (memberService.addMember(member)) {
            System.out.println("Member added successfully!\n");
        } else {
            System.out.println("Failed to add member (email might already exist).\n");
        }
    }

    private static void viewAllMembers() {
        System.out.println("\n──── ALL MEMBERS ────");
        List<Member> members = memberService.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            for (Member member : members) {
                System.out.println("─────────────────────────────────────");
                System.out.println("ID: " + member.getMemberId());
                System.out.println("Name: " + member.getName());
                System.out.println("Email: " + member.getEmail());
                System.out.println("Phone: " + member.getPhone());
                System.out.println("Join Date: " + member.getJoinDate());
            }
            System.out.println("─────────────────────────────────────");
        }
        System.out.println();
    }

    private static void searchMembers() {
        System.out.println("\n──── SEARCH MEMBERS ────");
        String searchTerm = getStringInput("Enter name to search: ");
        List<Member> members = memberService.searchMembersByName(searchTerm);

        if (members.isEmpty()) {
            System.out.println("No members found matching '" + searchTerm + "'.\n");
        } else {
            System.out.println("\nFound " + members.size() + " member(s):");
            for (Member member : members) {
                System.out.println("─────────────────────────────────────");
                System.out.println("ID: " + member.getMemberId());
                System.out.println("Name: " + member.getName());
                System.out.println("Email: " + member.getEmail());
                System.out.println("Phone: " + member.getPhone());
            }
            System.out.println("─────────────────────────────────────\n");
        }
    }

    private static void updateMember() {
        System.out.println("\n──── UPDATE MEMBER ────");
        int memberId = getIntInput("Enter member ID: ");
        
        Member member = memberService.getMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found.\n");
            return;
        }

        System.out.println("Current info: " + member.getName() + " (" + member.getEmail() + ")");
        System.out.println("Leave blank to keep current value.");
        
        String name = getStringInput("New name: ");
        String email = getStringInput("New email: ");
        String phone = getStringInput("New phone: ");

        if (!name.isEmpty()) member.setName(name);
        if (!email.isEmpty()) member.setEmail(email);
        if (!phone.isEmpty()) member.setPhone(phone);

        if (memberService.updateMember(member)) {
            System.out.println("Member updated successfully!\n");
        } else {
            System.out.println("Failed to update member.\n");
        }
    }

    private static void deleteMember() {
        System.out.println("\n──── DELETE MEMBER ────");
        int memberId = getIntInput("Enter member ID to delete: ");
        
        Member member = memberService.getMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found.\n");
            return;
        }

        System.out.println("Are you sure you want to delete: " + member.getName() + "?");
        String confirm = getStringInput("Type 'yes' to confirm: ");
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (memberService.deleteMember(memberId)) {
                System.out.println("Member deleted successfully!\n");
            } else {
                System.out.println("Failed to delete member.\n");
            }
        } else {
            System.out.println("Deletion cancelled.\n");
        }
    }

    // ==================== LOAN MENU ====================
    private static void loanMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n───────── LOAN MANAGEMENT ─────────");
            System.out.println("1. Borrow a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. View Active Loans");
            System.out.println("4. View Overdue Loans");
            System.out.println("5. View Member's Loans");
            System.out.println("6. Back to Main Menu");
            System.out.println("───────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    borrowBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    viewActiveLoans();
                    break;
                case 4:
                    viewOverdueLoans();
                    break;
                case 5:
                    viewMemberLoans();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("\nInvalid choice.\n");
            }
        }
    }

    private static void borrowBook() {
        System.out.println("\n──── BORROW A BOOK ────");
        int bookId = getIntInput("Enter book ID: ");
        int memberId = getIntInput("Enter member ID: ");
        int days = getIntInput("Enter loan period (days): ");

        if (loanService.borrowBook(bookId, memberId, days)) {
            System.out.println("Book borrowed successfully!\n");
        } else {
            System.out.println("Failed to borrow book.\n");
        }
    }

    private static void returnBook() {
        System.out.println("\n──── RETURN A BOOK ────");
        int loanId = getIntInput("Enter loan ID: ");

        if (loanService.returnBook(loanId)) {
            System.out.println("Book returned successfully!\n");
        } else {
            System.out.println("Failed to return book.\n");
        }
    }

    private static void viewActiveLoans() {
        System.out.println("\n──── ACTIVE LOANS ────");
        List<Loan> loans = loanService.getActiveLoans();
        displayLoans(loans);
    }

    private static void viewOverdueLoans() {
        System.out.println("\n──── OVERDUE LOANS ────");
        List<Loan> loans = loanService.getOverdueLoans();
        if (loans.isEmpty()) {
            System.out.println("No overdue loans. ✓\n");
        } else {
            displayLoans(loans);
        }
    }

    private static void viewMemberLoans() {
        System.out.println("\n──── MEMBER LOANS ────");
        int memberId = getIntInput("Enter member ID: ");
        List<Loan> loans = loanService.getLoansByMemberId(memberId);
        displayLoans(loans);
    }

    private static void displayLoans(List<Loan> loans) {
        if (loans.isEmpty()) {
            System.out.println("No loans found.\n");
        } else {
            for (Loan loan : loans) {
                Book book = bookService.getBookById(loan.getBookId());
                Member member = memberService.getMemberById(loan.getMemberId());
                
                System.out.println("─────────────────────────────────────");
                System.out.println("Loan ID: " + loan.getLoanId());
                System.out.println("Book: " + (book != null ? book.getTitle() : "Unknown"));
                System.out.println("Member: " + (member != null ? member.getName() : "Unknown"));
                System.out.println("Loan Date: " + loan.getLoanDate());
                System.out.println("Due Date: " + loan.getDueDate());
                System.out.println("Status: " + loan.getStatus());
                if (loan.getReturnDate() != null) {
                    System.out.println("Returned: " + loan.getReturnDate());
                }
            }
            System.out.println("─────────────────────────────────────");
        }
        System.out.println();
    }

    // ==================== INPUT HELPERS ====================
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}