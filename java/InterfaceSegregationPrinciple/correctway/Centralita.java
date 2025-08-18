package correctway;


/**
 * Write a description of class Fax here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Centralita implements IFax, IImpresora, ITelefono
{
    public void enviarFax(){
        System.out.println("Centralita enviando Fax");
    }
    
    public void imprimir(){
        System.out.println("Centralita imprimiendo");
    }
    
    public void llamar(){
        System.out.println("Centralita haciendo una llamada");
    }
}