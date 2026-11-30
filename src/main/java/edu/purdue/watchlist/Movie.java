package edu.purdue.watchlist; // define project package scope

public class Movie {
    private final String title; // store movie title string
    private final String genre; // store movie genre category string
    private final int runtimeMinutes; // store movie duration in minutes
    private final String suggestedBy; // store name of recommender
    private boolean watched; // track whether movie has been watched

    public Movie(String title, String genre, int runtimeMinutes, String suggestedBy) {
        this.title = title; // assign constructor title argument
        this.genre = genre; // assign constructor genre argument
        this.runtimeMinutes = runtimeMinutes; // assign constructor runtime argument
        this.suggestedBy = suggestedBy; // assign constructor suggester argument
        this.watched = false; // initialize watched status to false by default
    }

    public String getTitle() { return title; } // return movie title value
    public String getGenre() { return genre; } // return movie genre value
    public int getRuntimeMinutes() { return runtimeMinutes; } // return runtime duration value
    public String getSuggestedBy() { return suggestedBy; } // return recommender name value
    public boolean isWatched() { return watched; } // return current watched boolean state
    public void setWatched(boolean watched) { this.watched = watched; } // update watched status explicitly
    public void toggleWatched() { this.watched = !this.watched; } // invert current watched boolean state
}