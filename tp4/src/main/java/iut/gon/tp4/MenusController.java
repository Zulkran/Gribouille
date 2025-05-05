package iut.gon.tp4;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class MenusController {
	private GrilleModel modele;
	private Scores table;
	
	public MenusController() {
	    this.modele =  new GrilleModel();
	  }
	  
	  public MenusController(Scores score) {
		  this.modele =  new GrilleModel();
		  this.table = score;
	  }
	  
	  private @FXML GridPane grille;
	  private @FXML HBox statut;
	  private @FXML Label joueur;
	
	@FXML
	  public void onMenuNouvelle(ActionEvent evt) {
	    modele.nouvellePartie();
	  }
	  @FXML
	  public void onMenuTable(ActionEvent evt) throws IOException {
		  FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("table.fxml"));
		  Parent root = (Parent) fxmlLoader.load();
		  TableController controller = fxmlLoader.getController();
		  controller.setScores(table);
		  grille.getScene().setRoot(root);
	  }

	  @FXML
	  public void onMenuQuitter(ActionEvent evt) {
	    Platform.exit();
	  }
	  
	  @FXML
	  public void setParam(GrilleModel modele, Scores table) {
		  this.modele = modele;
		  this.table = table;
	  }
}
