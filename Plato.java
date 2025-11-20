public class Plato {
    String nombre;
    double precio;
    String categoria;

    public Plato(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public void preparar() {
        System.out.println("se esta preparando el plato: " + nombre);
    }
}
