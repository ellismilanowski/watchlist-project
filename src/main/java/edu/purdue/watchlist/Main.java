package edu.purdue.watchlist;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {
    public static void main(String[] args) {
        WatchlistManager manager = new WatchlistManager();

        // Start Javalin web server on port 7070, serving files from src/main/resources/public
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        }).start(7070);

        System.out.println("Movie Night server running at http://localhost:7070");
    }
}