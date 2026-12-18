public class Artist {

    private String name;
    private String country;
    private int age;

    public Artist(String name, String country, int age) {
        this.name = name;
        this.country = country;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Artist: " + name);
        System.out.println("Country: " + country);
        System.out.println("Age: " + age);
    }
}
