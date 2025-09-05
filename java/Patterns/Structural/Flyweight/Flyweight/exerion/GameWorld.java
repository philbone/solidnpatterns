package exerion;

import java.util.ArrayList;
import java.util.List;

class GameWorld {
    private List<GameObject> objects = new ArrayList<>();

    public void addObject(int x, int y, int speed, String texture) {
        Sprite sprite = SpriteFactory.getSprite(texture);
        objects.add(new GameObject(x, y, speed, sprite));
    }

    public void updateAndDraw() {
        for (GameObject obj : objects) {
            obj.update();
            obj.draw();
        }
    }
}
