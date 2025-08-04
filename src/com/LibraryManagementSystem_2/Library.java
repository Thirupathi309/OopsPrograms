package com.LibraryManagementSystem_2;
import java.util.Map;
import java.util.HashMap;

public class Library {
    private Map<Integer, Book> books; // Using HashMap for fast access
    private Map<Integer, User> users; // Using HashMap for user management

    public Library() {
        books = new HashMap<>();
        users = new HashMap<>();
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getBookId())) {
            System.out.println("Book with ID " + book.getBookId() + " already exists.");
            return;
        }
        books.put(book.getBookId(), book);
        System.out.println("Book added successfully: " + book.getDetails());
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
        System.out.println("User added successfully: " + user.getName());
    }

    public void issueBook(int bookId, int userId) {
        Book book = books.get(bookId);
        User user = users.get(userId);

        if (book == null || user == null) {
            System.out.println("Invalid book or user.");
            return;
        }

        if (!book.isIssued()) {
            book.issueBook(user);
            System.out.println("Book issued successfully to " + user.getName());
        } else {
            System.out.println("Book is already issued.");
        }
    }

    public void returnBook(int bookId, int userId) {
        Book book = books.get(bookId);
        User user = users.get(userId);

        if (book == null || user == null) {
            System.out.println("Invalid book or user.");
            return;
        }

        if (book.isIssued() && book.getIssuedTo().equals(user)) {
            book.returnBook();
            System.out.println("Book returned successfully by " + user.getName());
        } else {
            System.out.println("Error: Book not issued to this user.");
        }
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books.values()) {
            System.out.println(book.getDetails());
        }
    }
}
