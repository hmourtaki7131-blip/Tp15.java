
package com.example.lambda;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Exercice3 {

    public static void main(String[] args) {

        // 1. Predicate : tester une condition
        Predicate<Integer> estPair = n -> n % 2 == 0;

        System.out.println("10 est pair : " + estPair.test(10));
        System.out.println("7 est pair : " + estPair.test(7));

        // 2. Function : transformer une valeur
        Function<Integer, Integer> carre = n -> n * n;

        System.out.println("Carré de 5 : " + carre.apply(5));

        // 3. Consumer : consommer une valeur
        Consumer<String> afficher = nom ->
                System.out.println("Bonjour " + nom);

        afficher.accept("Sara");

        // 4. Supplier : fournir une valeur
        Supplier<String> message = () -> "Bienvenue en Java";

        System.out.println(message.get());
    }
}

