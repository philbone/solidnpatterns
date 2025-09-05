package gbosque;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Cliente (el bosque)
class Forest extends JPanel {
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, Color color) {
        TreeType type = TreeFactory.getTreeType(name, color);
        trees.add(new Tree(x, y, type));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Tree tree : trees) {
            tree.draw(g);
        }
    }
}