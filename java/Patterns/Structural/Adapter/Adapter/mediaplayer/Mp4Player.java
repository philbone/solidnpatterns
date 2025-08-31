package mediaplayer;

public class Mp4Player implements AdvancedMediaPlayer
{
    @Override
    public void playVlc(String fileName) {
        // No implementado
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("Reproduciendo mp4: " + fileName);
    }
}