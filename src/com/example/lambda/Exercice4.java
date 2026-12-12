
package com.example.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Exercice4 {

    public static void afficher(String nom) {
        System.out.println("Bonjour " + nom);
    }

    public static void main(String[] args) {

        // 1. Reference vers une méthode statique
        Consumer<String> message = Exercice4::afficher;

        message.accept("Sara");
        message.accept("Ali");

        // 2. Reference vers une méthode d'instance
        Function<String, Integer> longueur = String::length;

        System.out.println("Longueur : " + longueur.apply("Java"));

        // 3. Reference vers une méthode d'instance d'un objet
        List<String> noms = Arrays.asList("Sara", "Ali", "Mouna");

        noms.forEach(System.out::println);
    }
}

