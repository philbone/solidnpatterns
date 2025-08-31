package mediaplayer;

public abstract class Main
{
    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();
        
        audioPlayer.play(args[0], args[1]);

        // audioPlayer.play("mp3", "cancion1.mp3");
        // audioPlayer.play("mp4", "video1.mp4");
        // audioPlayer.play("vlc", "pelicula1.vlc");
        // audioPlayer.play("avi", "archivo.avi"); // No soportado
    }
}