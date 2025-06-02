package iut.gon.gribouille;

import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class Dialogues {
	
	public static boolean confirmation() {
		Alert a = new Alert(AlertType.CONFIRMATION, "Êtes-vous sûr de vouloir quitter ?", ButtonType.YES, ButtonType.NO);
		ButtonType type = a.showAndWait().get();
		if (type == ButtonType.YES) return true;
		return false;
	}
}
