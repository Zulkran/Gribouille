package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;

public class MenusController implements Initializable{
	
	private Controller controller;
	
	@FXML
	public RadioMenuItem crayon;
	
	@FXML
	public RadioMenuItem etoile;
	
	@FXML
	public ToggleGroup outils;
	
	@FXML
	public ToggleGroup epaisseur;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		outils.selectedToggleProperty().addListener((observableValue, oldValue, newValue) -> {
            if (newValue == etoile) {
            	controller.onEtoile();
            }
            else {
            	controller.onCrayon();
            }
            
		});
		
		epaisseur.selectedToggleProperty().addListener((observableValue, oldValue, newValue) -> {
			controller.setEpaisseur(Integer.parseInt(((RadioMenuItem) newValue).getText()));
		});
			
	}
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
    public void sauvegarde() {
    	controller.sauvegarde();
    }
    
    public void charge() {
    	controller.charge();
    }
    
    public void export() {
    	controller.export();
    }
    
    public void clearDrawing() {
    	controller.dessinController.canvas.getGraphicsContext2D().clearRect(0, 0, controller.dessinController.canvas.getWidth(), controller.dessinController.canvas.getHeight());
    	controller.dessin.setEstModifie(false);
    }
    
    public void onQuitte() {
    	controller.onQuitte();
    }
}
