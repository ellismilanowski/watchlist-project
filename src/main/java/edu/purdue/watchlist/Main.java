package edu.purdue.watchlist; // define project package scope

import com.google.gson.Gson; // import json serialization tool
import io.javalin.Javalin; // import lightweight web framework
import io.javalin.http.staticfiles.Location; // import file path resolver for server

public class Main {
    public static void main(String[] args) {
        WatchlistManager manager = new WatchlistManager(); // initialize manager object for data operations
        Gson gson = new Gson(); // initialize json converter utility

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH); // configure public asset folder location
        }).start(7070); // launch local web server on port 7070

        // GET all movies
        app.get("/api/movies", ctx -> {
            ctx.contentType("application/json"); // set response header to json format
            ctx.result(gson.toJson(manager.getAllMovies())); // serialize and return complete movie list
        });

        // GET filtered movies
        app.get("/api/movies/filter", ctx -> {
            String genre = ctx.queryParam("genre"); // extract genre filter query parameter
            String maxRuntimeStr = ctx.queryParam("maxRuntime"); // extract runtime limit parameter string
            int maxRuntime = (maxRuntimeStr != null && !maxRuntimeStr.isEmpty()) ? Integer.parseInt(maxRuntimeStr) : 999; // parse runtime or default to max limit

            var filtered = manager.getAllMovies().stream()
                    .filter(m -> (genre == null || genre.isEmpty() || m.getGenre().equalsIgnoreCase(genre))) // filter list by matching genre if provided
                    .filter(m -> m.getRuntimeMinutes() <= maxRuntime) // filter list by runtime threshold
                    .toList(); // collect filtered results into list

            ctx.contentType("application/json"); // set response header to json
            ctx.result(gson.toJson(filtered)); // serialize and return filtered movie collection
        });

        // GET random movie
        app.get("/api/movies/random", ctx -> {
            String genre = ctx.queryParam("genre"); // extract optional genre query parameter

            var pool = manager.getAllMovies().stream()
                    .filter(m -> (genre == null || genre.isEmpty() || m.getGenre().equalsIgnoreCase(genre))) // filter movie pool by genre criteria
                    .toList(); // gather matching movies into list

            if (pool.isEmpty()) {
                ctx.status(404).result("No movies found matching criteria!"); // return 404 error if pool has no items
                return; // exit execution path early
            }

            java.util.Random rand = new java.util.Random(); // instantiate random number generator
            Movie selected = pool.get(rand.nextInt(pool.size())); // pick random movie index from pool

            ctx.contentType("application/json"); // set response content type to json
            ctx.result(gson.toJson(selected)); // serialize and return selected movie object
        });

        // POST add movie
        app.post("/api/movies", ctx -> {
            String title = ctx.formParam("title"); // extract movie title from form data
            String genre = ctx.formParam("genre"); // extract movie genre from form data
            int runtime = Integer.parseInt(ctx.formParam("runtimeMinutes")); // parse movie runtime minutes from form data
            String suggestedBy = ctx.formParam("suggestedBy"); // extract recommender name from form data

            manager.addMovie(new Movie(title, genre, runtime, suggestedBy)); // create and save new movie entry
            ctx.status(201); // return HTTP 201 created status code
        });

        // POST toggle watched status
        app.post("/api/movies/toggle", ctx -> {
            String title = ctx.formParam("title"); // extract movie title parameter for toggling
            if (title != null) {
                manager.toggleMovieWatched(title); // switch watched state for matching title
                ctx.status(200); // return HTTP 200 success status
            } else {
                ctx.status(400); // return HTTP 400 bad request if title missing
            }
        });

        // POST endpoint to clear all saved movies
        app.post("/api/movies/clear", ctx -> {
            manager.clearWatchlist(); // wipe all stored movie data
            ctx.status(200).result("Watchlist cleared successfully."); // return success confirmation message
        });

        System.out.println("Movie Night server running at http://localhost:7070"); // log server startup message to console
    }
}