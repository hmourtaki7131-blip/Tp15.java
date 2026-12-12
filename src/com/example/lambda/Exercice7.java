
package com.example.lambda;

import java.util.function.Function;

public class Exercice7 {

    public static void main(String[] args) {

        // Fonction normale avec gestion des exceptions
        Function<String, Integer> convertir = texte -> {
            try {
                return Integer.parseInt(texte);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : valeur non valide !");
                return 0;
            }
        };

        int resultat1 = convertir.apply("123");
        int resultat2 = convertir.apply("abc");

        System.out.println("Premier résultat : " + resultat1);
        System.out.println("Deuxième résultat : " + resultat2);
    }
}
