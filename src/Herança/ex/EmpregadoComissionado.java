package Herança.ex;

public class EmpregadoComissionado extends Empregado{
    private int totalDeHorasTrabalhadas;
    private double valorDaHoraTrabalhada;

    public EmpregadoComissionado(String nome, long matricula, int totalDeHorasTrabalhadas, double valorDaHoraTrabalhada) {
        super(nome, matricula);
        this.totalDeHorasTrabalhadas = totalDeHorasTrabalhadas;
        this.valorDaHoraTrabalhada = valorDaHoraTrabalhada;
    }

    public int getTotalDeHorasTrabalhadas() {
        return totalDeHorasTrabalhadas;
    }

    public void setTotalDeHorasTrabalhadas(int totalDeHorasTrabalhadas) {
        this.totalDeHorasTrabalhadas = totalDeHorasTrabalhadas;
    }

    public double getValorDaHoraTrabalhada() {
        return valorDaHoraTrabalhada;
    }

    public void setValorDaHoraTrabalhada(double valorDaHoraTrabalhada) {
        this.valorDaHoraTrabalhada = valorDaHoraTrabalhada;
    }

    @Override
    public double calcularSalario() {
        return totalDeHorasTrabalhadas * valorDaHoraTrabalhada;
    }

    @Override
    public String toString() {
        return "EmpregadoComissionado{" +
                "totalDeHorasTrabalhadas=" + totalDeHorasTrabalhadas +
                ", valorDaHoraTrabalhada=" + valorDaHoraTrabalhada +
                ", nome='" + nome + '\'' +
                ", matricula=" + matricula +
                '}';
    }
}
