import java.util.Objects;

public class Song extends MusicEntity {

    private String genre;
    private int duration; // in seconds
    private final Artist artist;

    public Song(String title, String genre, int duration, Artist artist) {
        super(title);
        checkDuration(duration);
        this.genre = genre;
        this.duration = duration;
        this.artist = artist;
    }

    // The title of a song is the name stored in the parent class
    public String getTitle() {
        return getName();
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    public Artist getArtist() {
        return artist;
    }

    public String getArtistName() {
        return artist != null ? artist.getName() : "Unknown";
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDuration(int duration) {
        checkDuration(duration);
        this.duration = duration;
    }

    private static void checkDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Song: " + getTitle());
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " seconds");
        System.out.println("Artist: " + getArtistName());
    }

    @Override
    public String toString() {
        return getTitle() + " by " + getArtistName() + " (" + genre + ", " + duration + " sec)";
    }

    // Two songs are equal if they have the same title and the same artist
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Song other = (Song) o;
        return Objects.equals(artist, other.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), artist);
    }
}
