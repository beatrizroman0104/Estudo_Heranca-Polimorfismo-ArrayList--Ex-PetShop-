package Herança.ex;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Empregado> lista = new ArrayList<>();

        lista.add(new EmpregadoComissionado("A", 1, 10, 10));
        lista.add(new EmpregadoHorista("B", 2, 10, 10));
        lista.add(new EmpregadoHorista("C", 3, 10, 10));

        System.out.println();
        for (Empregado empregado : lista){
            System.out.println(empregado);
            System.out.println(empregado.calcularSalario());
        }
    }
}
