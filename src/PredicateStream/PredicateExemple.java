package PredicateStream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExemple {
    public static void main(String[] args) {
        List<String> palavras = Arrays.asList("Pedro","Joao","Henrique","Josefa","jeovana","luis");

        Predicate<String> tamanhoNome = p -> p.length() < 5;

        palavras.stream().filter(tamanhoNome).forEach(System.out::println);

        palavras.stream()
                .filter(p -> p.length() > 6)
                .forEach(System.out::println);
    }
}
