package Exercicios.ex2;

public class Conta {
    protected String numero;
    protected double saldo;

    public Conta(String numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depositar(int valor){
        saldo += valor;
    }

    public double getSaldoDisponivel(){
        return saldo;
    }
}
