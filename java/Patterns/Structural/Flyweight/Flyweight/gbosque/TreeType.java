package gbosque;

import java.awt.*;

// Flyweight: estado intrínseco
class TreeType {
    private String name;
    private Color color;

    public TreeType(String name, Color color) {
        this.name = name;
        this.color = color;
    }

    public void draw(Graphics g, int x, int y) {
        g.setColor(color);
        g.fillOval(x, y, 4, 4); // dibujamos el árbol como un punto
    }
}