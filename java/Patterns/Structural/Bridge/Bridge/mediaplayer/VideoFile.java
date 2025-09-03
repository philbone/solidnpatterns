package mediaplayer;

public class VideoFile extends MediaFile
{
    public VideoFile(Platform platform) {
        super(platform);
    }

    @Override
    void play(String filename) {
        System.out.print("Archivo de video → ");
        platform.playFile(filename);
    }
}