import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {

    private static final BufferedReader reader =
            new BufferedReader(new InputStreamReader(System.in));

    // Aqui se guardan las tres listas del programa.
    private static LinkedList<Object> listaSimple = null;
    private static LinkedList<Object> listaDoble = null;
    private static LinkedList<Object> listaCircular = null;

    // Guarda el tipo de lista que se esta usando.
    private static int tipoListaActual = -1;

    // Lista que contiene los contactos.
    private static LinkedList<Object> contactosActuales = null;

    public static void main(String[] args) {

        int opcion;

        // El programa sigue mostrando el menu hasta elegir salir.
        System.out.println("======================================");
        System.out.println("      SISTEMA DE LISTAS ENLAZADAS");
        System.out.println("======================================");

        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1 -> seleccionarLista();
                case 2 -> insertarElemento();
                case 3 -> eliminarElemento();
                case 4 -> buscarElemento();
                case 5 -> mostrarLista();
                case 6 -> DataTypeExamples.mostrarEjemplos();
                case 7 -> gestionarContactos();
                case 8 -> mostrarPilaYCola();
                case 9 -> gestionarSistemaOperativo();
                case 10 -> mostrarConversiones();
                case 11 -> System.out.println("\nPrograma finalizado.");
                default -> System.out.println("\nOpcion no valida.");
            }

        } while (opcion != 11);

    }

    // Muestra las opciones principales.
    private static void mostrarMenuPrincipal() {

        System.out.println("\n======================================");
        System.out.println("              MENU PRINCIPAL");
        System.out.println("======================================");

        if (tipoListaActual == -1) {
            System.out.println("Lista actual: No seleccionada");
        } else {
            LinkedList<Object> lista = getListaActual();
            System.out.println("Lista actual: "
                    + nombreTipoLista(tipoListaActual)
                    + " (" + lista.getSize() + " elementos)");
        }

        System.out.println("--------------------------------------");
        System.out.println("1. Seleccionar tipo de lista");
        System.out.println("2. Insertar elemento");
        System.out.println("3. Eliminar elemento");
        System.out.println("4. Buscar elemento");
        System.out.println("5. Mostrar lista");
        System.out.println("6. Ejemplos de tipos de datos");
        System.out.println("7. Gestion de contactos");
        System.out.println("8. Probar pila y cola");
        System.out.println("9. Sistema operativo simulado");
        System.out.println("10. Convertir infija a postfija");
        System.out.println("11. Salir");
        System.out.println("======================================");
    }

    // Regresa la lista que esta seleccionada.
    private static LinkedList<Object> getListaActual() {

        return switch (tipoListaActual) {
            case LinkedList.SIMPLE -> listaSimple;
            case LinkedList.DOBLE -> listaDoble;
            case LinkedList.CIRCULAR -> listaCircular;
            default -> null;
        };
    }

    // Guarda una lista en la variable que le corresponde.
    private static void setListaActual(LinkedList<Object> lista) {

        switch (tipoListaActual) {
            case LinkedList.SIMPLE -> listaSimple = lista;
            case LinkedList.DOBLE -> listaDoble = lista;
            case LinkedList.CIRCULAR -> listaCircular = lista;
            default -> {
            }
        }
    }

    // Permite escoger el tipo de lista.
    private static void seleccionarLista() {

        System.out.println("\n--- SELECCIONAR LISTA ---");
        System.out.println("1. Lista simplemente enlazada");
        System.out.println("2. Lista doblemente enlazada");
        System.out.println("3. Lista circular");

        int tipo = leerEntero("Seleccione el tipo de lista: ");

        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo de lista no valido.");
            return;
        }

        // Guardamos la opcion elegida.
        tipoListaActual = tipo;

        // Si todavia no existe, la creamos.
        if (getListaActual() == null) {
            setListaActual(new LinkedList<>(tipo));
            System.out.println("Lista creada: " + nombreTipoLista(tipo));
        } else {
            System.out.println("Lista recuperada: " + nombreTipoLista(tipo)
                    + " (" + getListaActual().getSize() + " elementos)");
        }
    }

    // Pide un dato y lo agrega a la lista.
    private static void insertarElemento() {

        if (!hayListaSeleccionada()) {
            return;
        }

        System.out.println("\n--- INSERTAR ELEMENTO ---");
        System.out.println("1. Entero");
        System.out.println("2. Decimal");
        System.out.println("3. Texto");

        int tipo = leerEntero("Seleccione el tipo de dato: ");

        Object dato;

        switch (tipo) {
            case 1 -> dato = leerEntero("Ingrese un numero entero: ");
            case 2 -> dato = leerDouble("Ingrese un numero decimal: ");
            case 3 -> dato = leerTexto("Ingrese un texto: ");
            default -> {
                System.out.println("Tipo de dato no valido.");
                return;
            }
        }

        getListaActual().insertar(dato);

        System.out.println("Elemento agregado correctamente.");
    }

    // Elimina un dato de la lista.
    private static void eliminarElemento() {

        if (!hayListaSeleccionada()) {
            return;
        }

        System.out.println("\n--- ELIMINAR ELEMENTO ---");
        String dato = leerTexto("Ingrese el elemento que desea eliminar: ");

        boolean eliminado = eliminarPorTexto(dato);

        if (eliminado) {
            System.out.println("Elemento eliminado correctamente.");
        } else {
            System.out.println("El elemento no se encontro.");
        }
    }

    // Busca un dato en la lista.
    private static void buscarElemento() {

        if (!hayListaSeleccionada()) {
            return;
        }

        System.out.println("\n--- BUSCAR ELEMENTO ---");
        String dato = leerTexto("Ingrese el elemento que desea buscar: ");

        if (buscarPorTexto(dato)) {
            System.out.println("El elemento se encuentra en la lista.");
        } else {
            System.out.println("El elemento no se encuentra en la lista.");
        }
    }

    // Muestra los datos de la lista.
    private static void mostrarLista() {

        if (!hayListaSeleccionada()) {
            return;
        }

        System.out.println("\n--- CONTENIDO DE LA LISTA ---");
        getListaActual().mostrar();

        System.out.println("Cantidad de elementos: "
                + getListaActual().getSize());
    }

    // Menu para trabajar con contactos.
    private static void gestionarContactos() {

        int opcion;

        do {
            mostrarMenuContactos();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1 -> crearListaContactos();
                case 2 -> agregarContacto();
                case 3 -> mostrarContactos();
                case 4 -> buscarContacto();
                case 5 -> eliminarContacto();
                case 6 -> System.out.println("\nRegresando al menu principal...");
                default -> System.out.println("Opcion no valida.");
            }

        } while (opcion != 6);
    }

    // Muestra las opciones de contactos.
    private static void mostrarMenuContactos() {

        System.out.println("\n======================================");
        System.out.println("         GESTION DE CONTACTOS");
        System.out.println("======================================");

        if (contactosActuales == null) {
            System.out.println("Estado: No hay lista de contactos");
        } else {
            System.out.println("Estado: Lista de contactos activa ("
                    + contactosActuales.getSize() + " contactos)");
        }

        System.out.println("--------------------------------------");
        System.out.println("1. Crear lista de contactos");
        System.out.println("2. Agregar contacto");
        System.out.println("3. Mostrar contactos");
        System.out.println("4. Buscar contacto");
        System.out.println("5. Eliminar contacto");
        System.out.println("6. Regresar");
        System.out.println("======================================");
    }

    // Crea una lista para guardar contactos.
    private static void crearListaContactos() {

        System.out.println("\n--- CREAR LISTA DE CONTACTOS ---");
        System.out.println("Seleccione el tipo de lista:");
        System.out.println("1. Simplemente enlazada");
        System.out.println("2. Doblemente enlazada");
        System.out.println("3. Circular");

        int tipo = leerEntero("Tipo: ");

        if (tipo >= 1 && tipo <= 3) {
            contactosActuales = new LinkedList<>(tipo);
            System.out.println("Lista de contactos creada exitosamente.");
        } else {
            System.out.println("Tipo de lista no valido.");
        }
    }

    // Pide los datos y agrega un contacto.
    private static void agregarContacto() {

        if (contactosActuales == null) {
            System.out.println(
                    "\nPrimero debe crear una lista de contactos."
            );
            return;
        }

        System.out.println("\n--- AGREGAR CONTACTO ---");

        String nombre = leerTexto("Ingrese el nombre: ");
        String direccion = leerTexto("Ingrese la direccion: ");
        String telefono = leerTexto("Ingrese el telefono: ");

        DataTypeExamples.Contacto contacto = 
            new DataTypeExamples.Contacto(nombre, direccion, telefono);
        contactosActuales.insertar(contacto);

        System.out.println("Contacto agregado correctamente.");
    }

    // Muestra todos los contactos guardados.
    private static void mostrarContactos() {

        if (contactosActuales == null) {
            System.out.println(
                    "\nNo hay una lista de contactos creada."
            );
            return;
        }

        if (contactosActuales.estaVacia()) {
            System.out.println("\nNo hay contactos en la lista.");
            return;
        }

        System.out.println("\n--- CONTACTOS ---");
        contactosActuales.mostrar();
        System.out.println("Total de contactos: " + contactosActuales.getSize());
    }

    // Busca un contacto usando su nombre.
    private static void buscarContacto() {

        if (contactosActuales == null) {
            System.out.println(
                    "\nNo hay una lista de contactos creada."
            );
            return;
        }

        System.out.println("\n--- BUSCAR CONTACTO ---");
        String nombre = leerTexto("Ingrese el nombre a buscar: ");

        if (contactosActuales.buscar(nombre)) {
            System.out.println("Contacto encontrado.");
        } else {
            System.out.println("Contacto no encontrado.");
        }
    }

    // Elimina un contacto usando su nombre.
    private static void eliminarContacto() {

        if (contactosActuales == null) {
            System.out.println(
                    "\nNo hay una lista de contactos creada."
            );
            return;
        }

        System.out.println("\n--- ELIMINAR CONTACTO ---");
        String nombre = leerTexto("Ingrese el nombre del contacto a eliminar: ");

        if (contactosActuales.eliminar(nombre)) {
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("Contacto no encontrado.");
        }
    }

    // Muestra las operaciones basicas de pila y cola.
    private static void mostrarPilaYCola() {
        Pila<Character> pila = new Pila<>();
        pila.push('A');
        pila.push('B');

        Cola<Character> cola = new Cola<>();
        cola.enqueue('A');
        cola.enqueue('B');

        System.out.println("\n--- PILA ---");
        System.out.println("Peek: " + pila.peek());
        System.out.println("Pop: " + pila.pop());
        System.out.println("Nuevo tope: " + pila.peek());

        System.out.println("\n--- COLA ---");
        System.out.println("Peek: " + cola.peek());
        System.out.println("Dequeue: " + cola.dequeue());
        System.out.println("Nuevo frente: " + cola.peek());
    }

    // Permite probar la cola de procesos y el historial de acciones.
    private static void gestionarSistemaOperativo() {
        SistemaOperativo sistema = new SistemaOperativo();
        int opcion;

        do {
            System.out.println("\n--- SISTEMA OPERATIVO SIMULADO ---");
            System.out.println("1. Agregar proceso");
            System.out.println("2. Mostrar procesos pendientes");
            System.out.println("3. Consultar siguiente proceso");
            System.out.println("4. Ejecutar proceso");
            System.out.println("5. Consultar ultima accion");
            System.out.println("6. Regresar");
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1 -> {
                    int id = leerEntero("Ingrese el id: ");
                    String nombre = leerTexto("Ingrese el nombre: ");
                    sistema.agregarProceso(new Proceso(id, nombre));
                    System.out.println("Proceso agregado.");
                }
                case 2 -> sistema.mostrarProcesosPendientes();
                case 3 -> System.out.println(
                        "Siguiente: " + sistema.consultarSiguiente());
                case 4 -> System.out.println(
                        "Ejecutado: " + sistema.ejecutarProceso());
                case 5 -> System.out.println(
                        "Ultima accion: " + sistema.consultarUltimaAccion());
                case 6 -> System.out.println("Regresando al menu principal...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
    }

    // Convierte los ejemplos de expresiones de la actividad.
    private static void mostrarConversiones() {
        char[] expresionUno = {'2', '+', '3', '*', '4'};
        char[] expresionDos = {'(', '2', '+', '3', ')', '*', '4'};
        char[] expresionTres = {
                '2', '+', '3', '*', '(', '4', '-', '1', ')'
        };

        System.out.println("\n--- CONVERSIONES A POSTFIJA ---");
        System.out.print("Prueba 1: ");
        ConversorInfijaPostfija.mostrar(
                ConversorInfijaPostfija.convertir(expresionUno));
        System.out.print("Prueba 2: ");
        ConversorInfijaPostfija.mostrar(
                ConversorInfijaPostfija.convertir(expresionDos));
        System.out.print("Prueba 3: ");
        ConversorInfijaPostfija.mostrar(
                ConversorInfijaPostfija.convertir(expresionTres));
    }

    // Revisa si el usuario ya escogio una lista.
    private static boolean hayListaSeleccionada() {

        if (tipoListaActual == -1) {
            System.out.println(
                    "\nPrimero debe seleccionar un tipo de lista."
            );
            return false;
        }

        return true;
    }

    // Busca un elemento usando el texto escrito.
    private static boolean buscarPorTexto(String texto) {

        if (getListaActual().estaVacia()) {
            return false;
        }

        return buscarNodoTexto(texto);
    }

    // Elimina un elemento usando el texto escrito.
    private static boolean eliminarPorTexto(String texto) {

        if (getListaActual().estaVacia()) {
            return false;
        }

        return eliminarNodoTexto(texto);
    }

    // Intenta buscar el dato como texto, entero o decimal.
    private static boolean buscarNodoTexto(String texto) {

        // Primero se busca como texto.
        if (getListaActual().buscar(texto)) {
            return true;
        }

        // Si no aparece, se intenta como entero.
        try {
            int numero = Integer.parseInt(texto);
            return getListaActual().buscar(numero);
        } catch (NumberFormatException e) {
            // El texto no era un entero.
        }

        // Si tampoco aparece, se intenta como decimal.
        try {
            double numero = Double.parseDouble(texto);
            return getListaActual().buscar(numero);
        } catch (NumberFormatException e) {
            // El texto no era un decimal.
        }

        return false;
    }

    // Intenta eliminar el dato como texto, entero o decimal.
    private static boolean eliminarNodoTexto(String texto) {

        // Primero se elimina como texto.
        if (getListaActual().eliminar(texto)) {
            return true;
        }

        // Si no aparece, se intenta como entero.
        try {
            int numero = Integer.parseInt(texto);
            return getListaActual().eliminar(numero);
        } catch (NumberFormatException e) {
            // El texto no era un entero.
        }

        // Si tampoco aparece, se intenta como decimal.
        try {
            double numero = Double.parseDouble(texto);
            return getListaActual().eliminar(numero);
        } catch (NumberFormatException e) {
            // El texto no era un decimal.
        }

        return false;
    }

    // Lee un entero y repite si hay un error.
    private static int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {
                return Integer.parseInt(reader.readLine());

            } catch (NumberFormatException | IOException e) {
                System.out.println(
                        "Entrada no valida. Ingrese un numero entero."
                );
            }
        }
    }

    // Lee un decimal y repite si hay un error.
    private static double leerDouble(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {
                return Double.parseDouble(reader.readLine());

            } catch (NumberFormatException | IOException e) {
                System.out.println(
                        "Entrada no valida. Ingrese un numero."
                );
            }
        }
    }

    // Lee un texto que no este vacio.
    private static String leerTexto(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto;

            try {
                texto = reader.readLine().trim();
            } catch (IOException e) {
                System.out.println("No se pudo leer la entrada.");
                continue;
            }

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("El texto no puede estar vacio.");
        }
    }

    // Regresa el nombre del tipo de lista.
    private static String nombreTipoLista(int tipo) {

        return switch (tipo) {
            case LinkedList.SIMPLE -> "Simplemente enlazada";
            case LinkedList.DOBLE -> "Doblemente enlazada";
            case LinkedList.CIRCULAR -> "Circular";
            default -> "Desconocida";
        };
    }
}

