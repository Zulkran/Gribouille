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
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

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
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
	public void onMousePressed(MouseEvent evt) {
		controller.prevX = evt.getX();
        controller.prevY = evt.getY();
        controller.actualTrace = new Trace(1, "black", evt.getX(), evt.getY());
        controller.dessin.addFigure(controller.actualTrace);
        
        //mise à jour coordonné même lors du pression sur la souris
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());
	}
	
	
	public void onMouseDragged(MouseEvent evt) {
		double x = evt.getX();
        double y = evt.getY();
        canvas.getGraphicsContext2D().strokeLine(controller.prevX, controller.prevY, x, y);
        controller.actualTrace.addPoint(new Point(x, y));

        controller.prevX = x;
        controller.prevY = y;
        
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());
	}
    

}
