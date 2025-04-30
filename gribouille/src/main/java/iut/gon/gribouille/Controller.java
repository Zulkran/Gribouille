package iut.gon.gribouille;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class Controller implements Initializable{
	
	private double prevX;
	private double prevY;


    @FXML
    private Label X;

    @FXML
    private Label Y;

    @FXML
    private Label couleur;

    @FXML
    private ColorPicker chooseColor;

    @FXML
    private Rectangle rouge;

    @FXML
    private Rectangle vert;

    @FXML
    private Rectangle bleu;

    @FXML
    private Rectangle cyan;

    @FXML
    private Rectangle violet;

    @FXML
    private Rectangle jaune;

    @FXML
    private Rectangle noir;

    @FXML
    private Rectangle blanc;

    @FXML
    private Pane layout;

    @FXML
    private Canvas canvas;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		System.out.println("entré");
		canvas.setHeight(layout.getPrefHeight());
		canvas.setWidth(layout.getPrefWidth());
		canvas.setLayoutX(layout.getLayoutX());
		canvas.setLayoutY(layout.getLayoutY());
	}
	
	
	public void onMousePressed(MouseEvent evt) {
        prevX = evt.getX();
        prevY = evt.getY();
	}
	

	public void onMouseDragged(MouseEvent evt) {
		double x = evt.getX();
        double y = evt.getY();
        canvas.getGraphicsContext2D().strokeLine(prevX, prevY, x, y);

        prevX = x;
        prevY = y;
	}
}
