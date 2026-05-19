package Exercicios.ex2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Conta> lista = new ArrayList<>();

        lista.add(new ContaCorrente("1A", 1000, 5000));
        lista.add(new ContaPoupanca("2B", 2000, 20));

        for (Conta conta : lista){
            conta.depositar(2000);
            System.out.println(conta.getSaldoDisponivel());
        }

        System.out.println("Com rendimento");
        for (Conta conta : lista){
            if (conta instanceof ContaPoupanca){
                ((ContaPoupanca) conta).aplicarRendimento();
            }
            System.out.println("**********");
            System.out.println(conta.getSaldoDisponivel());
        }
    }
}
