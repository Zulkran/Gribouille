package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class ControleurDemineur implements Initializable{
	
	private ModeleDemineur modele;

	@FXML
    private MenuItem quitter;

    @FXML
    private RadioMenuItem facile;

    @FXML
    private ToggleGroup difficulte;

    @FXML
    private RadioMenuItem moyen;

    @FXML
    private RadioMenuItem difficile;

    @FXML
    private TextField nb_inconnus;

    @FXML
    private TextField nb_marques;

    @FXML
    private GridPane tableau;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		difficulte.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
			
			  @Override
		      public void changed(ObservableValue<? extends Toggle> ov, Toggle old_toggle, Toggle new_toggle) {
		        if (difficulte.getSelectedToggle() != null) {
		          initGrille(String.valueOf(difficulte.getSelectedToggle().getUserData()));
		          nb_inconnus.setText(String.valueOf(modele.getNbInconnues()));
		  		  nb_marques.setText(String.valueOf(modele.getNbMarques()));
		        }
		      }
			  
		 });
		
		nb_inconnus.setText(new String("0"));
		nb_marques.setText(new String("0"));

	}
	
	public void initGrille(String userData) {
		String[] str = userData.split(";");
		
		//Vérification que la chaîne fait la bonne taille
		if (str.length != 3) return;
		
		//Définition BackGround
		Background inconnu = new Background(new BackgroundFill(Color.AQUA, new CornerRadii(20), Insets.EMPTY));
		Background libre = new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY));
		Background echec = new Background(new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY));
		Background marquee = new Background(new BackgroundFill(Color.LEMONCHIFFON, CornerRadii.EMPTY, Insets.EMPTY));
		
		tableau.getRowConstraints().clear();
	    tableau.getColumnConstraints().clear();
		for(int i = 0; i < Integer.valueOf(str[1]); i++) {
			tableau.getRowConstraints().addAll(new RowConstraints( 32 ));
		}
		for(int j = 0; j < Integer.valueOf(str[0]); j++) {
			tableau.getColumnConstraints().addAll(new ColumnConstraints( 32 ));
		}
		this.modele= new ModeleDemineur(Integer.valueOf(str[1]), Integer.valueOf(str[0]), Integer.valueOf(str[2]));
		
		
		for(int i = 0; i < Integer.valueOf(str[0]); i++) {
			for(int j = 0; j < Integer.valueOf(str[1]); j++) {
				Label label = new Label();
				label.setBackground(inconnu);
				label.setAlignment(Pos.CENTER);
				tableau.add(label, i, j);
			}			
		}

	}
    
    
}
