package edu.purdue.watchlist;

public class Movie {
    private final String title;
    private final String genre;
    private final int runtimeMinutes;
    private final String suggestedBy;
    private boolean watched;

    public Movie(String title, String genre, int runtimeMinutes, String suggestedBy) {
        this.title = title;
        this.genre = genre;
        this.runtimeMinutes = runtimeMinutes;
        this.suggestedBy = suggestedBy;
        this.watched = false;
    }

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getRuntimeMinutes() { return runtimeMinutes; }
    public String getSuggestedBy() { return suggestedBy; }
    public boolean isWatched() { return watched; }
    public void setWatched(boolean watched) { this.watched = watched; }
    public void toggleWatched() { this.watched = !this.watched; }
}