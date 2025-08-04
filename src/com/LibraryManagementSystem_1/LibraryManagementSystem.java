package com.LibraryManagementSystem_1;
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Creating Books
        Book book1 = new Book("Java Programming", "James Gosling", 101);
        Book book2 = new Book("Data Structures", "Mark Weiss", 102);
        Book book3 = new Book("Design Patterns", "Erich Gamma", 103);

        // Adding Books to Library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display All Books
        System.out.println("\nLibrary Books:");
        library.displayBooks();

        // Issue a Book
        System.out.println("\nIssuing Book ID 101...");
        library.issueBook(101);
        library.displayBooks();

        // Return a Book
        System.out.println("\nReturning Book ID 101...");
        library.returnBook(101);
        library.displayBooks();

        // Issue a Non-Existing Book
        System.out.println("\nTrying to Issue Non-Existing Book ID 200...");
        library.issueBook(200);
   
          library.returnBook(101);
	        library.displayBooks();
	    }
	}


