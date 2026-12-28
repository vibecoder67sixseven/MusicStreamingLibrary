import java.util.Objects;

// Abstraction: the common parent of Song, Artist and Playlist.
// It cannot be created directly, only through its child classes.
public abstract class MusicEntity {

    private final String name;

    public MusicEntity(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Each child class gives its own implementation (polymorphism)
    public abstract void displayInfo();

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MusicEntity other = (MusicEntity) o;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
