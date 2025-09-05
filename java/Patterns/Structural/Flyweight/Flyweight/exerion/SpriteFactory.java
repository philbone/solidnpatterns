package exerion;

import java.util.HashMap;
import java.util.Map;

public class SpriteFactory
{
    private static Map<String, Sprite> sprites = new HashMap<>();

    public static Sprite getSprite(String texture) {
        if (!sprites.containsKey(texture)) {
            sprites.put(texture, new Sprite(texture));
            System.out.println("Creando nuevo sprite: " + texture);
        }
        return sprites.get(texture);
    }
}