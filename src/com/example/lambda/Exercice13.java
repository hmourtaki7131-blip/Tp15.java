
package com.example.lambda;

public class Exercice13 {

    public static void main(String[] args) {

        Memoizer<Integer, Integer> memoizer = new Memoizer<>();

        // Fonction qui calcule le carré
        java.util.function.Function<Integer, Integer> carre =
                n -> n * n;

        System.out.println("Résultat : "
                + memoizer.calculer(5, carre));

        System.out.println("Résultat : "
                + memoizer.calculer(5, carre));

        System.out.println("Résultat : "
                + memoizer.calculer(3, carre));
    }
}

