package PetShop.classes;

public class Banho extends Servico{
    public Banho(int duracaoMinutos, Animal animal) {
        super("Banho", duracaoMinutos, animal);
    }

    @Override
    public double calcularCusto(Animal a) {
        return a.calcularPrecoBase() + (duracaoMinutos * 0.5);
    }
}
