package shapencolors;

public abstract class Shape
{
    protected Color color;
    
    public Shape(Color _color) {
        this.color = _color;
    }
    
    abstract void draw();
}