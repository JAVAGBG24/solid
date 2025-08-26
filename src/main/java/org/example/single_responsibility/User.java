package org.example.single_responsibility;

class User {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Ansvar 1: Representera data
    public String getName() { return name; }
    public String getEmail() { return email; }

    // Ansvar 2: Lagra data
    public void saveToFile() {
        System.out.println("Saving user " + name + " to file...");
        // (här skulle filhantering ligga)
    }

    // Ansvar 3: Presentera data
    public void printUserInfo() {
        System.out.println("User: " + name + ", email: " + email);
    }
}

