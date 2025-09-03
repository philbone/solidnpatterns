package hometheater;

public class HomeTheaterFacade
{
    private DVDPlayer dvd;
    private Amplifier amp;
    private Projector projector;

    public HomeTheaterFacade(DVDPlayer dvd, Amplifier amp, Projector projector) {
        this.dvd = dvd;
        this.amp = amp;
        this.projector = projector;
    }

    public void watchMovie(String movie) {
        System.out.println("\nPreparando para ver una película...");
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    public void endMovie() {
        System.out.println("\nApagando Home Theater...");
        dvd.off();
        amp.off();
        projector.off();
    }
}