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

        System.out.println("\n===== SONGS =====");
        song1.displayInfo();
        System.out.println();
        song2.displayInfo();
        System.out.println();
        song3.displayInfo();

        System.out.println("\n===== ARTISTS =====");
        artist1.displayInfo();
        System.out.println();
        artist2.displayInfo();

        System.out.println("\n===== PLAYLIST =====");
        playlist1.displayInfo();


        System.out.println("\n===== TOTAL DURATION =====");
        int total = playlist1.calculateTotalDuration();

        System.out.println("Total duration: " + total + " seconds");
        System.out.println("Total minutes: " + total / 60);


        System.out.println("\n===== SONG COMPARISON =====");

        if (song1.getDuration() > song2.getDuration()) {
            System.out.println(song1.getTitle() + " is longer.");
        } else if (song1.getDuration() < song2.getDuration()) {
            System.out.println(song2.getTitle() + " is longer.");
        } else {
            System.out.println("Both songs have the same duration.");
        }

        System.out.println("\n===== ARTIST COMPARISON =====");

        if (artist1.getAge() > artist2.getAge()) {
            System.out.println(artist1.getName() + " is older.");
        } else if (artist1.getAge() < artist2.getAge()) {
            System.out.println(artist2.getName() + " is older.");
        } else {
            System.out.println("Both artists have the same age.");
        }
    }
}
