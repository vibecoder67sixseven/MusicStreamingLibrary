public class Song {

    private String title;
    private String genre;
    private int duration;
    private Artist artist;

    // Constructor
    public Song(String title, String genre, int duration, Artist artist) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.artist = artist;
    }

    // Getters
    public String getTitle() {
        return title;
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

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    // Display information
    public void displayInfo() {
        System.out.println("Song: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " seconds");
        System.out.println("Artist: " + (artist != null ? artist.getName() : "Unknown"));
    }
}
