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
	public Dessin dessin;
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

    public Trace actualTrace;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		statutController.X.textProperty().bind(precX.asString("%.2f"));
		statutController.Y.textProperty().bind(precY.asString("%.2f"));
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
        dessinController.canvas.getGraphicsContext2D().strokeLine(prevX, prevY, x, y);
        actualTrace.addPoint(new Point(x, y));

        prevX = x;
        prevY = y;
        
        precX.set(evt.getX());
        precY.set(evt.getY());
	}
	
	public void setDessin(Dessin dessin) {
		this.dessin = dessin;
	}
}
