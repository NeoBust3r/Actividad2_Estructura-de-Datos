// Pila basada en una lista ligada.
public class Pila<T> {

    private final LinkedList<T> elementos;

    // Crea una pila vacia.
    public Pila() {
        elementos = new LinkedList<>(LinkedList.SIMPLE);
    }

    // Agrega un elemento en el tope.
    public void push(T dato) {
        elementos.insertarInicio(dato);
    }

    // Quita y regresa el elemento del tope.
    public T pop() {
        return elementos.eliminarInicio();
    }

    // Regresa el elemento del tope sin quitarlo.
    public T peek() {
        return elementos.getPrimero();
    }

    // Revisa si la pila esta vacia.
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
}
