
package com.example.lambda;

import java.util.function.Predicate;

public class Exercice8 {

    public static void main(String[] args) {

        // Validation du nom
        Predicate<String> nomValide =
                nom -> nom != null && !nom.trim().isEmpty();

        // Validation de l'âge
        Predicate<Integer> ageValide =
                age -> age != null && age >= 18;

        // Validation de l'email
        Predicate<String> emailValide =
                email -> email != null && email.contains("@")
                        && email.contains(".");

        String nom = "Sara";
        int age = 20;
        String email = "sara@gmail.com";

        System.out.println("Nom valide : " + nomValide.test(nom));
        System.out.println("Age valide : " + ageValide.test(age));
        System.out.println("Email valide : " + emailValide.test(email));

        // Combiner plusieurs validations
        boolean utilisateurValide =
                nomValide.test(nom)
                && ageValide.test(age)
                && emailValide.test(email);

        System.out.println("Utilisateur valide : " + utilisateurValide);
    }
}

