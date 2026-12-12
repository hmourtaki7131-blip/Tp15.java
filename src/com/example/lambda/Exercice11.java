
package com.example.lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Exercice11 {

    public static void main(String[] args) {

        List<String> noms = new ArrayList<>(
                Arrays.asList("Sara", "Ali", "Mouna", "Youssef", "Amal")
        );

        // 1. Tri alphabétique
        noms.sort((a, b) -> a.compareTo(b));

        System.out.println("Ordre alphabétique : " + noms);

        // 2. Tri alphabétique inverse
        noms.sort((a, b) -> b.compareTo(a));

        System.out.println("Ordre inverse : " + noms);

        // 3. Tri selon la longueur des noms
        noms.sort(Comparator.comparingInt(nom -> nom.length()));

        System.out.println("Tri par longueur : " + noms);

        // 4. Tri par longueur décroissante
        noms.sort(Comparator.comparingInt(String::length).reversed());

        System.out.println("Longueur décroissante : " + noms);
    }
}
