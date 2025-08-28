import proto.*;

public abstract class Main
{
    public static void hamburguesaRoyal() {
        Hamburguesa hamburguesa = HamburguesaFactory.royal();        
        imprimir(hamburguesa);
    }
    
    public static void hamburguesaKing() {
        Hamburguesa hamburguesa = HamburguesaFactory.king();        
        imprimir(hamburguesa);
    }
    
    public void hamburguesaOne() {
                
    }
    
    private static void imprimir(Hamburguesa _hamburguesa) {
        System.out.println("Carne: " + _hamburguesa.getCarne());
        System.out.println("Size: " + _hamburguesa.getSize());
        System.out.println("Pan: " + _hamburguesa.getPan());
        System.out.println("Extras: " + _hamburguesa.getExtras().toString());
    }
}
