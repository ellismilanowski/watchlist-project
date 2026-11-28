package edu.purdue.watchlist;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Manages the collection of movie suggestions, handling addition,
 * filtering by genre/runtime, and random selection.
 */
public class WatchlistManager {
    private final List<Movie> movies;
    private final Random random;

    public WatchlistManager() {
        this.movies = new ArrayList<>();
        this.random = new Random();
    }

    /**
     * Adds a new movie suggestion to the watchlist.
     */
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    /**
     * Returns all currently stored movies.
     */
    public List<Movie> getAllMovies() {
        return movies;
    }

    /**
     * Filters movies matching a specific genre (case-insensitive).
     */
    public List<Movie> filterByGenre(String genre) {
        if (genre == null || genre.trim().isEmpty() || genre.equalsIgnoreCase("All")) {
            return movies;
        }
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre.trim()))
                .collect(Collectors.toList());
    }

    /**
     * Filters movies that fit within the user's available time limit.
     */
    public List<Movie> filterByRuntime(int maxMinutes) {
        return movies.stream()
                .filter(m -> m.getRuntimeMinutes() <= maxMinutes)
                .collect(Collectors.toList());
    }

    /**
     * Randomly selects a movie from a given list of movies.
     */
    public Movie getRandomMovie(List<Movie> movieList) {
        if (movieList == null || movieList.isEmpty()) {
            return null;
        }
        int index = random.nextInt(movieList.size());
        return movieList.get(index);
    }
}