package mediaplayer;

public abstract class MediaFile
{
    protected Platform platform;
    
    public MediaFile(Platform _platform) {
        this.platform = _platform;
    }
    
    abstract void play(String _filename);
    
}