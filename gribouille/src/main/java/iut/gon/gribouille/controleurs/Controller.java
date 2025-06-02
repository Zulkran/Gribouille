package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import iut.gon.gribouille.modele.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class Controller implements Initializable{
	
	public double prevX;
	public double prevY;
	public final Dessin dessin = new Dessin();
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
		
		menusController.setControleur(this);
		couleursController.setControleur(this);
		statutController.setControleur(this);
		dessinController.setControleur(this);
		
		
		statutController.X.textProperty().bind(precX.asString("%.2f"));
		statutController.Y.textProperty().bind(precY.asString("%.2f"));
		statutController.epaisseur.textProperty().bind(epaisseur.asString());
		statutController.couleur.textProperty().bind(color.asString());

	}
	
	public void redessine() {
		dessinController.canvas.getGraphicsContext2D().clearRect(0, 0, dessinController.canvas.getWidth(), dessinController.canvas.getHeight());
		List<Figure> listeFigure = dessin.getFigures();
		for(int i = 0; i < listeFigure.size(); i++) {
			List<Point> fig = listeFigure.get(i).getPoints();
			for(int j = 0; j < fig.size()-1; j++) {
				dessinController.canvas.getGraphicsContext2D().strokeLine(fig.get(j).getX(), fig.get(j).getY(), fig.get(j+1).getX(), fig.get(j+1).getY());
			}
		}
	}
}
