package bosque;

public abstract class FlyweightDemo
{
    public static void main(String[] args) {
        Bosque bosque = new Bosque();

        bosque.plantarArbol(1, 2, "Pino", "Verde", "Áspera");
        bosque.plantarArbol(3, 4, "Pino", "Verde", "Áspera");
        bosque.plantarArbol(3, 2, "Pino", "Verde", "Áspera");
        bosque.plantarArbol(4, 3, "Pino", "Verde", "Áspera");
        bosque.plantarArbol(2, 3, "Pino", "Verde", "Áspera");
        bosque.plantarArbol(5, 8, "Roble", "Marrón", "Lisa");
        bosque.plantarArbol(5, 6, "Roble", "Marrón", "Lisa");
        bosque.plantarArbol(6, 6, "Roble", "Marrón", "Lisa");
        bosque.plantarArbol(6, 7, "Roble", "Marrón", "Lisa");
        bosque.plantarArbol(7, 6, "Roble", "Marrón", "Lisa");
        bosque.plantarArbol(8, 9, "Arrayán", "Blanco", "Liso");        
        bosque.plantarArbol(8, 8, "Arrayán", "Blanco", "Liso");
        bosque.plantarArbol(7, 9, "Arrayán", "Blanco", "Liso");
        bosque.plantarArbol(8, 7, "Arrayán", "Blanco", "Liso");
        
        bosque.dibujar();
    }
}
