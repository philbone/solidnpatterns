package exerion;

// Estado intrínseco: información que se puede compartir
public class Sprite
{
    private String texture;

    public Sprite(String texture) {
        this.texture = texture;
    }

    public void draw(int x, int y) {
        System.out.println("Dibujando sprite [" + texture + "] en (" + x + "," + y + ")");
    }
}