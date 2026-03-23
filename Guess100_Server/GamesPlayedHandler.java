package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GamesPlayedHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // Read the input
        String token = readString(JSONin, "Token");

        String query = "SELECT COUNT(*) FROM users JOIN games ON users.id = games.user_id WHERE users.token = ? AND games.finished IS NOT NULL";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, token);

            try (ResultSet rs = stmt.executeQuery();) {
                rs.next();
                response.jsonOut.put("Result", rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}