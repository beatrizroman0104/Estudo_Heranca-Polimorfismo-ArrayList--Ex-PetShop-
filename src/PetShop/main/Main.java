package PetShop.main;

import PetShop.classes.*;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        PetShop petshop = new PetShop();
        int opcao;

        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "1 - Cadastrar Animal\n"
                    + "2 - Registrar Servico\n"
                    + "3 - Calcular Conta Total\n"
                    + "4 - Exibir Relatorio\n"
                    + "5 - Finalizar"
            ));
            switch (opcao){
                case 1:
                    int tipo = Integer.parseInt(JOptionPane.showInputDialog(
                            "1 - Cachorro\n"
                            + "2 - Gato\n"
                            + "3 - Passaro"
                    ));

                    String nome = JOptionPane.showInputDialog("Nome:");
                    double peso = Double.parseDouble(JOptionPane.showInputDialog("Peso:"));

                    if (tipo == 1){
                        petshop.cadastrarAnimal(new Cachorro(nome, peso));
                    } else if (tipo == 2) {
                        String pelagem = JOptionPane.showInputDialog("Pelagem(curto/longo): ");
                        petshop.cadastrarAnimal(new Gato(nome, peso, pelagem));
                    } else if (tipo == 3) {
                        petshop.cadastrarAnimal(new Passaro(nome, peso));
                    }
                    JOptionPane.showInputDialog(null, "Animal cadastrado!");
                    break;

                case 2:
                    if (petshop.getAnimais().isEmpty()){
                        JOptionPane.showInputDialog(null, "Nenhum animal cadastrado!");
                        break;
                    }
                    String lista = "";

                    for (int i = 0; i < petshop.getAnimais().size(); i++){
                        lista += i + " - " + petshop.getAnimais().get(i) + "\n";
                    }

                    int indice = Integer.parseInt(JOptionPane.showInputDialog("Escolha o animal:\n\n" + lista));

                    Animal animal = petshop.getAnimais().get(indice);
                    int servico = Integer.parseInt(JOptionPane.showInputDialog("1 - Banho\n" + "2 - Consulta"));

                    int duracao = Integer.parseInt(JOptionPane.showInputDialog("Duracao em Minutos:"));

                    if (servico == 1){
                        if (animal instanceof Passaro){
                            JOptionPane.showInputDialog(null, "Passaros n'ao podem tomar banho!");
                        } else {
                            petshop.registrarServico(new Banho(duracao, animal));
                            JOptionPane.showInputDialog(null, "Banho registrado!");
                        }
                    } else {
                        petshop.registrarServico(new Consulta("Consulta", duracao, animal));
                        JOptionPane.showInputDialog(null, "Consulta registrada!");
                    }
                    break;
                case 3:
                    JOptionPane.showInputDialog(null, "Total: R$" + petshop.calcularTotal());
                    break;
                case 4:
                    JOptionPane.showInputDialog(null, petshop.gerarResumo());
                    break;
                case 5:
                    JOptionPane.showInputDialog(null, "Sistema encerrado!");
                    break;
                default:
                    JOptionPane.showInputDialog(null, "Opcao invalida!");
            }
        } while (opcao != 5);
    }
}
