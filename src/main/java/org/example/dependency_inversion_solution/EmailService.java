package org.example.dependency_inversion_solution;

// Lågnivåmodul 1: E-posttjänst som implementerar MessageService
public class EmailService implements MessageService{
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email with message: " + message);
    }
}