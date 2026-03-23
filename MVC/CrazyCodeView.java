package ch.kri.multiuser.mua_2026.exam2.MVC;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CrazyCodeView {
	Stage stage;
	CrazyCodeModel model;
	
	// All components in the GUI
    // Alle Komponenten in der GUI
    Label lblKey = new Label("Key");
    TextField txtKey = new TextField();
	Label lblInput = new Label("Input text");
	TextField txtInput = new TextField();
	Button btnEncode = new Button("Encode");
	Label lblOutput = new Label("Output text");
	TextField txtOutput = new TextField();

	public CrazyCodeView(Stage stage, CrazyCodeModel model) {
		this.stage = stage;
		this.model = model;
		
		// Create the layout shown
        // Layout erstellen

        // TODO

		root.setPadding(new Insets(10));
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("CrazyCode");
	}

	void start() {
		stage.show();
	}
}
