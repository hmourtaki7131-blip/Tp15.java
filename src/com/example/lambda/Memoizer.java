
package com.example.lambda;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class Memoizer<T, R> {

    private final Map<T, R> cache = new HashMap<>();

    public R calculer(T argument, Function<T, R> fonction) {

        if (cache.containsKey(argument)) {
            System.out.println("Résultat trouvé dans le cache !");
            return cache.get(argument);
        }

        R resultat = fonction.apply(argument);

        cache.put(argument, resultat);

        System.out.println("Nouveau calcul effectué !");

        return resultat;
    }
}


