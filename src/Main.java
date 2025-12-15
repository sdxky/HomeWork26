import model.Movie;
import repository.MovieRepository;
import util.JsonLoader;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies =
                JsonLoader.load("src/movies.json");

        MovieRepository repo =
                new MovieRepository(movies);

        repo.findAll().forEach(System.out::println);
    }
}