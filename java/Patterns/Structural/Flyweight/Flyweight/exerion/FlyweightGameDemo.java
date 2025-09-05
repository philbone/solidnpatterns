package exerion;

public class FlyweightGameDemo {
    public static void main(String[] args) {
        GameWorld world = new GameWorld();

        // Muchas balas (todas usan el mismo sprite "bullet")
        for (int i = 0; i < 5; i++) {
            world.addObject(10 + i * 5, 0, 2, "bullet");
        }

        // Algunos enemigos (sprite "enemy")
        for (int i = 0; i < 3; i++) {
            world.addObject(50 + i * 20, 0, 1, "enemy");
        }

        // Fondo (estrella)
        world.addObject(5, 5, 0, "star");
        world.addObject(15, 15, 0, "star");

        // Simular un frame del juego
        world.updateAndDraw();
    }
}
