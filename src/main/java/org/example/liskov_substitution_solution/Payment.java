package org.example.liskov_substitution_solution;

public interface Payment {
    // För att följa LSP bör vi undvika att införa restriktioner i subklasserna
    // som inte finns i basklassen. Vi kan göra detta genom att flytta
    // restriktionerna och beteendet till en högre nivå eller använda gränssnitt.

    void processPayment();
    double getAmount();
}

