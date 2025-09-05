package bosque;

class Arbol {
    private int x;
    private int y;
    private ArbolType type; // Flyweight compartido

    public Arbol(int x, int y, ArbolType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void dibujar() {
        type.dibujar(x, y); // Se pasa estado extrínseco (posición)
    }
}
