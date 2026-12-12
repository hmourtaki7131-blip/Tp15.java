
package com.example.lambda;

public class Exercice2 {

    public static void main(String[] args) {

        // Addition
        Operation addition = (a, b) -> a + b;

        // Soustraction
        Operation soustraction = (a, b) -> a - b;

        // Multiplication
        Operation multiplication = (a, b) -> a * b;

        System.out.println("Addition : " + addition.calculer(10, 5));

        System.out.println("Soustraction : " + soustraction.calculer(10, 5));

        System.out.println("Multiplication : " + multiplication.calculer(10, 5));
    }
}

