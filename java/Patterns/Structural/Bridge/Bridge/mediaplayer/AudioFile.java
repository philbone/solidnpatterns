package mediaplayer;

public class AudioFile extends MediaFile
{
    public AudioFile(Platform platform) {
        super(platform);
    }
    
    @Override
    void play(String filename) {
        System.out.print("Archivo de audio → ");
        platform.playFile(filename);
    }
}