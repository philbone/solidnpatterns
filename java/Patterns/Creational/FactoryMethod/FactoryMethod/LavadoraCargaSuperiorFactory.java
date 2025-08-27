
/**
 * Write a description of class LavadoraCargaSuperiorFactory here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LavadoraCargaSuperiorFactory extends LavadoraFactory
{
    @Override
    protected Lavadora creaLavadora() {
        return new LavadoraCargaSuperior();
    }
}