package mediaplayer;

public class BridgeMediaDemo 
{
    public static void main(String[] args) {
        MediaFile mp3 = new AudioFile(new WindowsPlatform());
        MediaFile mp4 = new VideoFile(new LinuxPlatform());
        MediaFile pod = new PodCastFile(new WindowsPlatform());

        mp3.play("cancion.mp3");
        mp4.play("pelicula.mp4");
        pod.play("podcast.mp3");
    }
}