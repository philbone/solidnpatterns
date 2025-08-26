import wrongway.*;
/**
 * Write a description of class WrongWayLSP here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class WrongWayLSP
{
    public static void main(Integer[] args){
        Rectangulo rectangulo = new Cuadrado(args[0]);// peligro de substitución
        rectangulo.setAncho(args[1]);
        rectangulo.setAlto(args[2]);        
        System.out.println("Area: " + rectangulo.getArea());       
        // Imprimirá 16 en vez de 40,
        // Puesto que ambos métodos del rectangulo de tipo cuadrado
        // fuerzan a que sus lados sean idénticos
        // Este es un comportamiento inesperado y que rompe la lógica    
    }
}