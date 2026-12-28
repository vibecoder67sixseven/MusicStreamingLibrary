import java.util.List;

public class Main {

    public static void main(String[] args) {

        Artist artist1 = new Artist("The Weeknd", "Canada", 36);
        Artist artist2 = new Artist("Imagine Dragons", "USA", 39);

        Song song1 = new Song("Blinding Lights", "Pop", 200, artist1);
        Song song2 = new Song("Believer", "Rock", 204, artist2);
        Song song3 = new Song("Starboy", "Pop", 230, artist1);

        Playlist playlist1 = new Playlist("My Favorites");

        playlist1.addSong(song1);
        playlist1.addSong(song2);
        playlist1.addSong(song3);

        // The same call works differently for Artist, Song and Playlist
        System.out.println("===== POLYMORPHISM =====");
        MusicEntity[] entities = {artist1, artist2, song1, song2, song3, playlist1};
        for (MusicEntity entity : entities) {
            entity.displayInfo();
            System.out.println();
        }

        System.out.println("===== FILTERING =====");
        printSongs("Pop songs:", playlist1.filterByGenre("Pop"));
        printSongs("Not longer than 210 seconds:", playlist1.filterByMaxDuration(210));

        System.out.println("\n===== SEARCHING =====");
        System.out.println("Title \"Believer\": " + playlist1.findByTitle("Believer"));
        System.out.println("Title \"Hello\": " + playlist1.findByTitle("Hello"));
        printSongs("Songs by The Weeknd:", playlist1.findByArtist("The Weeknd"));

        System.out.println("\n===== SORTING =====");
        printSongs("By title:", playlist1.sortByTitle());
        printSongs("By duration:", playlist1.sortByDuration());

        System.out.println("\n===== TOSTRING, EQUALS, HASHCODE =====");
        Song copy = new Song("Blinding Lights", "Pop", 200, new Artist("The Weeknd", "Canada", 36));
        System.out.println("Artist: " + artist1);
        System.out.println("Song: " + song1);
        System.out.println("Playlist: " + playlist1);
        System.out.println("song1 == copy: " + (song1 == copy));
        System.out.println("song1.equals(copy): " + song1.equals(copy));
        System.out.println("Same hashCode: " + (song1.hashCode() == copy.hashCode()));
        System.out.println("song1.equals(song2): " + song1.equals(song2));
        System.out.println("Duplicate added: " + playlist1.addSong(copy));

        System.out.println("\n===== TOTAL DURATION =====");
        int total = playlist1.calculateTotalDuration();
        System.out.println("Total: " + total / 60 + " min " + total % 60 + " sec");
    }

    private static void printSongs(String header, List<Song> songs) {
        System.out.println(header);
        for (Song song : songs) {
            System.out.println("- " + song);
        }
    }
}
