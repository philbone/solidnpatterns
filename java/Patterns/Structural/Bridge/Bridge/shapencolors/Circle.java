package shapencolors;

public class Circle extends Shape
{
    public Circle(Color _color) {
        super(_color);
    }
    
    @Override
    void draw() {
        System.out.println("Dibujando un círculo.");
        color.applyColor();
    }
}