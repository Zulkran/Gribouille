package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class DessinController implements Initializable {

	@FXML
	public Pane layout;

	@FXML
	public Canvas canvas;
	
	private Controller controller;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		canvas.widthProperty().bind(layout.widthProperty());
		canvas.heightProperty().bind(layout.heightProperty());
		canvas.widthProperty().addListener((obs, oldVal, newVal) -> {
			controller.redessine();
		});
		canvas.heightProperty().addListener((obs, oldVal, newVal) -> {
			controller.redessine();
		});
		
		layout.addEventHandler(MouseEvent.MOUSE_MOVED, event -> {
			controller.precX.set(event.getX());
			controller.precY.set(event.getY());
        });
	}
	
	public void trace(double x, double y) {
		canvas.getGraphicsContext2D().strokeLine(controller.prevX, controller.prevY, x, y);
	}
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
	public void onMousePressed(MouseEvent evt) {
		controller.outil.onMousePress(evt);
	}
	
	
	public void onMouseDragged(MouseEvent evt) {
		controller.outil.onMouseDrag(evt);
	}
    
	public void setEpaisseur() {
		canvas.getGraphicsContext2D().setLineWidth(controller.epaisseur.get());
	}
	
	public void setCouleur(Color couleur) {
		canvas.getGraphicsContext2D().setStroke(couleur);
	}

}
