package iut.gon.gribouille.controleurs;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CouleursController implements Initializable {
	
	@FXML
	public VBox colorPanel;
	
	@FXML
    public ColorPicker chooseColor;
	
	@FXML
	public Rectangle rouge;

    @FXML
    public Rectangle vert;

    @FXML
    public Rectangle bleu;

    @FXML
    public Rectangle cyan;

    @FXML
    public Rectangle violet;

    @FXML
    public Rectangle jaune;

    @FXML
    public Rectangle noir;

    @FXML
    public Rectangle blanc;
    
	private Controller controller;
	public Rectangle oldTarget;
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		colorPanel.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
			if(oldTarget != null) {
				oldTarget.setArcHeight(5);
				oldTarget.setArcWidth(5);
				oldTarget.setStrokeWidth(1);
			}
			if(event.getTarget() instanceof Rectangle) {
				oldTarget = (Rectangle) event.getTarget();
				controller.setCouleur(Color.valueOf(oldTarget.getFill().toString()));
				oldTarget.setArcHeight(10);
				oldTarget.setArcWidth(10);
				oldTarget.setStrokeWidth(5);
			}
        });
	}
	
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }
    
    public void changeColorWithPicker() {
    	controller.setCouleur(chooseColor.getValue());
    }

}
