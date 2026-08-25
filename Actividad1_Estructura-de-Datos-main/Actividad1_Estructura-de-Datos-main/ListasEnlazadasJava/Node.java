// Esta clase representa un nodo.
public class Node<T> {

    private T data;
    private Node<T> next;
    private Node<T> previous;

    // Crea un nodo con un dato.
    public Node(T data) {
        this.data = data;
        this.next = null;
        this.previous = null;
    }

    // Regresa el dato guardado.
    public T getData() {
        return data;
    }

    // Cambia el dato guardado.
    public void setData(T data) {
        this.data = data;
    }

    // Regresa el siguiente nodo.
    public Node<T> getNext() {
        return next;
    }

    // Guarda cual es el siguiente nodo.
    public void setNext(Node<T> next) {
        this.next = next;
    }

    // Regresa el nodo anterior.
    public Node<T> getPrevious() {
        return previous;
    }

    // Guarda cual es el nodo anterior.
    public void setPrevious(Node<T> previous) {
        this.previous = previous;
    }

    // Convierte el dato a texto para mostrarlo.
    @Override
    public String toString() {
        return String.valueOf(data);
    }
}

