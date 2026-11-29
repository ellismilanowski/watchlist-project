package edu.purdue.watchlist;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {
    public static void main(String[] args) {
        WatchlistManager manager = new WatchlistManager();
        Gson gson = new Gson();

        // Start Javalin web server on port 7070, serving static files from src/main/resources/public
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        }).start(7070);

        // GET endpoint to retrieve all movies as JSON
        app.get("/api/movies", ctx -> {
            ctx.contentType("application/json");
            ctx.result(gson.toJson(manager.getAllMovies()));
        });

        // GET endpoint to filter movies by genre and max runtime
        app.get("/api/movies/filter", ctx -> {
            String genre = ctx.queryParam("genre");
            String maxRuntimeStr = ctx.queryParam("maxRuntime");
            int maxRuntime = (maxRuntimeStr != null && !maxRuntimeStr.isEmpty()) ? Integer.parseInt(maxRuntimeStr) : 999;

            var filtered = manager.getAllMovies().stream()
                    .filter(m -> (genre == null || genre.isEmpty() || m.getGenre().equalsIgnoreCase(genre)))
                    .filter(m -> m.getRuntimeMinutes() <= maxRuntime)
                    .toList();

            ctx.contentType("application/json");
            ctx.result(gson.toJson(filtered));
        });

        // GET endpoint to pick a random movie (with optional genre filter)
        app.get("/api/movies/random", ctx -> {
            String genre = ctx.queryParam("genre");

            var pool = manager.getAllMovies().stream()
                    .filter(m -> (genre == null || genre.isEmpty() || m.getGenre().equalsIgnoreCase(genre)))
                    .toList();

            if (pool.isEmpty()) {
                ctx.status(404).result("No movies found matching criteria!");
                return;
            }

            java.util.Random rand = new java.util.Random();
            Movie selected = pool.get(rand.nextInt(pool.size()));

            ctx.contentType("application/json");
            ctx.result(gson.toJson(selected));
        });

        // POST endpoint to add a movie from recommendation forms
        app.post("/api/movies", ctx -> {
            String title = ctx.formParam("title");
            String genre = ctx.formParam("genre");
            int runtime = Integer.parseInt(ctx.formParam("runtimeMinutes"));
            String suggestedBy = ctx.formParam("suggestedBy");

            manager.addMovie(new Movie(title, genre, runtime, suggestedBy));
            ctx.status(201);
        });

        System.out.println("Movie Night server running at http://localhost:7070");
    }
}