package org.example.interface_segregation_solution;

// En konkret klass som implementerar Printer-gränssnittet
public class SimplePrinter implements Printer{
    @Override
    public void print() {
        System.out.println("Skriver ut dokument.");
    }
}
