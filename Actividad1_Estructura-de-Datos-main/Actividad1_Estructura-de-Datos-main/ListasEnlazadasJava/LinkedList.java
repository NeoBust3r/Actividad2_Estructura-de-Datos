public class LinkedList<T> {

    // Valores para identificar cada tipo de lista.
    public static final int SIMPLE = 1;
    public static final int DOBLE = 2;
    public static final int CIRCULAR = 3;

    private Node<T> head;
    private Node<T> tail;
    private int size;
    private final int tipoLista;

    // Crea una lista vacia.
    public LinkedList(int tipoLista) {
        this.tipoLista = tipoLista;
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Agrega un dato al final.
    public void insertar(T data) {

        Node<T> nuevo = new Node<>(data);

        if (head == null) {
            head = nuevo;
            tail = nuevo;

            // En la circular, el primer nodo apunta a si mismo.
            if (tipoLista == CIRCULAR) {
                head.setNext(head);
            }

            size++;
            return;
        }

        switch (tipoLista) {
            case SIMPLE -> {
                tail.setNext(nuevo);
                tail = nuevo;
            }
            case DOBLE -> {
                tail.setNext(nuevo);
                nuevo.setPrevious(tail);
                tail = nuevo;
            }
            case CIRCULAR -> {
                nuevo.setNext(head);
                tail.setNext(nuevo);
                tail = nuevo;
            }
            default -> {
            }
        }

        size++;
    }

    // Agrega un dato al inicio de la lista.
    public void insertarInicio(T data) {
        Node<T> nuevo = new Node<>(data);

        if (head == null) {
            head = nuevo;
            tail = nuevo;
            if (tipoLista == CIRCULAR) {
                head.setNext(head);
            }
        } else if (tipoLista == DOBLE) {
            nuevo.setNext(head);
            head.setPrevious(nuevo);
            head = nuevo;
        } else if (tipoLista == CIRCULAR) {
            nuevo.setNext(head);
            head = nuevo;
            tail.setNext(head);
        } else {
            nuevo.setNext(head);
            head = nuevo;
        }

        size++;
    }

    // Regresa el primer dato sin eliminarlo.
    public T getPrimero() {
        if (head == null) {
            return null;
        }
        return head.getData();
    }

    // Elimina y regresa el primer dato.
    public T eliminarInicio() {
        if (head == null) {
            return null;
        }

        T dato = head.getData();

        if (size == 1) {
            head = null;
            tail = null;
        } else if (tipoLista == DOBLE) {
            head = head.getNext();
            head.setPrevious(null);
        } else if (tipoLista == CIRCULAR) {
            head = head.getNext();
            tail.setNext(head);
        } else {
            head = head.getNext();
        }

        size--;
        return dato;
    }

    // Elimina el primer nodo que tenga ese dato.
    public boolean eliminar(T data) {

        if (head == null) {
            return false;
        }

        // Primero revisamos si se debe eliminar el inicio.
        if (head.getData().equals(data)) {

            if (size == 1) {
                head = null;
                tail = null;
                size = 0;
                return true;
            }

            switch (tipoLista) {
                case SIMPLE -> head = head.getNext();
                case DOBLE -> {
                    head = head.getNext();
                    head.setPrevious(null);
                }
                case CIRCULAR -> {
                    head = head.getNext();
                    tail.setNext(head);
                }
                default -> {
                }
            }

            size--;
            return true;
        }

        Node<T> actual = head;

        // Recorremos la lista buscando el dato.
        while (actual != null) {

            Node<T> siguiente = actual.getNext();

            if (siguiente != null && siguiente.getData().equals(data)) {

                switch (tipoLista) {
                    case SIMPLE -> {
                        actual.setNext(siguiente.getNext());
                        if (siguiente == tail) {
                            tail = actual;
                        }
                    }
                    case DOBLE -> {
                        actual.setNext(siguiente.getNext());
                        if (siguiente.getNext() != null) {
                            siguiente.getNext().setPrevious(actual);
                        }
                        if (siguiente == tail) {
                            tail = actual;
                        }
                    }
                    case CIRCULAR -> {
                        actual.setNext(siguiente.getNext());
                        if (siguiente == tail) {
                            tail = actual;
                        }
                    }
                    default -> {
                    }
                }

                size--;
                return true;
            }

            actual = siguiente;

            // En la circular paramos al regresar al inicio.
            if (tipoLista == CIRCULAR && actual == head) {
                break;
            }
        }

        return false;
    }

    // Revisa si un dato existe en la lista.
    public boolean buscar(T data) {

        if (head == null) {
            return false;
        }

        Node<T> actual = head;

        while (actual != null) {

            if (actual.getData().equals(data)) {
                return true;
            }

            actual = actual.getNext();

            // En la circular paramos al volver al inicio.
            if (tipoLista == CIRCULAR && actual == head) {
                break;
            }
        }

        return false;
    }

    // Imprime todos los datos de la lista.
    public void mostrar() {

        if (head == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        Node<T> actual = head;

        System.out.print("Lista: ");

        while (actual != null) {

            System.out.print(actual.getData());

            actual = actual.getNext();

            if (actual != null) {
                System.out.print(" -> ");
            }

            // En la circular paramos al volver al primer nodo.
            if (tipoLista == CIRCULAR && actual == head) {
                break;
            }
        }

        System.out.println();
    }

    // Regresa cuantos nodos tiene la lista.
    public int getSize() {
        return size;
    }

    // Regresa el tipo de lista actual.
    public int getTipoLista() {
        return tipoLista;
    }

    // Revisa si no hay nodos.
    public boolean estaVacia() {
        return head == null;
    }

    // Borra todos los nodos.
    public void limpiar() {
        head = null;
        tail = null;
        size = 0;
    }
}

