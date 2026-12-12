
package com.example.lambda;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class ComptageTodo {

    public static void main(String[] args) {

        Path dossier = Paths.get("src");

        try (Stream<Path> fichiers = Files.walk(dossier)) {

            long total = fichiers
                    .filter(Files::isRegularFile)
                    .mapToLong(fichier -> {

                        try (Stream<String> lignes = Files.lines(fichier)) {

                            return lignes
                                    .filter(ligne -> ligne.contains("TODO"))
                                    .count();

                        } catch (IOException e) {
                            System.out.println("Erreur : " + fichier);
                            return 0L;
                        }

                    })
                    .sum();

            System.out.println("Nombre total de TODO : " + total);

        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du dossier.");
            e.printStackTrace();
        }
    }
}