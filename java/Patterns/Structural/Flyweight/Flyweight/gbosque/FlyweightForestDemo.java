package gbosque;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

// Demo
public class FlyweightForestDemo extends JFrame
{
    public FlyweightForestDemo() {        
        Forest forest = new Forest();

        Random rand = new Random();
        
        int screenSizeX = 1024;
        int screenSizeY = 768;

        // Plantar 1 millón de árboles aleatorios
        for (int i = 0; i < 1_000_000; i++) {
            int x = rand.nextInt(screenSizeX);
            int y = rand.nextInt(screenSizeY);
            if (rand.nextBoolean()) {
                forest.plantTree(x, y, "Pino", Color.GREEN);
            } else {
                if (rand.nextBoolean()) {
                    forest.plantTree(x, y, "Arrayán", Color.YELLOW);
                }else{
                    if (rand.nextBoolean()) {
                        forest.plantTree(x, y, "Alerce", Color.MAGENTA);
                    }else{
                        forest.plantTree(x, y, "Roble", Color.ORANGE);
                    }
                }
            }
        }

        add(forest);
        setSize(screenSizeX, screenSizeY);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        // Mostrar uso de memoria
        Runtime runtime = Runtime.getRuntime();
        System.out.println("Memoria usada: " + 
            (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024) + " MB");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlyweightForestDemo::new);
    }
}