package service;

import model.Movie;

import java.util.*;

public class MovieService {

    private final List<Movie> movies;

    public MovieService(List<Movie> movies) {
        this.movies = movies;
    }

    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }

}
