package shapencolors;

public class Square extends Shape
{
   public Square(Color _color) {
        super(_color);
    }

    @Override
    void draw() {
        System.out.print("Dibujando un cuadrado con ");
        color.applyColor();
    } 
}