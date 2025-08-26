package wrongway;

public class CalculadoraArea
{
    // Método que VIOLA el OCP: hay que modificarlo cada vez que añadimos una figura nueva
    public double calcularArea(Object figura) {
        if (figura instanceof Rectangulo) {
            Rectangulo r = (Rectangulo) figura;
            return r.getAncho() * r.getAltura();
        } else if (figura instanceof Circulo) {
            Circulo c = (Circulo) figura;
            return Math.PI * c.getRadio() * c.getRadio();
        }else if(figura instanceof Triangulo){
            Triangulo t = (Triangulo) figura;
            return (t.getBase() * t.getAltura())/2;
        }
        throw new IllegalArgumentException("Figura no soportada");
    }
}