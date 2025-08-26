package org.example.interface_segregation_solution;

// En konkret klass som kan både skriva ut och skanna
public class MultiFunctionDevice implements Printer, Scanner{
    @Override
    public void print() {
        System.out.println("Skriver ut dokument.");
    }

    @Override
    public void scan() {
        System.out.println("Skannar dokument.");
    }
}
