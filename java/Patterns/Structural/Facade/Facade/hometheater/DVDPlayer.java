package hometheater;

public class DVDPlayer
{
    void on() {
        System.out.println("DVD Player encendido");
    }
    void play(String movie) {
        System.out.println("Reproduciendo: " + movie);
    }
    void off() {
        System.out.println("DVD Player apagado");
    }
}