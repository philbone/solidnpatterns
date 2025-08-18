Claves de la solución:

Clase abstracta Figura: Define el contrato común (calcularArea()).

No hay herencia entre Rectangulo y Cuadrado: Cada uno implementa su lógica sin afectar al otro.

Polimorfismo seguro: Cualquier función que espere una Figura puede usar ambas clases.

¿Cómo verificar el LSP?
Pregúntate:

¿Puedo reemplazar Figura por Rectangulo o Cuadrado sin alterar el comportamiento correcto del programa?

En la solución: Sí, porque ambas implementan calcularArea() sin efectos secundarios inesperados.

También es solucionable con intefaces:

interface Figura {
    int calcularArea();
}

class Rectangulo implements Figura {
    // Implementación 
}

class Cuadrado implements Figura {
    // Implementación 
}