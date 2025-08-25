package correctway;


/**
 * Write a description of class Triangulo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Triangulo implements Figura
{
    private double base;    
    private double altura;
    
    public Triangulo(double base_inicial, double altura_inicial){
        this.base = base_inicial;
        this.altura = altura_inicial;
    }
    
    @Override
    public double calcularArea() {
        return (base * altura)/2;
    }
}