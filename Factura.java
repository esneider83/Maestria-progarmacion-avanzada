public class Factura {
    Pedido pedido;
    Mesa mesa;
    Chef chef;

    public Factura(Pedido pedido, Mesa mesa, Chef chef) {
        this.pedido = pedido;
        this.mesa = mesa;
        this.chef = chef;
    }

    public void generarFactura() {
        mesa.ocupar();
        chef.cocinar();
        pedido.mostrarPedido();
        System.out.println("Factura lista.");
    }
}
