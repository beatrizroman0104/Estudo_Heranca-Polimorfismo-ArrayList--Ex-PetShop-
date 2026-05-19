package ArrayList.ex;

public class SistemaLogística {
    public void processarEntrega(Entrega entrega){
        String tipo;

        if (entrega instanceof EntregaExpresso){
            tipo = "Expresso";
        } else if (entrega instanceof EntregaInternacional){
            tipo = "Internacional";
        } else {
            tipo = "Normal";
        }

        System.out.println("Destino: " + entrega.getDestino() + " -Distância: " + entrega.getDistancia() + " km" + " -Tempo de Entrega (" +tipo + "): " + entrega.calcularTempoEntrega() + " dias.");
    }
}
