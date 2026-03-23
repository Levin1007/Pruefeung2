package ch.kri.multiuser.mua_2026.exam2.Guess100_Client;

import javafx.application.Application;
import javafx.stage.Stage;

public class Guess100 extends Application {
    private Guess100_Model model;
    private Guess100_View view;
    private Guess100_Controller controller;
    @Override
    public void start(Stage stage) throws Exception {
        model = new Guess100_Model();
        view = new Guess100_View(stage, model);
        controller = new Guess100_Controller(model, view);
    }
}
