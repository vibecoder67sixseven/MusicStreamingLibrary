import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// The data pool: stores songs and can filter, search and sort them.
// equals() and hashCode() are inherited: playlists are equal if their names are equal.
public class Playlist extends MusicEntity {

    private final List<Song> songs;

    public Playlist(String name) {
        super(name);
        this.songs = new ArrayList<>();
    }

    // Returns a copy, so the internal list cannot be changed from outside
    public List<Song> getSongs() {
        return new ArrayList<>(songs);
    }

    // contains() uses equals(), so duplicates are not added
    public boolean addSong(Song song) {
        if (song == null || songs.contains(song)) {
            return false;
        }
        songs.add(song);
        return true;
    }

    // ===== FILTERING =====

    public List<Song> filterByGenre(String genre) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if (genre.equalsIgnoreCase(song.getGenre())) {
                result.add(song);
            }
        }
        return result;
    }

    public List<Song> filterByMaxDuration(int maxDuration) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if (song.getDuration() <= maxDuration) {
                result.add(song);
            }
        }
        return result;
    }

    // ===== SEARCHING =====

    // Returns the song with this title, or null if it is not found
    public Song findByTitle(String title) {
        for (Song song : songs) {
            if (song.getTitle().equalsIgnoreCase(title)) {
                return song;
            }
        }
        return null;
    }

    public List<Song> findByArtist(String artistName) {
        List<Song> result = new ArrayList<>();
        for (Song song : songs) {
            if (song.getArtistName().equalsIgnoreCase(artistName)) {
                result.add(song);
            }
        }
        return result;
    }

    // ===== SORTING =====
    // Sorted copies are returned, the original order is kept

    public List<Song> sortByTitle() {
        List<Song> sorted = getSongs();
        sorted.sort(Comparator.comparing(Song::getTitle));
        return sorted;
    }

    public List<Song> sortByDuration() {
        List<Song> sorted = getSongs();
        sorted.sort(Comparator.comparingInt(Song::getDuration));
        return sorted;
    }

    public int calculateTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDuration();
        }
        return total;
    }

    @Override
    public void displayInfo() {
        System.out.println("Playlist: " + getName());
        System.out.println("Songs count: " + songs.size());
        for (Song song : songs) {
            System.out.println("- " + song.getTitle());
        }
    }

    @Override
    public String toString() {
        return getName() + " (" + songs.size() + " songs)";
    }
}
