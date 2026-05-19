package PetShop.classes;

import PetShop.interfaces.Calculavel;
import PetShop.interfaces.Relatorio;

import java.util.ArrayList;

public class PetShop implements Relatorio, Calculavel {
    private ArrayList<Animal> animais;
    private ArrayList<Servico> servicos;

    public PetShop(){
        animais = new ArrayList<>();
        servicos = new ArrayList<>();
    }

    public void cadastrarAnimal(Animal a){
        animais.add(a);
    }

    public ArrayList<Animal> getAnimais() {
        return animais;
    }

    public void registrarServico(Servico s){
        servicos.add(s);
    }

    @Override
    public double calcularTotal() {
        double total = 0;

        for (Servico s : servicos){
            total += s.calcularCusto(s.getAnimal());
        }
        return total;
    }

    @Override
    public String gerarResumo() {
        String resumo = "RELATÓRIO DO PETSHOP\n\n";

        for (Servico s : servicos){
            resumo += "Animal: " + s.getAnimal().getNome()
                    + " | Servico: " + s.descricao
                    + " | Valor: R$" + s.calcularCusto(s.getAnimal()) + "\n";
        }

        resumo += "\nTOTAL: R$" + calcularTotal();

        return resumo;
    }
}
