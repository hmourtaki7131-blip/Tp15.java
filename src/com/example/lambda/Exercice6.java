

package com.example.lambda;

import java.util.function.Function;

public class Exercice6 {

    public static void main(String[] args) {

        // Première fonction : multiplier par 2
        Function<Integer, Integer> doubler = n -> n * 2;

        // Deuxième fonction : ajouter 10
        Function<Integer, Integer> ajouterDix = n -> n + 10;

        // Composition avec andThen()
        Function<Integer, Integer> resultat1 =
                doubler.andThen(ajouterDix);

        System.out.println("Résultat andThen : " + resultat1.apply(5));

        // Composition avec compose()
        Function<Integer, Integer> resultat2 =
                doubler.compose(ajouterDix);

        System.out.println("Résultat compose : " + resultat2.apply(5));

        // Composition de trois fonctions
        Function<Integer, Integer> triple = n -> n * 3;

        Function<Integer, Integer> resultat3 =
                doubler.andThen(ajouterDix).andThen(triple);

        System.out.println("Résultat de trois fonctions : " + resultat3.apply(5));
    }
}

