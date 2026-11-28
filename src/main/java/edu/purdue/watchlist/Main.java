package edu.purdue.watchlist;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {
    public static void main(String[] args) {
        WatchlistManager manager = new WatchlistManager();
        Gson gson = new Gson();

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        }).start(7070);

        // GET endpoint: Manually serialize with Gson to avoid missing Jackson mapper
        app.get("/api/movies", ctx -> {
            ctx.contentType("application/json");
            ctx.result(gson.toJson(manager.getAllMovies()));
        });

        // POST endpoint to add a movie from the form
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