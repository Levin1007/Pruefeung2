package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatsHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // We don't actually need the token
        // String token = readString(JSONin, "Token");

        // Get total games played
        // TODO

        // Get total users
        // TODO

        // Calculate result
        double averageGamesPerUser = // TODO

        response.jsonOut.put("Result", averageGamesPerUser);
    }
}