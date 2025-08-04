package com.LibraryManagementSystem_1;

import java.util.ArrayList;
import java.util.List;class Library {
    private List<Book> books; // Use List<Book> instead of ArrayList<Book>

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Getters and Setters
    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Issue a book
    public void issueBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                book.issueBook();
                return;
            }
        }
        System.out.println("Book ID not found: " + bookId);
    }

    // Return a book
    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                book.returnBook();
                return;
            }
        }
        System.out.println("Book ID not found: " + bookId);
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book book : books) {
                System.out.println(book.getDetails());
            }
        }
    }
}
   