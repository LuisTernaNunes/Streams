package ExempleConsumer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Exemple {
    public static void main(String[] args) {
        List<Integer> listaNum = Arrays.asList(1,2,3,4,5,6,7,8);

        Consumer<Integer> imprimirNumPar = n -> {
            if(n % 2 == 0){
                System.out.println(n);
            }
        };

        listaNum.forEach(imprimirNumPar);


        listaNum.forEach(n -> {
            if(n % 2 != 0){
                System.out.println(n);
            }
        });
    }
}
