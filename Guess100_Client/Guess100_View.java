package ch.kri.multiuser.mua_2026.exam2.Guess100_Client;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

/**
 * This view has two Scene objects, one for the login screen and one for the game screen.
 *
 * We switch to the game screen when the user successfully logs in.
 */
public class Guess100_View {
    private final Guess100_Model model;
    final Stage stage;

    final Scene loginScene;
    final Scene gameScene;

    // Controls for the login scene
    TextField txtServer = new TextField("127.0.0.1");
    TextField txtPort = new TextField("50100");
    TextField txtUsername = new TextField();
    TextField txtPassword = new TextField();
    Button btnRegister = new Button("Register");
    Button btnLogin = new Button("Login");
    Label lblStatus = new Label();

    // Controls for the game scene
    Label lblLastGuess = new Label();
    Label lblHint = new Label();
    TextField txtGuess = new TextField();
    Button btnGo = new Button("Go!");
    Label lblGamesPlayed = new Label();
    Button btnLogout = new Button("Logout");
    Button btnStats = new Button("Stats");
    Label lblStats = new Label("--");

    public Guess100_View(Stage stage, Guess100_Model model) {
        this.loginScene = createLoginScene();
        this.gameScene = createGameScene();
        this.stage = stage;
        this.model = model;
        stage.setTitle("Guess 100");
        stage.setScene(loginScene);
        stage.show();
    }

    private Scene createLoginScene() {
        GridPane root = new GridPane();
        root.setHgap(10);
        root.setVgap(10);
        root.setPadding(new Insets(20));
        root.add(new Label("Server"), 0, 0); root.add(txtServer, 1, 0);
        root.add(new Label("Port"), 0, 1); root.add(txtPort, 1, 1);
        root.add(new Label("Username"), 0, 2); root.add(txtUsername, 1, 2);
        root.add(new Label("Password"), 0, 3); root.add(txtPassword, 1, 3);
        root.add(btnRegister, 0, 4); root.add(btnLogin, 1, 4);
        root.add(lblStatus, 0, 5, 2, 1);
        return new Scene(root);
    }

    private Scene createGameScene() {
        GridPane root = new GridPane();
        root.setHgap(10);
        root.setVgap(10);
        root.setPadding(new Insets(20));
        btnGo.setMaxSize(Double.MAX_VALUE, Region.USE_PREF_SIZE);
        root.add(new Label("Playing Guess 100"), 0, 0, 2, 1);
        root.add(new Region(), 0, 1, 2, 1);
        root.add(new Label("Last guess"), 0, 2); root.add(new Label(), 1, 2);
        root.add(new Label("Hint"), 0, 3); root.add(lblHint, 1, 3);
        root.add(new Label("Your guess"), 0, 4); root.add(txtGuess, 1, 4);
        root.add(btnGo, 0, 5, 2, 1);
        root.add(new Region(), 0, 6, 2, 1);
        root.add(new Label("Games played"), 0, 7); root.add(lblGamesPlayed, 1, 7);
        root.add(btnStats, 0, 8); root.add(lblStats, 1, 8);
        root.add(btnLogout, 0, 9);
        return new Scene(root);
    }
}
