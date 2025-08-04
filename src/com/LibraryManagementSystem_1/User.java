package com.LibraryManagementSystem_1;

class User {
    private String name;
    private int userId;

    // Constructor
    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
