package wrongway;

public class Main
{
    public static void main(String[] args){
        Rectangulo rectangulo = new Cuadrado(5);// peligro de substitución
        rectangulo.setAncho(10);
        rectangulo.setAlto(4);
        
        System.out.println("Area: " + rectangulo.getArea());
        // Imprimirá 16 en vez de 40,
        // Puesto que ambos métodos del rectangulo de tipo cuadrado
        // fuerzan a que sus lados sean idénticos
        // Este es un comportamiento inesperado y que rompe la lógica    
    }
}