package com.LibraryManagementSystem_2;

abstract class User {
   protected String name;
   protected int userId;

   public User(String name, int userId) {
       this.name = name;
       this.userId = userId;
   }

   public int getUserId() {
       return userId;
   }

   public String getName() {
       return name;
   }

   abstract void displayRole();
}

//Student Class (inherits from User)
class Student extends User {
   public Student(String name, int userId) {
       super(name, userId);
   }

   @Override
   void displayRole() {
       System.out.println(name + " is a Student.");
   }
}

//Librarian Class (inherits from User)
class Librarian extends User {
   public Librarian(String name, int userId) {
       super(name, userId);
   }

   @Override
   void displayRole() {
       System.out.println(name + " is a Librarian.");
   }
}