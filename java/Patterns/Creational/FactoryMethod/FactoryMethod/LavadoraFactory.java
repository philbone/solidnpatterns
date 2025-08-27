
/**
 * Write a description of class LavadoraFactory here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class LavadoraFactory
{
    public Lavadora crea() {
        Lavadora lavadora = creaLavadora();
        
        lavadora.ponerMandos();
        lavadora.ponerTambor();
        
        return lavadora;
    }
    
    // proceso de construccion especifico de cada tipo de lavadora
    // Permite que el tipo devuelto sea un subtipo de Lavadora (y por tanto,
    // las invocaciones al metodo crea() devuelvan tipos diferentes de lavadoras)
    protected abstract Lavadora creaLavadora();
}