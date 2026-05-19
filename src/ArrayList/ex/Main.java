package ArrayList.ex;

public class Main {
    public static void main(String[] args) {
        SistemaLogística sistema = new SistemaLogística();

        Entrega normal = new Entrega("São Paulo", 300);
        EntregaExpresso expresso = new EntregaExpresso("Rio de Janeiro", 300);
        EntregaInternacional internacional = new EntregaInternacional("Nova York", 8000);

        sistema.processarEntrega(normal);
        sistema.processarEntrega(expresso);
        sistema.processarEntrega(internacional);
    }
}
