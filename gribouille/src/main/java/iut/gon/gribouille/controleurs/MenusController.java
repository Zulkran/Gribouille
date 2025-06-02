package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.Initializable;

public class MenusController implements Initializable{
	
	private Controller controller;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		;
	}
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
    public void onQuitte() {
    	Platform.exit();
    }
}
