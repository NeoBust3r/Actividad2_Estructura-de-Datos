# Actividad 1 y Actividad 2 - Estructuras de Datos

## Objetivo

El proyecto implementa listas ligadas simples, dobles y circulares. Estas listas se reutilizan para construir una pila, una cola y un sistema operativo simulado. Tambien incluye la conversion de expresiones de notacion infija a postfija.

## Clases principales

- `Node`: almacena un dato y las referencias al nodo siguiente y anterior.
- `LinkedList`: implementa las listas simple, doble y circular.
- `Pila`: implementa `push`, `pop`, `peek` e `isEmpty` usando `LinkedList`.
- `Cola`: implementa `enqueue`, `dequeue`, `peek` e `isEmpty` usando `LinkedList`.
- `Proceso`: representa un proceso del sistema simulado.
- `SistemaOperativo`: usa una cola de procesos pendientes y una pila para el historial.
- `ConversorInfijaPostfija`: convierte una expresion `char[]` usando una pila propia y una lista ligada.
- `DataTypeExamples`: muestra datos primitivos, contactos y estructuras abstractas.
- `Main`: contiene los menus y conecta todos los modulos.

## Conversion infija a postfija

La entrada del conversor es un arreglo `char[]`. Los operandos permitidos son numeros de un digito. El resultado se almacena como `LinkedList<Character>`, por lo que cada elemento queda guardado en un nodo propio.

Pesos utilizados:

| Operador | Peso de entrada | Peso en pila |
| --- | ---: | ---: |
| `^` | 4 | 3 |
| `*` `/` | 2 | 2 |
| `+` `-` | 1 | 1 |
| `(` | 5 | 0 |

La diferencia de peso para `^` permite conservar la asociatividad indicada por la actividad.

## Validaciones

El conversor rechaza expresiones vacias, caracteres no permitidos, operandos consecutivos, operadores consecutivos, parentesis de cierre sin apertura, parentesis de apertura sin cierre y expresiones que terminan de forma incompleta.

## Pruebas

Desde la carpeta `ListasEnlazadasJava`:

```text
javac -Xlint:all *.java
java Main
```

Las pruebas realizadas revisan las tres listas, pila, cola, conversiones obligatorias, precedencia de `^`, entradas invalidas, contactos y el sistema operativo simulado.

## Restricciones

No se utilizan `java.util.*`, `Stack`, `ArrayList`, `LinkedList`, `Queue`, `Deque`, `Vector`, `StringBuilder` ni `StringBuffer`. La expresion infija se recibe como `char[]` y la postfija se construye con nodos y la lista ligada propia.
