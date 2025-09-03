package mediaplayer;

public class LinuxPlatform implements Platform
{
    @Override
    public void playFile(String filename) {
        System.out.println("Reproduciendo " + filename + " en Totem Media Player");
    }
}