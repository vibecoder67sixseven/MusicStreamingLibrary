# Music Playlist Manager (Java)

A simple object-oriented Java project that manages songs, artists, and playlists. It demonstrates how multiple Java classes work together using object composition, encapsulation, and `ArrayList`.

## Project Structure

- **`Artist.java`** – Stores artist details (`name`, `country`, `age`) with getters and `displayInfo()`.
- **`Song.java`** – Stores song details (`title`, `genre`, `duration`) and holds a reference to an `Artist` object. Includes getters, setters, and `displayInfo()`.
- **`Playlist.java`** – Manages a collection of `Song` objects using an `ArrayList`, with methods to add songs, display the playlist, and calculate total duration.
- **`Main.java`** – Entry point that creates sample artists and songs, builds a playlist, calculates total duration, and compares songs and artists.

## Key Concepts Demonstrated

- **Encapsulation:** Private fields with public getters and setters
- **Constructors:** Initializing objects with required data
- **Object Relationship (Composition):** Every `Song` is connected to an `Artist`
- **Collections & Loops:** Storing songs in an `ArrayList` and iterating to sum durations

## How to Run

1. Open the project in **IntelliJ IDEA** (or any Java IDE).
2. Run `Main.java`.
3. View the output in the console.

## Sample Output

```text
===== SONGS =====
Song: Blinding Lights
Genre: Pop
Duration: 200 seconds
Artist: The Weeknd

===== TOTAL DURATION =====
Total duration: 634 seconds
Total minutes: 10
