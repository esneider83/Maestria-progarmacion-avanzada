public class Mesa {
    int numero;
    int capacidad;
    boolean disponible;

    public Mesa(int numero, int capacidad, boolean disponible) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.disponible = disponible;
    }

    public void ocupar() {
        System.out.println("La mesa " + numero + " está ocupada");
    }
}
