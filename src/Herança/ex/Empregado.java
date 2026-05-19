package Herança.ex;

public abstract class Empregado {
    protected String nome;
    protected long matricula;

    public Empregado(String nome, long matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }
    //Método abstrato - obriga a subclasse
    public abstract double calcularSalario();

    //Método concreto - herdado por todas
    public String getDados(){
        return matricula + " - " + nome + "| Salario: " + calcularSalario();
    }
}
