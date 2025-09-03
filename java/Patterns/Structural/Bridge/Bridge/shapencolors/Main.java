package shapencolors;

public abstract class Main
{
    public static void main(String[] args) {
        Shape redCircle = new Circle(new RedColor());
        Shape blueSquare = new Square(new BlueColor());

        redCircle.draw();   // Dibujando un círculo con Aplicando color rojo
        blueSquare.draw();  // Dibujando un cuadrado con Aplicando color azul
    }
}