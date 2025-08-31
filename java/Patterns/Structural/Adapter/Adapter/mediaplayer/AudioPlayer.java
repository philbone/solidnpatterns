package mediaplayer;

public class AudioPlayer implements MediaPlayer {
    MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        // Audio mp3 se reproduce de forma nativa
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("Reproduciendo mp3: " + fileName);
        }
        // Para otros formatos, usa el adaptador
        else if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        }
        else {
            System.out.println("Formato no soportado: " + audioType);
        }
    }
}
