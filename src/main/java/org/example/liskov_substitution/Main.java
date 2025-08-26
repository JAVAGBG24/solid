package org.example.liskov_substitution;

public class Main {
    public static void main(String[] args) {
        Payment creditCardPayment = new CreditCardPayment(500, "1234-5678-9876");
        creditCardPayment.processPayment(); // Fungerar bra

        Payment bankTransferPayment = new BankTransferPayment(1500, "ACC-12345");
        bankTransferPayment.processPayment(); // Detta kastar ett undantag och bryter LSP

        // Här ser vi att när vi försöker ersätta basklassen Payment med en subklass
        // (BankTransferPayment) i klientkoden, så fungerar det inte som förväntat och kastar ett undantag.
    }
}
