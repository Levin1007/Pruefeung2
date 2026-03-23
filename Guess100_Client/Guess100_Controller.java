package ch.kri.multiuser.mua_2026.exam2.Guess100_Client;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

public class Guess100_Controller {
    private final Guess100_Model model;
    private final Guess100_View view;

    public Guess100_Controller(Guess100_Model model, Guess100_View view) {
        this.model = model;
        this.view = view;

        view.btnRegister.setOnAction(this::register);
        view.btnLogin.setOnAction(this::login);
        view.btnGo.setOnAction(this::guess);
        view.btnStats.setOnAction(this::stats);
        view.btnLogout.setOnAction(this::logout);
    }

    private void register(ActionEvent e) {
        model.setServer(view.txtServer.getText());
        model.setPort(view.txtPort.getText());
        if (model.register(view.txtUsername.getText(), view.txtPassword.getText())) {
            view.lblStatus.setText("Registration successful!");
        } else {
            view.lblStatus.setText("Registration failed!");
        }
    }

    private void login(ActionEvent e) {
        model.setServer(view.txtServer.getText());
        model.setPort(view.txtPort.getText());
        if (model.login(view.txtUsername.getText(), view.txtPassword.getText())) {
            view.stage.setScene(view.gameScene);
            view.lblLastGuess.setText("");
            view.lblHint.setText("");
            view.lblGamesPlayed.setText(Integer.toString(model.getGamesPlayed()));
        } else {
            view.lblStatus.setText("Login failed!");
        }
    }

    private void logout(ActionEvent e) {
        try {
            boolean result = model.logout();
            if (result)
                view.stage.setScene(view.loginScene);
            else
                throw new Exception("Logout failed!");
        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error logging out");
            alert.setContentText(ex.toString());
            alert.showAndWait();
        }
    }

    private void guess(ActionEvent e) {
        int result = model.guess(view.txtGuess.getText());
        view.lblLastGuess.setText(view.txtGuess.getText());
        if (result < 0) {
            view.lblHint.setText("Too low!");
        } else if (result > 0) {
            view.lblHint.setText("Too high!");
        } else { // New game starts automatically
            view.lblLastGuess.setText("");
            view.lblHint.setText("");
            view.lblGamesPlayed.setText(Integer.toString(model.getGamesPlayed()));
        }
    }

    private void stats(ActionEvent e) {
        try {
            double result = model.getStats();
            view.lblStats.setText(Double.toString(result));
        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error getting statistics");
            alert.setContentText(ex.toString());
            alert.showAndWait();
        }
    }
}
