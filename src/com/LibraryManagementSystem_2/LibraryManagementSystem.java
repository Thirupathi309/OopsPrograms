package com.LibraryManagementSystem_2;

import java.util.Scanner;
public class LibraryManagementSystem {
	private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    addUser();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    library.displayBooks();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Enter book title: ");
        scanner.nextLine();
        String title = scanner.nextLine();
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        System.out.print("Enter book ID: ");
        int bookId = scanner.nextInt();
        
        Book book = new Book(title, author, bookId);
        library.addBook(book);
    }

    private static void addUser() {
        System.out.print("Enter user name: ");
        scanner.nextLine();
        String name = scanner.nextLine();
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();
        System.out.print("Enter role (1 for Student, 2 for Librarian): ");
        int role = scanner.nextInt();

        User user;
        if (role == 1) {
            user = new Student(name, userId);
        } else {
            user = new Librarian(name, userId);
        }

        library.addUser(user);
    }

    private static void issueBook() {
        System.out.print("Enter book ID to issue: ");
        int bookId = scanner.nextInt();
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();
        
        library.issueBook(bookId, userId);
    }

    private static void returnBook() {
        System.out.print("Enter book ID to return: ");
        int bookId = scanner.nextInt();
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();
        
        library.returnBook(bookId, userId);
    }
}
