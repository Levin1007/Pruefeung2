package ch.kri.multiuser.mua_2026.exam2.Guess100_Client;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class Guess100_Model {
    private String server;
    private String port;
    private final HttpClient client = HttpClient.newBuilder().build();

    private String token;

    public Guess100_Model() {
    }

    // TODO: Really need UI error checking, before coming here...
    public void setServer(String server) {
        this.server = server;
    }

    // TODO: Really need UI error checking, before coming here...
    public void setPort(String portStr) {
        int port = Integer.parseInt(portStr);
        if (port >= 1024 && port <= 65535) this.port = portStr;
    }

    public boolean register(String username, String password) {
        try {
            JSONObject jsonIn = new JSONObject();
            jsonIn.put("Username", username);
            jsonIn.put("Password", password);
            JSONObject jsonOut = makeRequest("/register", jsonIn);
            return (jsonOut.getBoolean("Result"));
        } catch (Exception e) {
            return false;
        }
    }

    public boolean login(String username, String password) {
        try {
            JSONObject jsonIn = new JSONObject();
            jsonIn.put("Username", username);
            jsonIn.put("Password", password);
            JSONObject jsonOut = makeRequest("/login", jsonIn);
            token = (jsonOut.getString("Token"));
            return token != null;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean logout() throws Exception {
        JSONObject jsonIn = new JSONObject();
        jsonIn.put("Token", token);
        JSONObject jsonOut = makeRequest("/logout", jsonIn);
        boolean result = jsonOut.getBoolean("Result");

        if (result) {
            // Testet, dass das Token wirklich nicht mehr existiert
            jsonIn = new JSONObject();
            jsonIn.put("Token", token);
            jsonOut = makeRequest("/tokenExists", jsonIn);
            if (jsonOut.getBoolean("Result")) throw new Exception("Token not deleted!");
        }
        return result;
    }

    // TODO: Really need UI error checking, before coming here...
    public int guess(String guessStr) {
        try {
            JSONObject jsonIn = new JSONObject();
            jsonIn.put("Token", token);
            jsonIn.put("Guess", Integer.parseInt(guessStr));
            JSONObject jsonOut = makeRequest("/guess", jsonIn);
            return jsonOut.getInt("Result");
        } catch (Exception e) {
            return 0;
        }
    }

    public int getGamesPlayed() {
        try {
            JSONObject jsonIn = new JSONObject();
            jsonIn.put("Token", token);
            JSONObject jsonOut = makeRequest("/gamesPlayed", jsonIn);
            return jsonOut.getInt("Result");
        } catch (Exception e) {
            return -1;
        }
    }

    public double getStats() throws Exception {
        JSONObject jsonIn = new JSONObject();
        jsonIn.put("Token", token);
        JSONObject jsonOut = makeRequest("/stats", jsonIn);
        return jsonOut.getDouble("Result");
    }

    // Send a request to the server, and return the response as JSON
    private JSONObject makeRequest(String path, JSONObject input) throws Exception {
        URI uri = new URI("http://" + server + ":" + port + path);
        HttpRequest request = HttpRequest.newBuilder().uri(uri)
                .timeout(Duration.of(3, ChronoUnit.SECONDS))
                .POST(HttpRequest.BodyPublishers.ofString(input.toString()))
                .build();
        HttpResponse<String> response;
        response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return new JSONObject(response.body());
        } else {
            return null;
        }
    }
}
