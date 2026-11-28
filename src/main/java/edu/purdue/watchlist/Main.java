package edu.purdue.watchlist;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        WatchlistManager manager = new WatchlistManager();

        manager.addMovie(new Movie("Inception", "Sci-Fi", 148, "Alice"));
        manager.addMovie(new Movie("Toy Story", "Animation", 81, "Bob"));
        manager.addMovie(new Movie("Interstellar", "Sci-Fi", 169, "Charlie"));

        System.out.println("--- All Sci-Fi Movies ---");
        List<Movie> sciFiMovies = manager.filterByGenre("Sci-Fi");
        for (Movie m : sciFiMovies) {
            System.out.println(m);
        }
    }
}