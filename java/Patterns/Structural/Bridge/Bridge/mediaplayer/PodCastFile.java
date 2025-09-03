package mediaplayer;

public class PodCastFile extends MediaFile
{
    public PodCastFile(Platform platform) {
        super(platform);
    }

    @Override
    void play(String filename) {
        System.out.print("Archivo de podcast → ");
        platform.playFile(filename);
    }
}