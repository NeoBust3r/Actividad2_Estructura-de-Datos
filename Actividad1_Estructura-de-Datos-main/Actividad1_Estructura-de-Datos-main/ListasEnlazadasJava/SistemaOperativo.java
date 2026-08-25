// Modulo que simula la administracion de procesos.
public class SistemaOperativo {

    private final Cola<Proceso> procesosPendientes;
    private final Pila<String> historial;

    // Crea un sistema sin procesos.
    public SistemaOperativo() {
        procesosPendientes = new Cola<>();
        historial = new Pila<>();
    }

    // Agrega un proceso a la cola de pendientes.
    public void agregarProceso(Proceso proceso) {
        procesosPendientes.enqueue(proceso);
        historial.push("Agregado: " + proceso);
    }

    // Ejecuta el proceso que llego primero.
    public Proceso ejecutarProceso() {
        Proceso proceso = procesosPendientes.dequeue();
        if (proceso != null) {
            historial.push("Ejecutado: " + proceso);
        }
        return proceso;
    }

    // Consulta el siguiente proceso sin quitarlo.
    public Proceso consultarSiguiente() {
        return procesosPendientes.peek();
    }

    // Regresa la ultima accion realizada.
    public String consultarUltimaAccion() {
        return historial.peek();
    }

    // Muestra los procesos pendientes.
    public void mostrarProcesosPendientes() {
        procesosPendientes.mostrar();
    }

    // Regresa cuantos procesos siguen pendientes.
    public int procesosPendientes() {
        return procesosPendientes.getSize();
    }

    // Regresa cuantas acciones hay en el historial.
    public int accionesRegistradas() {
        return historial.getSize();
    }
}
