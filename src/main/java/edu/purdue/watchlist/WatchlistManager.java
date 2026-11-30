package edu.purdue.watchlist; // define project package scope

import com.google.gson.Gson; // import json serialization library
import com.google.gson.reflect.TypeToken; // import type token for generic collection parsing

import java.io.File; // import file representation utility
import java.io.FileReader; // import file reading stream reader
import java.io.FileWriter; // import file writing stream writer
import java.io.IOException; // import input-output exception handler
import java.lang.reflect.Type; // import reflection type interface
import java.util.ArrayList; // import dynamic array list implementation
import java.util.List; // import list interface definition

public class WatchlistManager {
    private final List<Movie> movies; // store collection of movie objects in memory
    private final String FILE_PATH = "watchlist.json"; // define persistent json storage filename path
    private final Gson gson = new Gson(); // initialize json parser utility instance

    public WatchlistManager() {
        this.movies = loadFromFile(); // load existing movie records upon instantiation
    }

    public void addMovie(Movie movie) {
        movies.add(movie); // append new movie object to list collection
        saveToFile(); // persist updated movie collection to disk
    }

    public List<Movie> getAllMovies() {
        return movies; // return full internal movie list collection
    }

    public void toggleMovieWatched(String title) {
        for (Movie m : movies) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                m.toggleWatched(); // invert watched state for matching movie title
                saveToFile(); // persist updated state changes to storage
                break; // terminate loop after finding target movie
            }
        }
    }

    private void saveToFile() {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(movies, writer); // serialize movie collection into json file writer
        } catch (IOException e) {
            System.err.println("Error saving watchlist: " + e.getMessage()); // log error message if file write fails
        }
    }

    private List<Movie> loadFromFile() {
        File file = new File(FILE_PATH); // create file handle reference for storage path
        if (!file.exists()) {
            return new ArrayList<>(); // return empty list if storage file does not exist
        }

        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<Movie>>(){}.getType(); // resolve generic list type token for gson
            List<Movie> loadedMovies = gson.fromJson(reader, listType); // deserialize json data into movie collection list
            return loadedMovies != null ? loadedMovies : new ArrayList<>(); // return loaded movies or fallback to empty list
        } catch (IOException e) {
            System.err.println("Error loading watchlist from file: " + e.getMessage()); // log error message if file read fails
            return new ArrayList<>(); // return empty list on exception
        }
    }

    public void clearWatchlist() {
        movies.clear(); // remove all elements from internal movie list
        saveToFile(); // persist empty collection state to storage file
    }
}