package bosque;

import java.util.ArrayList;
import java.util.List;

class Bosque {
    private List<Arbol> arboles = new ArrayList<>();

    public void plantarArbol(int x, int y, String _nombre, String _color, String _textura) {
        ArbolType type = ArbolFactory.getArbolType(_nombre, _color, _textura);
        Arbol arbol = new Arbol(x, y, type);
        arboles.add(arbol);
    }

    public void dibujar() {
        for (Arbol arbol : arboles) {
            arbol.dibujar();
        }
    }
}
