package PetShop.classes;

public class Consulta extends Servico{
    public Consulta(String descricao, int duracaoMinutos, Animal animal) {
        super("Consulta", duracaoMinutos, animal);
    }

    @Override
    public double calcularCusto(Animal a) {
        return a.calcularPrecoBase() + 35.0;
    }
}
