package cafe;

public abstract class CafeDecoratorDemo
{
    public static void main() {
        cafeCorto();
        cafeConLeche();
        cafeConLecheyCacao();
        cafeConDobleLeche();
        cafeConDobleLecheyCacao();
        cafeConDobleLecheyDobleCacao();
    }
    
    private static void cafeConDobleLecheyDobleCacao(){
        Cafe cafe = new ConLeche(new ConLeche(new ConCacao(new ConCacao( new CafeCorto() ))));
        printCafe(cafe, "Café Doble Leche y Doble Cacao");
    }
    
    private static void cafeConDobleLeche(){
        Cafe cafe = new ConLeche(new ConLeche(new CafeCorto()));
        printCafe(cafe, "Café con Doble Leche");
    }
    
    private static void cafeConDobleLecheyCacao(){
        Cafe cafe = new ConLeche(new ConLeche(new ConCacao(new CafeCorto())));
        printCafe(cafe, "Café con Doble Leche y Cacao");
    }
    
    private static void cafeConLecheyCacao(){
        Cafe cafe = new ConLeche(new ConCacao(new CafeCorto()));
        printCafe(cafe, "Café con Leche y Cacao");
    }
    
    private static void cafeConLeche(){
        Cafe cafe = new ConLeche(new CafeCorto());
        printCafe(cafe, "Café con Leche");
    }
    
    private static void cafeCorto(){
        Cafe cafe = new CafeCorto();
        printCafe(cafe, "Café Negro - Corto");
    }
    
    private static void printCafe(Cafe _cafe, String _nombre){
        System.out.println("### " + _nombre + " ###");
        System.out.println("Ingredientes: " + _cafe.descripcion());
        System.out.println("Total: $" + _cafe.precio());
        System.out.println("-----------");
    }
}