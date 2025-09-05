package gbosque;

import java.awt.*;

// Fábrica Flyweight
class TreeFactory {
    private static java.util.Map<String, TreeType> treeTypes = new java.util.HashMap<>();

    public static TreeType getTreeType(String name, Color color) {
        String key = name + "-" + color.getRGB();
        if (!treeTypes.containsKey(key)) {
            treeTypes.put(key, new TreeType(name, color));
            System.out.println("Creando nuevo tipo de árbol: " + key);
        }
        return treeTypes.get(key);
    }
}