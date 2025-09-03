package mediaplayer;

public class WindowsPlatform implements Platform
{
    @Override
    public void playFile(String filename) {
        System.out.println("Reproduciendo " + filename + " en Windows Media Player");
    }
}