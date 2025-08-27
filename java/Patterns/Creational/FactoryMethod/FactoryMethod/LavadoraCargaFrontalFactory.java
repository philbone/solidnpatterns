
/**
 * Write a description of class LavadoraCargaFrontalFactory here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LavadoraCargaFrontalFactory extends LavadoraFactory
{
    @Override
    protected Lavadora creaLavadora() {
        return new LavadoraCargaFrontal();
    }
}