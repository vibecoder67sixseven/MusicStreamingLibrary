import java.util.ArrayList;

public class Playlist {

    private String name;
    private ArrayList<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public int calculateTotalDuration() {
        int total = 0;

        for (Song song : songs) {
            total += song.getDuration();
        }

        return total;
    }

    public void displayInfo() {
        System.out.println("Playlist: " + name);
        System.out.println("Songs count: " + songs.size());
        for (Song song : songs) {
            System.out.println("- " + song.getTitle());
        }
    }
}
