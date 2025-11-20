public class Pedido {
    Plato plato1;
    Plato plato2;
    Plato plato3;

    public Pedido(Plato p1, Plato p2, Plato p3) {
        this.plato1 = p1;
        this.plato2 = p2;
        this.plato3 = p3;
    }

    public void mostrarPedido() {
        System.out.println("platos del pedido: ");
        plato1.preparar();
        plato2.preparar();
        plato3.preparar();
    }
}
