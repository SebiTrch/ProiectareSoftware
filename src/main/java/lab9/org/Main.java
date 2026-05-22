package lab9.org;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();
        List<Integer> numere = random.ints(10, 5, 26)
                .boxed()
                .collect(Collectors.toList());
        System.out.println(numere);

        int suma = numere.stream().reduce(0, Integer::sum);
        System.out.println(suma);

        int max = numere.stream().max(Integer::compareTo).orElseThrow();
        int min = numere.stream().min(Integer::compareTo).orElseThrow();
        System.out.println(max + " " + min);

        List<Integer> numereFiltrate = numere.stream()
                .filter(n -> n >= 10 && n <= 20)
                .collect(Collectors.toList());
        System.out.println(numereFiltrate);

        List<Double> numereDouble = numere.stream()
                .map(Integer::doubleValue)
                .collect(Collectors.toList());
        System.out.println(numereDouble);

        boolean contine12 = numere.stream().anyMatch(n -> n == 12);
        System.out.println(contine12);

        String text = "Acesta este un program scris in java pentru expresii lambda";
        List<String> cuvinte = Arrays.asList(text.split(" "));

        List<String> cuvinteLungi = cuvinte.stream()
                .filter(c -> c.length() >= 5)
                .collect(Collectors.toList());
        System.out.println(cuvinteLungi);

        List<String> cuvinteOrdonate = cuvinteLungi.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(cuvinteOrdonate);

        Optional<String> cuvantCuP = cuvinte.stream()
                .filter(c -> c.startsWith("p"))
                .findFirst();

        if (cuvantCuP.isPresent()) {
            System.out.println(cuvantCuP.get());
        }
    }
}