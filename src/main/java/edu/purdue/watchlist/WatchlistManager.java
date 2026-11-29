package edu.purdue.watchlist;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class WatchlistManager {
    private final List<Movie> movies;
    private final String FILE_PATH = "watchlist.json";
    private final Gson gson = new Gson();

    public WatchlistManager() {
        this.movies = loadFromFile();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
        saveToFile();
    }

    public List<Movie> getAllMovies() {
        return movies;
    }

    public void toggleMovieWatched(String title) {
        for (Movie m : movies) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                m.toggleWatched();
                saveToFile();
                break;
            }
        }
    }

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(movies, writer);
        } catch (IOException e) {
            System.err.println("Error saving watchlist: " + e.getMessage());
        }
    }

    private List<Movie> loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<Movie>>(){}.getType();
            List<Movie> loadedMovies = gson.fromJson(reader, listType);
            return loadedMovies != null ? loadedMovies : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error loading watchlist from file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void clearWatchlist() {
        movies.clear();
        saveToFile();
    }
}