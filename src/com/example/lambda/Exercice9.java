
package com.example.lambda;

public class Exercice9 {

    public static void main(String[] args) {

        // Addition de trois nombres
        TriFunction<Integer, Integer, Integer, Integer> addition =
                (a, b, c) -> a + b + c;

        int resultat = addition.apply(10, 20, 30);

        System.out.println("Addition : " + resultat);

        // Concaténation de trois chaînes
        TriFunction<String, String, String, String> concatener =
                (a, b, c) -> a + " " + b + " " + c;

        String message = concatener.apply("Bonjour", "tout", "le monde");

        System.out.println("Message : " + message);

        // Calcul de la moyenne
        TriFunction<Double, Double, Double, Double> moyenne =
                (a, b, c) -> (a + b + c) / 3;

        System.out.println("Moyenne : " +
                moyenne.apply(12.0, 15.0, 18.0));
    }
}
