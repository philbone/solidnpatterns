package hamburguesas;

public abstract class Main
{
    public static void main() {
        // Creamos el ingrediente base
        Ingrediente miBurger = new HamburguesaBase();
        
        // Decoramos el ingrediente base con ingredientes extra
        miBurger = new Queso(miBurger);
        miBurger = new Tocino(miBurger);
        miBurger = new Lechuga(miBurger);
        miBurger = new Cebolla(miBurger);
        
        System.out.println("Tu orden: " + miBurger.descripcion());
        System.out.println("Precio total: $" + miBurger.precio());
    }
}