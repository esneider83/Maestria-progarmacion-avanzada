public class Chef {
    String nombre;
    int experiencia;
    String especialidad;

    public Chef(String nombre, int experiencia, String especialidad) {
        this.nombre = nombre;
        this.experiencia = experiencia;
        this.especialidad = especialidad;
    }

    public void cocinar() {
        System.out.println("El chef " + nombre + " cocina");
    }
}
