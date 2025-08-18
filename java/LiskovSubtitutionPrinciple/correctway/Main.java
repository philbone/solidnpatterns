package correctway;


/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main
{
     public static void main(String[] args) {
        Figura figura1 = new Rectangulo(10, 4);
        Figura figura2 = new Cuadrado(5);

        System.out.println("Área Rectángulo: " + figura1.getArea()); // 40
        System.out.println("Área Cuadrado: " + figura2.getArea());  // 25

        // Ahora ambas figuras son sustituibles sin sorpresas.
    }
}