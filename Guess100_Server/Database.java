package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * We maintain a singleton database connection to the H2 server. The server is started when we first connect to it.
 */
public class Database {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:h2:~/guess100", "sa", "");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    public void closeConnection() {
//        try {
//            cn.close();
//        } catch (SQLException ignored) {
//        }
//        cn = null;
//    }

    public static void createDatabase() {
        try (Statement stmt = getConnection().createStatement()) {

            // Initialize the tables, if they do not exist
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS users (" +
                            "    id INT PRIMARY KEY AUTO_INCREMENT, " +
                            "    name VARCHAR(50), " +
                            "    password VARCHAR(50), " +
                            "    token VARCHAR(50)" +
                            ")"
            );
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS games (" +
                            "    id INT PRIMARY KEY AUTO_INCREMENT, " +
                            "    user_id INT, " +
                            "    secret INT, " +
                            "    finished TIMESTAMP, " +
                            "    CONSTRAINT fk_game_user FOREIGN KEY (user_id) REFERENCES users(id)" +
                            ")"
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

