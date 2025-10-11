package com.josh;

import java.time.LocalDate;

public class TestClasses {
    public static void main(String[] args) {
        // Test DatabaseHelper
        System.out.println("Testing database connection...");
        DatabaseHelper.testConnection();
        System.out.println();

        // Test Book class
        System.out.println("Testing Book class...");
        Book book = new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928227");
        System.out.println(book);
        System.out.println();

        // Test Member class
        System.out.println("Testing Member class...");
        Member member = new Member("Josh Mullin", "josh@example.com", "555-1234", LocalDate.now());
        System.out.println(member);
        System.out.println();

        // Test Loan class
        System.out.println("Testing Loan class...");
        Loan loan = new Loan(1, 1, LocalDate.now(), LocalDate.now().plusDays(14));
        System.out.println(loan);
        System.out.println();

        System.out.println("✅ All classes working!");
    }
}