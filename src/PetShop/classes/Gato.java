package PetShop.classes;

public class Gato extends Animal{
    private String pelagem;

    public Gato(String nome, double peso, String pelagem) {
        super(nome, peso);
        this.pelagem = pelagem;
    }

    public String getPelagem(){
        return pelagem;
    }

    @Override
    public double calcularPrecoBase() {
        if (pelagem.equalsIgnoreCase("curto")){
            return 45.0;
        } else {
            return 65.0;
        }
    }
}
