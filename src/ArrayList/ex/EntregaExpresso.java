package ArrayList.ex;

public class EntregaExpresso extends Entrega{
    public EntregaExpresso(String destino, double distancia) {
        super(destino, distancia);
    }

    @Override
    public double calcularTempoEntrega() {
        return (getDistancia() / 100) * 0.5;
    }

}
