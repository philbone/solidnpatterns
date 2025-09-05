package bosque;

// Estado intrínseco que puede compartirse
public class ArbolType
{
    private String nombre;
    private String color;
    private String textura;
    
    public ArbolType(String _nombre, String _color, String _textura) {
        this.nombre = _nombre;
        this.color = _color;
        this.textura = _textura;
    }
    
    public void dibujar(int x, int y) {        
        System.out.println("- Dibujando un " + nombre + " de color " + color +
                           " con textura " + textura + " en (" + x + "," + y + ")");
    }

}