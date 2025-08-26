package org.example.dependency_inversion_solution;

// Högnivåmodul beror på abstraktionen MessageService
// istället för detaljer
public class NotificationService {
    private MessageService messageService;

    // Vi injicerar beroendet via konstruktorn
    public NotificationService(MessageService messageService) {
        this.messageService = messageService;
    }

    public void sendNotification(String message) {
        messageService.sendMessage(message);
    }
}