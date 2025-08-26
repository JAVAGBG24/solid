package org.example.interface_segregation_solution;

// En konkret klass som implementerar Scanner-gränssnittet
public class SimpleScanner implements Scanner{
    @Override
    public void scan() {
        System.out.println("Skannar dokument.");
    }
}
