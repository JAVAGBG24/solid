package org.example.single_responsibility_solution;

class UserPrinter {
    public void print(User user) {
        System.out.println("User: " + user.getName() + ", email: " + user.getEmail());
    }
}
