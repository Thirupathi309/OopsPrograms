package com.LibraryManagementSystem_2;
public class Book {
	    private String title;
	    private String author;
	    private int bookId;
	    private boolean isIssued;
	    private User issuedTo; // Stores user to whom the book is issued

	    public Book(String title, String author, int bookId) {
	        this.title = title;
	        this.author = author;
	        this.bookId = bookId;
	        this.isIssued = false;
	        this.issuedTo = null;
	    }

	    public int getBookId() {
	        return bookId;
	    }

	    public boolean isIssued() {
	        return isIssued;
	    }

	    public User getIssuedTo() {
	        return issuedTo;
	    }

	    public void issueBook(User user) {
	        if (!isIssued) {
	            isIssued = true;
	            issuedTo = user;
	            System.out.println("Book issued successfully to " + user.getName());
	        } else {
	            System.out.println("Book is already issued to " + (issuedTo != null ? issuedTo.getName() : "Unknown User"));
	        }
	    }

	    public void returnBook() {
	        if (isIssued) {
	            System.out.println("Book returned by " + (issuedTo != null ? issuedTo.getName() : "Unknown User"));
	            isIssued = false;
	            issuedTo = null;
	        } else {
	            System.out.println("Book was not issued.");
	        }
	    }

	    public String getDetails() {
	        return "Book ID: " + bookId + ", Title: " + title + ", Author: " + author + 
	               ", Issued: " + isIssued + 
	               (isIssued && issuedTo != null ? ", Issued to: " + issuedTo.getName() : "");
	    }
	}
