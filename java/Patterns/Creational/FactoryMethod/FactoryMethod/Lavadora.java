
/**
 * Write a description of class Lavadora here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Lavadora
{
    protected boolean tieneTambor;   
    protected boolean tieneMandos;
    protected String tipoCarga;
    
    public void ponerTambor() {
        	tieneTambor = true;       	
    }
	
    public void ponerMandos() {
	tieneMandos = true;
    }
}