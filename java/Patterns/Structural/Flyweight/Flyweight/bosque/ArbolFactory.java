package bosque;

import java.util.HashMap;
import java.util.Map;

public class ArbolFactory
{
    private static Map<String, ArbolType> arbolTypes = new HashMap<>();

    public static ArbolType getArbolType(String name, String color, String texture) {
        String key = name + "-" + color + "-" + texture;
        if (!arbolTypes.containsKey(key)) {
            arbolTypes.put(key, new ArbolType(name, color, texture));
            System.out.println("Creando un nuevo tipo de árbol: " + key);
        }
        return arbolTypes.get(key);
    }
}