
package com.example.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercice5 {

    public static void main(String[] args) {

        List<Integer> nombres = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 1. Filtrer les nombres pairs
        List<Integer> pairs = nombres.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Nombres pairs : " + pairs);

        // 2. Transformer les nombres en carrés
        List<Integer> carres = nombres.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Carrés : " + carres);

        // 3. Trier les nombres
        List<Integer> decroissant = nombres.stream()
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());

        System.out.println("Ordre décroissant : " + decroissant);

        // 4. Calculer la somme
        int somme = nombres.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Somme : " + somme);

        // 5. Compter les nombres supérieurs à 5
        long compteur = nombres.stream()
                .filter(n -> n > 5)
                .count();

        System.out.println("Nombre supérieur à 5 : " + compteur);
    }
}
