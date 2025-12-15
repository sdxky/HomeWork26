package service;

import model.ActorRole;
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


    public List<Movie> findMoviesByActor(String actorName) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            for (ActorRole actor : movie.getCast()) {
                if (actor.getFullName().equalsIgnoreCase(actorName)) {
                    result.add(movie);
                    break;
                }
            }
        }
        return result;
    }

    public List<Movie> findMoviesByDirector(String directorName) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getDirector().getFullName()
                    .equalsIgnoreCase(directorName)) {
                result.add(movie);
            }
        }
        return result;
    }

    public List<Movie> findMoviesByYear(int year) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getYear() == year) {
                result.add(movie);
            }
        }
        return result;
    }

    public Map<String, String> getRolesByActor(String actorName) {
        Map<String, String> map = new HashMap<>();

        for (Movie movie : movies) {
            for (ActorRole actor : movie.getCast()) {
                if (actor.getFullName().equalsIgnoreCase(actorName)) {
                    map.put(movie.getName(), actor.getRole());
                }
            }
        }
        return map;
    }

    public Map<String, Set<String>> getAllActorsWithRoles() {
        Map<String, Set<String>> result = new TreeMap<>();

        for (Movie movie : movies) {
            for (ActorRole actor : movie.getCast()) {
                result
                        .computeIfAbsent(actor.getFullName(),
                                k -> new HashSet<>())
                        .add(actor.getRole());
            }
        }
        return result;
    }

    public List<Movie> sortSelectionByYear(List<Movie> selection) {
        List<Movie> copy = new ArrayList<>(selection);
        copy.sort(Comparator.comparing(Movie::getYear));
        return copy;
    }
}
