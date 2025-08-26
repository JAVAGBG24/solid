package org.example.liskov_substitution_solution;

public class BankTransferPayment implements Payment{
    private double amount;
    private String accountNumber;

    public BankTransferPayment(double amount, String accountNumber) {
        this.amount = amount;
        this.accountNumber = accountNumber;
    }

    @Override
    public void processPayment() {
        // Specifik logik för banköverföring, men utan att kasta undantag för otillåtna belopp
        System.out.println("Processing bank transfer payment of amount: " + amount + " with account number: " + accountNumber);
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
