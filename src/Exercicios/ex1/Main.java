package Exercicios.ex1;

import java.lang.annotation.ElementType;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista = new ArrayList<>();

        lista.add(new Carro("A1", "BMW", 4));
        lista.add(new Carro("B2", "Hyundai", 4));
        lista.add(new Moto("C3", "Harley", 1000));

        for (Veiculo veiculo : lista ){
            System.out.println(veiculo.toString());
        }
    }
}
