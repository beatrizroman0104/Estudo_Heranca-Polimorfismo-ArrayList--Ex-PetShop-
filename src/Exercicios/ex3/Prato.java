package Exercicios.ex3;

public class Prato extends ItemCardapio{
    public Prato(String nome, double precoBase) {
        super(nome, precoBase);
    }

    @Override
    public double calcularValor() {
        return precoBase * 1.10;
    }

    @Override
    public String toString() {
        return "Prato{" +
                "nome='" + nome + '\'' +
                ", precoBase=" + precoBase +
                '}';
    }
}
