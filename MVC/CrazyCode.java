package ch.kri.multiuser.mua_2026.exam2.MVC;

import javafx.application.Application;
import javafx.stage.Stage;

public class CrazyCode extends Application {

	public static void main(String[] args) {
		launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		CrazyCodeModel model = new CrazyCodeModel();
		CrazyCodeView view = new CrazyCodeView(stage, model);
		CrazyCodeController controller = new CrazyCodeController(model, view);
		view.start();
	}
}
