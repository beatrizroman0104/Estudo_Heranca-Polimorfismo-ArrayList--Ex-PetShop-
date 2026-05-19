package PetShop.classes;

public abstract class Servico {
    protected String descricao;
    protected int duracaoMinutos;
    protected Animal animal;

    public Servico(String descricao, int duracaoMinutos, Animal animal) {
        this.descricao = descricao;
        this.duracaoMinutos = duracaoMinutos;
        this.animal = animal;
    }

    public Animal getAnimal(){
        return animal;
    }

    public abstract double calcularCusto(Animal a);

    public String toString(){
        return descricao + " - " + animal.getNome();
    }
}
