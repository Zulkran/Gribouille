package iut.gon.tp3;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class GrilleController implements Initializable {
	@FXML GridPane grille;
	private Label labTab[][];
	GrilleModel model;
	
	GrilleController(GrilleModel model) {
		this.model = model;
	}
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		grille.setStyle("-fx-background-color: seashell");
		labTab = new Label[3][3];
		
		for(int lg = 0; lg < 3; lg++) {
			for(int col = 0; col < 3; col++) {
				labTab[lg][col] = new Label();
				SimpleStringProperty spl = model.getCase(lg, col);
				labTab[lg][col].textProperty().bind(spl);
				grille.add(labTab[lg][col], col, lg);
				labTab[lg][col].setMaxSize(1000, 1000);
				labTab[lg][col].setAlignment(Pos.CENTER);
				
				int lg2 = lg;
				int col2 = col;
		        labTab[lg][col].addEventFilter(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
		        	@Override
		        	public void handle(MouseEvent evt) {
		        		spl.set("Bonjour");
		        	}
		        });
			}
		}
	}
}
