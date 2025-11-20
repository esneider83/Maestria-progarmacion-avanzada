public class RestauranteMain {
    public static void main(String[] args) {

        System.out.println("=== INICIANDO SISTEMA DEL RESTAURANTE ===\n");

        // Crear platos
        Plato p1 = new Plato("Pizza Margarita", 25.0, "Italiana");
        Plato p2 = new Plato("Hamburguesa BBQ", 18.5, "Americana");
        Plato p3 = new Plato("Sushi Roll", 30.0, "Japonesa");

        System.out.println("Platos creados:");
        p1.preparar();
        p2.preparar();
        p3.preparar();
        System.out.println();

        // Crear pedido
        Pedido pedido = new Pedido(p1, p2, p3);
        System.out.println("Pedido creado.");
        pedido.mostrarPedido();
        System.out.println();

        // Crear mesa
        Mesa mesa = new Mesa(4, 6, true);
        System.out.println("Mesa creada.");
        mesa.ocupar();
        System.out.println();

        // Crear chef
        Chef chef = new Chef("Juan Pérez", 10, "Cocina Internacional");
        System.out.println("Chef asignado.");
        chef.cocinar();
        System.out.println();

        // Crear factura
        Factura factura = new Factura(pedido, mesa, chef);
        System.out.println("Factura generada:");
        factura.generarFactura();

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}

