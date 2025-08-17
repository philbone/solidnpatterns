
/**
 * Write a description of class Interruptor here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Interruptor
{
    private IDispositivo dispositivo;
    
    Interruptor(IDispositivo dispositivo){
        this.asociarDispositivo(dispositivo);
    }
    
    void operar(){
        this.dispositivo.encender();
    }
    
    void asociarDispositivo(IDispositivo dispositivo){
        this.dispositivo = dispositivo;
    }
}