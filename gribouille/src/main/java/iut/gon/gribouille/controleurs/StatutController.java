package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class StatutController implements Initializable {
	
	@FXML
	public Label X;

    @FXML
    public Label Y;

    @FXML
    public Label couleur;
    
    @FXML
    public Label epaisseur;
    
    @FXML
    public Label outil;
    
	private Controller controller;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		;
	}
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }

}
