package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegisterHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // Read the inputs
        String user = readString(JSONin, "Username");
        String password = readString(JSONin, "Password");

        String query = "SELECT * FROM users WHERE name = ?";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, user);

            try (ResultSet rs = stmt.executeQuery();) {
                if (rs.next()) { // User exists - cannot register!
                    response.jsonOut.put("Result", false);
                } else { // Register the user
                    String query2 = "INSERT INTO users (name, password) VALUES (?, ?)";
                    try (PreparedStatement stmt2 = cn.prepareStatement(query2)) {
                        stmt2.setString(1, user);
                        stmt2.setString(2, password);
                        stmt2.executeUpdate();
                    }
                    response.jsonOut.put("Result", true);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}