package correctway;

/**
 * Write a description of class Cuadrado here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cuadrado extends Figura 
{
    private int lado;

    public Cuadrado(int lado_inicial) {
        this.lado = lado_inicial;
    }

    public void setLado(int lado_nuevo) {
        this.lado = lado_nuevo;
    }

    @Override
    public float getArea() {
        return this.lado * this.lado;
    }
}