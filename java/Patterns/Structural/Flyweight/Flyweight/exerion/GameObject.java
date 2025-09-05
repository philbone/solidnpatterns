package exerion;

// Estado extrínseco: posición, velocidad
public class GameObject
{   private int x;
    private int y;
    private int speed;
    private Sprite sprite; // Flyweight compartido

    public GameObject(int x, int y, int speed, Sprite sprite) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.sprite = sprite;
    }

    public void update() {
        y += speed; // Ejemplo: se mueve hacia abajo
    }

    public void draw() {
        sprite.draw(x, y);
    }
}