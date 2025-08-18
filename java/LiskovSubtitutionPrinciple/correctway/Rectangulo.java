package correctway;


/**
 * Write a description of class Rectangulo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Rectangulo extends Figura
{
    private float ancho;
    private float alto;
    
    public Rectangulo(float ancho_inicial, float alto_inicial){
        this.ancho = ancho_inicial;
        this.alto = alto_inicial;
    }
    
    public void setAncho(int ancho_nuevo) {
        this.ancho = ancho_nuevo;
    }

    public void setAlto(int alto_nuevo) {
        this.alto = alto_nuevo;
    }

    @Override
    public float getArea() {
        return this.ancho * this.alto;
    }
    

}