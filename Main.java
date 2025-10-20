package ListaReproducion;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        
        playlist.addSong("Yesterday", 150);
        playlist.addSong("Imagine", 180);
        
        playlist.printPlaylist();
        System.out.println("Duración total: " + playlist.getTotalDuration() + " s");
    }
}