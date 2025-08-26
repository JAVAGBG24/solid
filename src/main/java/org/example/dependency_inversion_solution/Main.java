package org.example.dependency_inversion_solution;

public class Main {
    public static void main(String[] args) {
        // Nu kan vi enkelt byta mellan olika
        // meddelandetjänster utan att ändra något i NotificationService.
        // Skicka meddelande via e-post
        MessageService emailService = new EmailService();
        NotificationService emailNotification = new NotificationService(emailService);
        emailNotification.sendNotification("Hello via Email!");

        // Skicka meddelande via SMS
        MessageService smsService = new SMSService();
        NotificationService smsNotification = new NotificationService(smsService);
        smsNotification.sendNotification("Hello via SMS!");
    }
}
