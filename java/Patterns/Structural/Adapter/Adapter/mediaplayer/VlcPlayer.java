package mediaplayer;

public class VlcPlayer implements AdvancedMediaPlayer
{
    @Override
    public void playVlc(String fileName) {
        System.out.println("Reproduciendo vlc: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // No implementado
    }
}
