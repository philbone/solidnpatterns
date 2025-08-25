package correctway;


/**
 * Write a description of class ImpresoraMulti here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ImpresoraMulti implements IImpresora, IEscaner
{
    public void imprimir(){
        System.out.println("Impresora Multifuncional imprimiendo");
    }
    
    public void escanear(){
        System.out.println("Impresora Multifuncional escaneando");
    }
}