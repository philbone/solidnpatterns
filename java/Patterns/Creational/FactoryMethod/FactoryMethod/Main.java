
/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Main
{
    public static void testFrontal(){
        LavadoraFactory factory = new LavadoraCargaFrontalFactory();
        Lavadora lavadora = factory.crea();
        imprimir(lavadora);           
    }
    
    public static void testSuperior(){
        LavadoraFactory factory = new LavadoraCargaSuperiorFactory();
        Lavadora lavadora = factory.crea();
        imprimir(lavadora);           
    }
    
    public static void testInyeccion(LavadoraFactory factoryConcreto){
        Lavadora lavadora = factoryConcreto.crea(); 
        imprimir(lavadora);
    }
    
    public static void testInyeccionShort(LavadoraFactory factoryConcreto){
        imprimir(factoryConcreto.crea());
    }
    
    // ...
    private static void imprimir(Lavadora lavadora) {
        System.out.println("Tipo de carga: " + lavadora.tipoCarga);
        System.out.println("Tiene tambor: " + lavadora.tieneTambor);
        System.out.println("Tiene mandos: " + lavadora.tieneMandos);
    }
        
}