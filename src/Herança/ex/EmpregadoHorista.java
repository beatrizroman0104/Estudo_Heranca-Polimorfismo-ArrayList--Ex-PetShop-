package Herança.ex;

public class EmpregadoHorista extends Empregado {
    private double totalDeVendas;
    private double comissao;

    public EmpregadoHorista(String nome, long matricula, double totalDeVendas, double comissao) {
        super(nome, matricula);
        this.totalDeVendas = totalDeVendas;
        this.comissao = comissao;
    }

    public double getTotalDeVendas() {
        return totalDeVendas;
    }

    public void setTotalDeVendas(double totalDeVendas) {
        this.totalDeVendas = totalDeVendas;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public double calcularSalario(){
        return totalDeVendas * comissao / 100;
    }

    @Override
    public String toString() {
        return "EmpregadoHorista{" +
                "totalDeVendas=" + totalDeVendas +
                ", comissao=" + comissao +
                ", nome='" + nome + '\'' +
                ", matricula=" + matricula +
                '}';
    }
}
