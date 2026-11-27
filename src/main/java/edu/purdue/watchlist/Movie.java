package edu.purdue.watchlist;

/**
 * Represents a movie suggestion submitted by a group member.
 */
public class Movie {
    private final String title;
    private final String genre;
    private final int runtimeMinutes;
    private final String suggestedBy;

    public Movie(String title, String genre, int runtimeMinutes, String suggestedBy) {
        this.title = title;
        this.genre = genre;
        this.runtimeMinutes = runtimeMinutes;
        this.suggestedBy = suggestedBy;
    }

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getRuntimeMinutes() { return runtimeMinutes; }
    public String getSuggestedBy() { return suggestedBy; }

    @Override
    public String toString() {
        return title + " (" + genre + ", " + runtimeMinutes + " mins) - Suggested by: " + suggestedBy;
    }
}