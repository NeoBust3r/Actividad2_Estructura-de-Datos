public class DataTypeExamples {

    // Esta clase representa un contacto.
    public static class Contacto {

        private final String nombre;
        private final String direccion;
        private final String telefono;

        public Contacto(String nombre, String direccion, String telefono) {
            this.nombre = nombre;
            this.direccion = direccion;
            this.telefono = telefono;
        }

        public String getNombre() {
            return nombre;
        }

        public String getDireccion() {
            return direccion;
        }

        public String getTelefono() {
            return telefono;
        }

        @Override
        public String toString() {
            return "Nombre: " + nombre
                    + " | Direccion: " + direccion
                    + " | Telefono: " + telefono;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            
            // Permite comparar el contacto con un nombre.
            if (obj instanceof String string) {
                return nombre.equalsIgnoreCase(string);
            }
            
            // Permite comparar con otro contacto.
            if (obj instanceof Contacto contacto) {
                return nombre.equalsIgnoreCase(contacto.nombre);
            }
            
            return false;
        }

        @Override
        public int hashCode() {
            return nombre.toLowerCase().hashCode();
        }
    }

    // Muestra ejemplos de datos basicos.
    public static void mostrarTiposPrimitivos() {

        int edad = 21;
        double promedio = 9.2;
        boolean activo = true;
        char inicial = 'F';

        System.out.println("\n--- TIPOS DE DATOS PRIMITIVOS ---");
        System.out.println("Edad (int): " + edad);
        System.out.println("Promedio (double): " + promedio);
        System.out.println("Activo (boolean): " + activo);
        System.out.println("Inicial (char): " + inicial);
    }

    // Crea y muestra un contacto de ejemplo.
    public static Contacto crearContactoEjemplo() {

        Contacto contacto = new Contacto(
                "Carlos Perez",
                "Av. Universidad #123",
                "8112345678"
        );

        System.out.println("\n--- TIPO DE DATO COMPLEJO ---");
        System.out.println(contacto);

        return contacto;
    }

    // Muestra una lista de lenguajes.
    public static void mostrarTipoAbstracto() {

        LinkedList<String> lenguajes = new LinkedList<>(LinkedList.SIMPLE);

        lenguajes.insertar("Java");
        lenguajes.insertar("Python");
        lenguajes.insertar("C++");

        System.out.println("\n--- TIPO DE DATO ABSTRACTO ---");
        System.out.print("Lista de lenguajes: ");
        lenguajes.mostrar();
        System.out.println("Cantidad de elementos: " + lenguajes.getSize());

        Pila<Character> pila = new Pila<>();
        pila.push('A');
        pila.push('B');
        System.out.println("Tope de la pila: " + pila.peek());

        Cola<Character> cola = new Cola<>();
        cola.enqueue('A');
        cola.enqueue('B');
        System.out.println("Frente de la cola: " + cola.peek());
    }

    // Ejecuta todos los ejemplos.
    public static void mostrarEjemplos() {

        System.out.println("\n====================================");
        System.out.println("       EJEMPLOS DE TIPOS DE DATOS");
        System.out.println("====================================");

        mostrarTiposPrimitivos();
        crearContactoEjemplo();
        mostrarTipoAbstracto();
    }
}