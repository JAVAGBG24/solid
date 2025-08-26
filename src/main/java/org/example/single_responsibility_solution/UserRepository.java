package org.example.single_responsibility_solution;

class UserRepository {
    public void save(User user) {
        System.out.println("Saving user " + user.getName() + " to file...");
        // (här skulle filhantering ligga)
    }
}
