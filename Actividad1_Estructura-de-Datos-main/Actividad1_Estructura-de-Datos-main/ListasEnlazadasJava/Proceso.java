// Representa un proceso del sistema operativo simulado.
public class Proceso {

    private final int id;
    private final String nombre;

    // Crea un proceso con identificador y nombre.
    public Proceso(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Proceso " + id + " - " + nombre;
    }
}
