package correctway;


/**
 * Write a description of class Circulo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Circulo implements Figura
{
    private double radio;

    public Circulo(double radio_inicial) {
        this.radio = radio_inicial;
    }

    @Override
    public double calcularArea() {
        return Math.PI * (radio * radio);
    }
}