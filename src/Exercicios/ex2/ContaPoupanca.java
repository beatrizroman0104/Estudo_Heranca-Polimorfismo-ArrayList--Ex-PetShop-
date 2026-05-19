package Exercicios.ex2;

public class ContaPoupanca extends Conta{
    private double taxaRendimento;

    public ContaPoupanca(String numero, double saldo, double taxaRendimento) {
        super(numero, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double aplicarRendimento(){
        return saldo += saldo * taxaRendimento;
    }
}
