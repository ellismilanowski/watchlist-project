package edu.purdue.watchlist;

public class Main {
    public static void main(String[] args) {
        System.out.println("Watchlist Project Initialized!");
        Movie testMovie = new Movie("Inception", "Sci-Fi", 148, "Alice");
        System.out.println(testMovie);
    }
}