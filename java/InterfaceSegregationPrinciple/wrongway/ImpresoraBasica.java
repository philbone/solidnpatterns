package wrongway;


/**
 * Write a description of class ImpresoraBasica here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ImpresoraBasica implements IDispositivo
{
    public void imprimir(){
        System.out.println("Impresora básica imprimiendo");
    }
    
    public void escanear(){
        System.out.println("Impresora básica no puede escanear");
        throw new UnsupportedOperationException();
    }
    
    public void enviarFax(){
        System.out.println("Impresora básica no puede enviar fax");
        throw new UnsupportedOperationException();
    }
}