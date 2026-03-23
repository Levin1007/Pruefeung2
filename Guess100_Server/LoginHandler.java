package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // Read the inputs
        String user = readString(JSONin, "Username");
        String password = readString(JSONin, "Password");

        String query = "SELECT * FROM users WHERE name = ? AND password = ?";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, user);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery();) {
                // If username and password exist, create a token and return it.
                // Otherwise, return null
                if (rs.next()) { // User exists
                    // Get the user ID - we need it to save the token
                    int id = rs.getInt("id");

                    // Create a token
                    String token = Integer.toString((int) (Math.random() * 1000000000));

                    // Save the token in the database
                    String query2 = "UPDATE users SET token = ? WHERE id = ?";
                    try (PreparedStatement stmt2 = cn.prepareStatement(query2)) {
                        stmt2.setString(1, token);
                        stmt2.setInt(2, id);
                        stmt2.executeUpdate();
                    }

                    // Return the token to the calling client
                    response.jsonOut.put("Token", token);
                } else { // No such user, or wrong password
                    response.jsonOut.put("Token", JSONObject.NULL);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}