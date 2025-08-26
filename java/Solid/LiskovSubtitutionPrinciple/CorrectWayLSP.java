import correctway.*;
/**
 * Write a description of class CorrectWayLSP here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class CorrectWayLSP
{
    public static void main(Integer[] args) {
        Figura figura1 = new Rectangulo(args[0], args[1]);
        Figura figura2 = new Cuadrado(args[2]);

        System.out.println("Área Rectángulo: " + figura1.getArea());
        System.out.println("Área Cuadrado: " + figura2.getArea());
        // Ahora ambas figuras son sustituibles sin sorpresas.
        // Para los argumentos{5,4,5} el output debería ser:
        // Área Rectángulo: 20.0
        // Área Cuadrado: 25.0
    }
}