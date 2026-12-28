import java.util.Objects;

public class Artist extends MusicEntity {

    private final String country;
    private final int age;

    public Artist(String name, String country, int age) {
        super(name);
        this.country = country;
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void displayInfo() {
        System.out.println("Artist: " + getName());
        System.out.println("Country: " + country);
        System.out.println("Age: " + age);
    }

    @Override
    public String toString() {
        return getName() + " (" + country + ", " + age + ")";
    }

    // Two artists are equal if they have the same name and country
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Artist other = (Artist) o;
        return Objects.equals(country, other.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), country);
    }
}
