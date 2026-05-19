package Exercicios.ex3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<ItemCardapio> lista = new ArrayList<>();

        lista.add(new Prato("macarrão", 30.00));
        lista.add(new Prato("risotto", 60.00));
        lista.add(new Bebida("refrigerante", 7, false));

        for (ItemCardapio item : lista){
            System.out.println(item.toString());
        }
        System.out.println("*********");
        for (ItemCardapio item : lista){
            System.out.println(item.calcularValor());
        }
    }
}
