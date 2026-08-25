// Convierte una expresion infija a postfija.
public class ConversorInfijaPostfija {

    // Convierte la expresion recibida como arreglo de caracteres.
    public static LinkedList<Character> convertir(char[] expresion) {
        validarExpresion(expresion);

        Pila<Character> operadores = new Pila<>();
        LinkedList<Character> postfija = new LinkedList<>(LinkedList.SIMPLE);

        for (char caracter : expresion) {
            if (esDigito(caracter)) {
                postfija.insertar(caracter);
            } else if (caracter == '(') {
                operadores.push(caracter);
            } else if (caracter == ')') {
                sacarHastaParentesis(operadores, postfija);
            } else if (esOperador(caracter)) {
                procesarOperador(caracter, operadores, postfija);
            }
        }

        while (!operadores.estaVacia()) {
            postfija.insertar(operadores.pop());
        }

        return postfija;
    }

    // Revisa que la expresion tenga la forma permitida.
    private static void validarExpresion(char[] expresion) {
        if (expresion == null || expresion.length == 0) {
            throw new IllegalArgumentException("La expresion esta vacia.");
        }

        boolean esperaOperando = true;
        int parentesisAbiertos = 0;

        for (char caracter : expresion) {
            if (esDigito(caracter)) {
                if (!esperaOperando) {
                    throw new IllegalArgumentException(
                            "Falta un operador entre operandos.");
                }
                esperaOperando = false;
            } else if (caracter == '(') {
                if (!esperaOperando) {
                    throw new IllegalArgumentException(
                            "Falta un operador antes del parentesis.");
                }
                parentesisAbiertos++;
                esperaOperando = true;
            } else if (caracter == ')') {
                if (esperaOperando || parentesisAbiertos == 0) {
                    throw new IllegalArgumentException(
                            "Parentesis de cierre no valido.");
                }
                parentesisAbiertos--;
                esperaOperando = false;
            } else if (esOperador(caracter)) {
                if (esperaOperando) {
                    throw new IllegalArgumentException(
                            "Hay un operador en una posicion no valida.");
                }
                esperaOperando = true;
            } else {
                throw new IllegalArgumentException(
                        "Caracter no permitido en la expresion.");
            }
        }

        if (esperaOperando) {
            throw new IllegalArgumentException(
                    "La expresion termina de forma incorrecta.");
        }

        if (parentesisAbiertos != 0) {
            throw new IllegalArgumentException(
                    "Hay parentesis de apertura sin cerrar.");
        }
    }

    // Saca operadores hasta encontrar el parentesis de apertura.
    private static void sacarHastaParentesis(
            Pila<Character> operadores, LinkedList<Character> postfija) {
        while (!operadores.estaVacia() && operadores.peek() != '(') {
            postfija.insertar(operadores.pop());
        }

        if (!operadores.estaVacia() && operadores.peek() == '(') {
            operadores.pop();
        }
    }

    // Compara prioridades antes de meter el operador en la pila.
    private static void procesarOperador(
            char operador, Pila<Character> operadores,
            LinkedList<Character> postfija) {
        while (!operadores.estaVacia()
                && operadores.peek() != '('
                && pesoEnPila(operadores.peek()) >= pesoEntrada(operador)) {
            postfija.insertar(operadores.pop());
        }

        operadores.push(operador);
    }

    // Revisa si el caracter es un numero de un digito.
    private static boolean esDigito(char caracter) {
        return caracter >= '0' && caracter <= '9';
    }

    // Revisa si el caracter es uno de los operadores permitidos.
    private static boolean esOperador(char caracter) {
        return caracter == '^' || caracter == '*'
                || caracter == '/' || caracter == '+' || caracter == '-';
    }

    // Regresa el peso del operador que entra a la pila.
    private static int pesoEntrada(char operador) {
        return switch (operador) {
            case '^' -> 4;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> 0;
        };
    }

    // Regresa el peso del operador que ya esta en la pila.
    private static int pesoEnPila(char operador) {
        return switch (operador) {
            case '^' -> 3;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> 0;
        };
    }

    // Imprime una expresion ligada sin convertirla en String.
    public static void mostrar(LinkedList<Character> expresion) {
        expresion.mostrar();
    }
}
