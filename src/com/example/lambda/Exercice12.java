
package com.example.lambda;

import java.util.function.IntUnaryOperator;

public class Exercice12 {

    public static void main(String[] args) {

        // Fonction factorielle récursive
        IntUnaryOperator factorielle = new IntUnaryOperator() {

            @Override
            public int applyAsInt(int n) {

                if (n < 0) {
                    throw new IllegalArgumentException(
                            "Le nombre doit être positif !");
                }

                if (n == 0 || n == 1) {
                    return 1;
                }

                return n * applyAsInt(n - 1);
            }
        };

        int nombre = 5;

        int resultat = factorielle.applyAsInt(nombre);

        System.out.println("Factorielle de " + nombre + " = " + resultat);
    }
}
