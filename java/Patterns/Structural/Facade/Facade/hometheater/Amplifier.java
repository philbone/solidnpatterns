package hometheater;

public class Amplifier
{
    void on() {
        System.out.println("Amplificador encendido");
    }
    
    void setVolume(int level) {
        System.out.println("Volumen ajustado a " + level);
    }
    
    void off() {
        System.out.println("Amplificador apagado");
    }
}