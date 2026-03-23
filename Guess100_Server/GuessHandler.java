package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import com.sun.net.httpserver.HttpExchange;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// A game is currently active if it has no timestamp.
// If there is no active game, create one.
// Apply the guess to the active game.
public class GuessHandler extends Handler {

    @Override
    protected void handlePost(Connection cn, HttpExchange httpExchange, JSONObject JSONin, HandlerResponse response) {
        // Read the inputs
        String token = readString(JSONin, "Token");
        Integer guess = readInteger(JSONin, "Guess");

        String query = "SELECT token, games.id, user_id, secret, finished FROM users JOIN games ON users.id = games.user_id WHERE users.token = ? AND games.finished IS NULL";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, token);

            boolean activeGame = false;
            ResultSet rs = null;
            while (!activeGame) {
                rs = stmt.executeQuery();
                activeGame = rs.next();
                if (!activeGame) {
                    rs.close(); // We will re-open it after creating a new game
                    // Get user ID from token
                    int userId = getUserIdFromToken(cn, token);
                    // Create new game
                    String query2 = "INSERT INTO games (user_id, secret, finished) VALUES (?, ?, NULL)";
                    try (PreparedStatement stmt2 = cn.prepareStatement(query2)) {
                        stmt2.setInt(1, userId);
                        stmt2.setInt(2, (int) (Math.random() * 100) + 1);
                        stmt2.executeUpdate();
                    }
                }
            }

            int secret = rs.getInt("secret");
            if (guess < secret) {
                response.jsonOut.put("Result", -1);
            } else if (guess > secret) {
                response.jsonOut.put("Result", 1);
            } else {
                FinishGame(cn, rs.getInt("id"));
                response.jsonOut.put("Result", 0);
            }
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private int getUserIdFromToken(Connection cn, String token) {
        String query = "SELECT id FROM users WHERE token = ?";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setString(1, token);
            try (ResultSet rs = stmt.executeQuery();) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void FinishGame(Connection cn, int gameId) {
        String query = "UPDATE games SET finished = NOW() WHERE id = ?";
        try (PreparedStatement stmt = cn.prepareStatement(query)) {
            stmt.setInt(1, gameId);
            stmt.executeUpdate();
        } catch (SQLException e) {}
    }
}