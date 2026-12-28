# Music Streaming Library

A Java console application that models a small music library with songs, artists and playlists. A playlist stores songs and can filter, search and sort them.

## Classes

| Class | Description |
|---|---|
| `MusicEntity` | Abstract parent class. Stores the name and declares `displayInfo()` |
| `Artist` | Name, country and age |
| `Song` | Title, genre, duration in seconds and artist |
| `Playlist` | Name and a list of songs (the data pool) |
| `Main` | Creates the objects and demonstrates all features |

```
MusicEntity (abstract)
├── Artist
├── Song
└── Playlist
```

A `Song` has an `Artist`, and a `Playlist` has a list of `Song` objects.

## OOP principles

- **Abstraction:** `MusicEntity` is an abstract class with the abstract method `displayInfo()`.
- **Encapsulation:** all fields are private. `setDuration()` accepts only positive values, and `getSongs()` returns a copy of the list.
- **Inheritance:** `Artist`, `Song` and `Playlist` extend `MusicEntity`.
- **Polymorphism:** `Main` calls `displayInfo()` on different objects in one loop, and each class prints its own details.

## Working with data

| Operation | Methods in `Playlist` |
|---|---|
| Filtering | `filterByGenre()`, `filterByMaxDuration()` |
| Searching | `findByTitle()`, `findByArtist()` |
| Sorting | `sortByTitle()`, `sortByDuration()` |

Filtering and sorting return new lists, so the original playlist order does not change.

## Overridden methods

- `toString()` returns a short text description of the object.
- `equals()` compares objects by their content:
  - songs by title and artist;
  - artists by name and country;
  - playlists by name.
- `hashCode()` uses the same fields as `equals()`.

`addSong()` uses `equals()` to avoid adding the same song twice.

## How to run

Open the project in IntelliJ IDEA and run `Main`, or use the terminal in the folder with the `.java` files:

```
javac *.java
java Main
```

## Example output

```
===== SORTING =====
By title:
- Believer by Imagine Dragons (Rock, 204 sec)
- Blinding Lights by The Weeknd (Pop, 200 sec)
- Starboy by The Weeknd (Pop, 230 sec)
```
