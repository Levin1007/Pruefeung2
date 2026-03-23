package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TokenExistsHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // Read the inputs
        String token = readString(JSONin, "Token");

        String query = "SELECT * FROM users WHERE token = ?";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, token);

            try (ResultSet rs = stmt.executeQuery();) {
                if (rs.next()) { // Token found
                    response.jsonOut.put("Result", true);
                } else { // return false
                    response.jsonOut.put("Result", false);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}