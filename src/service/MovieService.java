package service;

import model.Movie;

import java.util.*;

import java.util.*;

public class MovieService {

    private final List<Movie> movies;

    public MovieService(List<Movie> movies) {
        this.movies = movies;
    }

    public List<Movie> findByTitle(String title) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getName().toLowerCase()
                    .contains(title.toLowerCase())) {
                result.add(movie);
            }
        }
        return result;
    }

    public List<Movie> sortByYear(boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);

        copy.sort(ascending
                ? Comparator.comparing(Movie::getYear)
                : Comparator.comparing(Movie::getYear).reversed());

        return copy;
    }

    public List<Movie> sortByName(boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);

        copy.sort(ascending
                ? Comparator.comparing(Movie::getName)
                : Comparator.comparing(Movie::getName).reversed());

        return copy;
    }

    public List<Movie> sortByDirector(boolean ascending) {
        List<Movie> copy = new ArrayList<>(movies);

        Comparator<Movie> comparator =
                Comparator.comparing(m -> m.getDirector().getFullName());

        if (!ascending) {
            comparator = comparator.reversed();
        }

        copy.sort(comparator);
        return copy;
    }

}
