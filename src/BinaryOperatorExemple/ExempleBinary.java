package BinaryOperatorExemple;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;

public class ExempleBinary {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1,2,4,5,6,7,8,9);

        BinaryOperator<Integer> somar = (n1,n2) -> n1 + n2;

        var soma = numeros.stream().
                reduce(somar);

        System.out.println(soma);

        System.out.println("---------------------------------------");

        var soma2 = numeros.stream()
                .reduce((n1,n2) -> n1 + n2);

        System.out.println(soma2);
        System.out.println("---------------------------------------");
        var soma3 = numeros.stream()
                .reduce(Integer::sum);

        System.out.println(soma3);
    }
}
