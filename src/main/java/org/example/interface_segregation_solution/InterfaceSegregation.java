package org.example.interface_segregation_solution;

public class InterfaceSegregation {
    public static void main(String[] args) {
        // Skapa en enkel skrivare
        Printer printer = new SimplePrinter();
        printer.print(); // Output: Skriver ut dokument.

        // Skapa en enkel skanner
        Scanner scanner = new SimpleScanner();
        scanner.scan(); // Output: Skannar dokument.

        // Skapa en multifunktionsenhet
        MultiFunctionDevice multiFunctionDevice = new MultiFunctionDevice();
        multiFunctionDevice.print(); // Output: Skriver ut dokument.
        multiFunctionDevice.scan(); // Output: Skannar dokument.
    }
}
