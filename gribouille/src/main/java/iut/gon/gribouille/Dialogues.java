package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controller;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class Dialogues {
	
	public static boolean confirmation() {
		Alert a = new Alert(AlertType.CONFIRMATION, "Êtes-vous sûr de vouloir quitter ?", ButtonType.YES, ButtonType.NO);
		ButtonType type = a.showAndWait().get();
		if (type == ButtonType.YES) return true;
		return false;
	}
	
	public static boolean quitterSauvegarde(Controller controller) {
		Alert a = new Alert(AlertType.CONFIRMATION, "Êtes-vous sûr de vouloir quitter sans sauvegarder ?", ButtonType.YES, ButtonType.APPLY, ButtonType.NO);
		a.setTitle("Quitter");
		ButtonType type = a.showAndWait().get();
		if (type == ButtonType.YES) return true;
		if (type == ButtonType.APPLY) {
			if (controller.sauvegarde() == true) {
				return true;
			}
			return false;
		}
		return false;
	}
}
