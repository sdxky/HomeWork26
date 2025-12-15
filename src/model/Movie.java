package model;
import java.util.List;

public class Movie {
    private String name;
    private int year;
    private String description;
    private Director director;
    private List<ActorRole> cast;

    public Movie(String name, int year, String description,
                 Director director, List<ActorRole> cast) {
        this.name = name;
        this.year = year;
        this.description = description;
        this.director = director;
        this.cast = cast;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public Director getDirector() {
        return director;
    }

    public List<ActorRole> getCast() {
        return cast;
    }

    @Override
    public String toString() {
        return name + " (" + year + "), director: " + director.getFullName();
    }
}