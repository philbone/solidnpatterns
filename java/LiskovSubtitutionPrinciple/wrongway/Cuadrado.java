package wrongway;


/**
 * Write a description of class Cuadrado here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cuadrado extends Rectangulo
{
    // Un cuadrado es un rectángulo con lados de idéntico valor
    public Cuadrado(float valorLado) {
        super(valorLado, valorLado);
    }
    
    @Override
    public void setAncho(float nuevo_ancho){
        this.ancho = nuevo_ancho;
        this.alto = nuevo_ancho;// forzará a que la figura tenga ambos lados iguales
    }
    
    @Override
    public void setAlto(float nuevo_alto){
        this.alto = nuevo_alto;
        this.ancho = nuevo_alto;// forzará a que la figura tenga ambos lados iguales
    }
}