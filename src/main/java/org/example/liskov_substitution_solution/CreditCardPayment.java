package org.example.liskov_substitution_solution;

public class CreditCardPayment implements Payment{
    private double amount;
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        this.amount = amount;
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        // Specifik logik för kreditkort
        System.out.println("Processing credit card payment of amount: " + amount + " with card number: " + cardNumber);
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
