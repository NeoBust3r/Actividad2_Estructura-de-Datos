// Cola implementada con la lista ligada propia.
public class Cola<T> {

    private final LinkedList<T> elementos;

    // Crea una cola vacia.
    public Cola() {
        elementos = new LinkedList<>(LinkedList.SIMPLE);
    }

    // Agrega un elemento al final.
    public void enqueue(T dato) {
        elementos.insertar(dato);
    }

    // Quita y regresa el primer elemento.
    public T dequeue() {
        return elementos.eliminarInicio();
    }

    // Regresa el primer elemento sin quitarlo.
    public T peek() {
        return elementos.getPrimero();
    }

    // Revisa si la cola esta vacia.
    public boolean isEmpty() {
        return elementos.estaVacia();
    }

    // Nombre en espanol para mantener el estilo del proyecto.
    public boolean estaVacia() {
        return isEmpty();
    }

    // Regresa la cantidad de elementos.
    public int getSize() {
        return elementos.getSize();
    }

    // Muestra los elementos de la cola.
    public void mostrar() {
        elementos.mostrar();
    }
}
