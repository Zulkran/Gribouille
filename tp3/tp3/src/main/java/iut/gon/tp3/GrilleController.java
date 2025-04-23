package iut.gon.tp3;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class GrilleController implements Initializable {
	@FXML GridPane grille;
	private Label labTab[][];
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		grille.setStyle("-fx-background-color: seashell");
		labTab = new Label[3][3];
		
		for(int lg = 0; lg < 3; lg++) {
			for(int col = 0; col < 3; col++) {
				labTab[lg][col] = new Label(String.format("L%dC%d", lg, col));
				grille.add(labTab[lg][col], col, lg);
				labTab[lg][col].setMaxSize(1000, 1000);
				labTab[lg][col].setAlignment(Pos.CENTER);
				
		        labTab[lg][col].addEventFilter(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
		        	@Override
		        	public void handle(MouseEvent evt) {
		        		((Label) evt.getSource()).setText("Bonjour");
		        	}
		        });
			}
		}
	}
}
