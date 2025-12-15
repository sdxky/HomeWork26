package repository;

import model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieRepository {
    private final List<Movie> movies;

    public MovieRepository(List<Movie> movies) {
        this.movies = movies;
    }

    public List<Movie> findAll() {
        return new ArrayList<>(movies);
    }
}
