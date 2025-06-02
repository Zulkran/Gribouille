package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Point;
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
			redessine();
		});
		canvas.heightProperty().addListener((obs, oldVal, newVal) -> {
			redessine();
		});
		
		layout.addEventHandler(MouseEvent.MOUSE_MOVED, event -> {
			precX.set(event.getX());
			precY.set(event.getY());
        });
	}
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
	public void redessine() {
		canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		List<Figure> listeFigure = Controller.dessin.getFigures();
		for(int i = 0; i < listeFigure.size(); i++) {
			List<Point> fig = listeFigure.get(i).getPoints();
			for(int j = 0; j < fig.size()-1; j++) {
				canvas.getGraphicsContext2D().strokeLine(fig.get(j).getX(), fig.get(j).getY(), fig.get(j+1).getX(), fig.get(j+1).getY());
			}
		}
	}

}
