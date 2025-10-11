package com.josh;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanService {
    
    private BookService bookService = new BookService();
    
    /**
     * Borrow a book (create a new loan)
     */
    public boolean borrowBook(int bookId, int memberId, int loanDays) {
        // First check if book is available
        Book book = bookService.getBookById(bookId);
        if (book == null || !book.isAvailable()) {
            System.out.println("Book is not available for borrowing.");
            return false;
        }
        
        String sql = "INSERT INTO loans (book_id, member_id, loan_date, due_date, status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            LocalDate loanDate = LocalDate.now();
            LocalDate dueDate = loanDate.plusDays(loanDays);
            
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, memberId);
            pstmt.setDate(3, Date.valueOf(loanDate));
            pstmt.setDate(4, Date.valueOf(dueDate));
            pstmt.setString(5, "ACTIVE");
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Update book availability to false
                bookService.updateBookAvailability(bookId, false);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error borrowing book: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Return a book (update loan status)
     */
    public boolean returnBook(int loanId) {
        String sql = "UPDATE loans SET return_date = ?, status = ? WHERE loan_id = ?";
        
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Get the loan to find the book_id
            Loan loan = getLoanById(loanId);
            if (loan == null) {
                System.out.println("Loan not found.");
                return false;
            }
            
            pstmt.setDate(1, Date.valueOf(LocalDate.now()));
            pstmt.setString(2, "RETURNED");
            pstmt.setInt(3, loanId);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Update book availability to true
                bookService.updateBookAvailability(loan.getBookId(), true);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error returning book: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Get all loans
     */
    public List<Loan> getAllLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans";
        
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Loan loan = createLoanFromResultSet(rs);
                loans.add(loan);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting loans: " + e.getMessage());
        }
        
        return loans;
    }
    
    /**
     * Get active loans (not yet returned)
     */
    public List<Loan> getActiveLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE status = 'ACTIVE'";
        
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Loan loan = createLoanFromResultSet(rs);
                loans.add(loan);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting active loans: " + e.getMessage());
        }
        
        return loans;
    }
    
    /**
     * Get overdue loans (past due date and not returned)
     */
    public List<Loan> getOverdueLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE status = 'ACTIVE' AND due_date < ?";
        
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(LocalDate.now()));
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Loan loan = createLoanFromResultSet(rs);
                loans.add(loan);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting overdue loans: " + e.getMessage());
        }
        
        return loans;
    }
    
    /**
     * Get loans by member ID
     */
    public List<Loan> getLoansByMemberId(int memberId) {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE member_id = ?";
        
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Loan loan = createLoanFromResultSet(rs);
                loans.add(loan);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting member loans: " + e.getMessage());
        }
        
        return loans;
    }
    
    /**
     * Get a loan by ID
     */
    public Loan getLoanById(int loanId) {
        String sql = "SELECT * FROM loans WHERE loan_id = ?";
        
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, loanId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return createLoanFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting loan: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Helper method to create Loan object from ResultSet
     */
    private Loan createLoanFromResultSet(ResultSet rs) throws SQLException {
        Loan loan = new Loan();
        loan.setLoanId(rs.getInt("loan_id"));
        loan.setBookId(rs.getInt("book_id"));
        loan.setMemberId(rs.getInt("member_id"));
        loan.setLoanDate(rs.getDate("loan_date").toLocalDate());
        loan.setDueDate(rs.getDate("due_date").toLocalDate());
        
        Date returnDate = rs.getDate("return_date");
        if (returnDate != null) {
            loan.setReturnDate(returnDate.toLocalDate());
        }
        
        loan.setStatus(rs.getString("status"));
        loan.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        return loan;
    }
}