
package com.example.lambda;

public class Exercice1 {

    public static void main(String[] args) {

        // Lambda expression sans paramètre
        Runnable message = () -> System.out.println("Bonjour Java Lambda !");

        message.run();

        // Lambda expression avec un paramètre
        java.util.function.Consumer<String> afficher =
                nom -> System.out.println("Bonjour " + nom);

        afficher.accept("Arine");

        // Lambda expression avec deux paramètres
        java.util.function.BiFunction<Integer, Integer, Integer> addition =
                (a, b) -> a + b;

        System.out.println("Addition = " + addition.apply(10, 20));
    }
}

