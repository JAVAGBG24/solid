package org.example.single_responsibility_solution;

public class Main {
    public static void main(String[] args) {
        User user = new User("Anna", "anna@example.com");

        UserRepository repo = new UserRepository();
        repo.save(user);

        UserPrinter printer = new UserPrinter();
        printer.print(user);
    }
}
