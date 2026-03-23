package ch.kri.multiuser.mua_2026.exam2.MVC;

import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;

public class CrazyCodeController {
	CrazyCodeModel model;
	CrazyCodeView view;

	public CrazyCodeController(CrazyCodeModel model, CrazyCodeView view) {
		this.model = model;
		this.view = view;

        // Validate the key when it is changed
        // Key nach jeder Änderung validieren
        view.txtKey.textProperty().addListener(
        		(observable, oldValue, newValue) ->
                        view.txtKey.setText(validateKey(newValue)));

		// Property binding: Disable the button if the key or input text is empty
        // Property binding: Button deaktivieren, wenn Key oder Eingabe leer ist
		view.btnEncode.disableProperty().bind(Bindings.or(
                view.txtInput.textProperty().isEmpty(),
                view.txtKey.textProperty().isEmpty()
        ));
		
		// When the button is clicked, call the method encode
        // Beim Button-Klick die Methode encode aufrufen
		view.btnEncode.setOnAction(this::encode);

	}
	
	// Make the key upper-case, remove all characters outside A-Z
    // Key grossschreiben, alle Zeichen ausser A-Z entfernen
	private String validateKey(String key) {
        // TODO
	}

	// Get key and input text from the view, encode, display result
    // Key und Eingabe aus View holen, codieren, Ergebnis anzeigen
	private void encode(ActionEvent e) {
        // TODO
	}
}
