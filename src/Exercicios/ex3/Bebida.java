package Exercicios.ex3;

public class Bebida extends ItemCardapio{
    private boolean alcoolica;

    public Bebida(String nome, double precoBase, boolean alcoolica) {
        super(nome, precoBase);
        this.alcoolica = alcoolica;
    }

    @Override
    public double calcularValor() {
        return alcoolica ? precoBase * 1.20 : precoBase;
    }

    @Override
    public String toString() {
        return "Bebida{" +
                "alcoolica=" + alcoolica +
                ", nome='" + nome + '\'' +
                ", precoBase=" + precoBase +
                '}';
    }
}
