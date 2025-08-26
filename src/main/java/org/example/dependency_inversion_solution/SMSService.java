package org.example.dependency_inversion_solution;

// Lågnivåmodul 2: SMS-tjänst som implementerar MessageService
class SMSService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS with message: " + message);
    }
}
