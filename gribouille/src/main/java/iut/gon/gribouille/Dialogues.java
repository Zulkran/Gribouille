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
		if (controller.actualTrace == null) {
			return true;
		}
		ButtonType qAvecSauv = new ButtonType("Enregistrer");
		ButtonType qSansSauv = new ButtonType("Ne pas enregistrer");
		ButtonType cancel = new ButtonType("Annuler");
		Alert a = new Alert(AlertType.NONE, "Êtes-vous sûr de vouloir quitter sans sauvegarder ?", qAvecSauv, qSansSauv, cancel);
		a.setTitle("Quitter");
		ButtonType type = a.showAndWait().get();
		if (type.equals(qSansSauv)) return true;
		if (type.equals(qAvecSauv)) {
			if (controller.sauvegarde() == true) {
				return true;
			}
			return false;
		}
		return false;
	}
}
