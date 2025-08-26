package org.example.dependency_inversion_problem;

public class EmailService {
    public void sendMessage(String message) {
        System.out.println("Sending email with message " + message);
    }
}
