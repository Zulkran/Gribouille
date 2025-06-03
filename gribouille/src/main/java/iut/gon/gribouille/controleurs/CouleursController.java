package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.shape.Rectangle;

public class CouleursController {
	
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
	
    public void setControleur(Controller controleur) {
        this.controller = controleur;
    }

}
