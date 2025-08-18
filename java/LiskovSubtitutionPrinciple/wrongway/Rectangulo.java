package wrongway;


/**
 * Write a description of class Rectangulo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Rectangulo
{
    // Un rectangulo tiene angulos rectos identicos, pero sus lados pueden ser diferentes
    protected float ancho;
    protected float alto;
    
    public Rectangulo(float ancho_inicial, float alto_inicial){
        this.ancho = ancho_inicial;
        this.alto = alto_inicial;
    }
    
    public void setAncho(float nuevo_ancho){
        this.ancho = nuevo_ancho;
    }
    
    public void setAlto(float nuevo_alto){
        this.alto = nuevo_alto;
    }
    
    public float getArea(){
        return this.ancho * this.alto;
    }
}