package SupplierExemple;

import java.util.List;

import java.util.function.Supplier;
import java.util.stream.Stream;

public class SupplierExe {
    public static void main(String[] args) {
        Supplier<String> texto = () -> "Bem vindo ao Jogo";

        List<String> listatexto = Stream.generate(texto)
                .limit(3)
                .toList();

        listatexto.forEach(System.out::println);

        List<String> listaTexto2 = Stream.generate(() -> "Bem vindo ao jogo 2")
                .limit(3)
                .toList();

        listaTexto2.forEach(System.out::println);
    }
}
