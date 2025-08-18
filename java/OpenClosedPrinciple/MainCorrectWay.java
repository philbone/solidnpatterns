import correctway.*;
/**
 * Write a description of class MainCorrectWay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MainCorrectWay
{
    public MainCorrectWay(){
        CalculadoraArea calculadora = new CalculadoraArea();
        
        Rectangulo r = new Rectangulo(5, 3);        
        System.out.println("Área del rectangulo: " + calculadora.calcularArea(r));        
        
        Circulo c = new Circulo(3);        
        System.out.println("Área del círculo: " + calculadora.calcularArea(c));
        
        Triangulo t = new Triangulo(5, 3);        
        System.out.println("Área del triangulo: " + calculadora.calcularArea(t));
    }
}