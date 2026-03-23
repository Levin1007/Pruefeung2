package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public class Guess100_Server {
    private static int port = 50100;

    public static void main(String[] args) {
        try {
            // Initialize the database, if needed
            Database.createDatabase();

            // Create the server and all valid mappings
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/login", new LoginHandler());
            server.createContext("/register", new RegisterHandler());
            server.createContext("/guess", new GuessHandler());
            server.createContext("/gamesPlayed", new GamesPlayedHandler());
            server.createContext("/tokenExists", new TokenExistsHandler());

            // TODO

            // If desired, use multiple threads for processing (here, with 4 threads)
            server.setExecutor(Executors.newFixedThreadPool(4));

            // Start the server
            server.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
