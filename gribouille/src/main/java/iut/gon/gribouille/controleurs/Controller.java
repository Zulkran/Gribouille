package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Controller implements Initializable{
	
	public double prevX;
	public double prevY;
	private Dessin dessin;
	public final SimpleDoubleProperty precX = new SimpleDoubleProperty();
	public final SimpleDoubleProperty precY = new SimpleDoubleProperty();
	public final SimpleObjectProperty<Color> color = new SimpleObjectProperty<Color>(Color.BLACK);
	public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);


	@FXML
	public MenusController menusController;
	@FXML
	public CouleursController couleursController;
	@FXML
	public StatutController statutController;
	@FXML
	public DessinController dessinController;

    private Trace actualTrace;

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
		
		X.textProperty().bind(precX.asString("%.2f"));
		Y.textProperty().bind(precY.asString("%.2f"));
		
		layout.addEventHandler(MouseEvent.MOUSE_MOVED, event -> {
			precX.set(event.getX());
			precY.set(event.getY());
        });
	}
	
	
	public void onMousePressed(MouseEvent evt) {
        prevX = evt.getX();
        prevY = evt.getY();
        actualTrace = new Trace(1, "black", evt.getX(), evt.getY());
        dessin.addFigure(actualTrace);
        
        //mise à jour coordonné même lors du pression sur la souris
        precX.set(evt.getX());
        precY.set(evt.getY());
	}
	

	public void onMouseDragged(MouseEvent evt) {
		double x = evt.getX();
        double y = evt.getY();
        canvas.getGraphicsContext2D().strokeLine(prevX, prevY, x, y);
        actualTrace.addPoint(new Point(x, y));

        prevX = x;
        prevY = y;
        
        precX.set(evt.getX());
        precY.set(evt.getY());
	}
	
	public void setDessin(Dessin dessin) {
		this.dessin = dessin;
	}
	
	public void redessine() {
		canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
		List<Figure> listeFigure = dessin.getFigures();
		for(int i = 0; i < listeFigure.size(); i++) {
			List<Point> fig = listeFigure.get(i).getPoints();
			for(int j = 0; j < fig.size()-1; j++) {
				canvas.getGraphicsContext2D().strokeLine(fig.get(j).getX(), fig.get(j).getY(), fig.get(j+1).getX(), fig.get(j+1).getY());
			}
		}
	}
}
