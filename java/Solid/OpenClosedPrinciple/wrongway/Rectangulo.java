package wrongway;


/**
 * Write a description of class Rectangulo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Rectangulo
{
    protected double ancho;    
    private double altura;
    
    public Rectangulo(double ancho_inicial, double altura_inicial){
        this.ancho = ancho_inicial;
        this.altura = altura_inicial;
    }
    
    public double getAncho(){
        return this.ancho;
    }
    
    public double getAltura(){
        return this.altura;
    }
    
    // Getters y constructor...
}