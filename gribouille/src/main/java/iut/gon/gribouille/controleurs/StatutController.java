package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatutController {
	
	@FXML
	public Label X;

    @FXML
    public Label Y;

    @FXML
    public Label couleur;
    
	private Controller controller;
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }

}
