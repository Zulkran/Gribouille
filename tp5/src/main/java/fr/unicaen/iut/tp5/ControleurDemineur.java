package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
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
		Node node = tableau.getChildren().get(0);
		tableau.getChildren().clear();
		tableau.getChildren().add(0,node);
		
		String[] str = userData.split(";");
		
		//Vérification que la chaîne fait la bonne taille
		if (str.length != 3) return;
		
		//Définition BackGround
		Background inconnu = new Background(new BackgroundFill(Color.AQUA, null, null));
		Background libre = new Background(new BackgroundFill(Color.LIGHTGRAY, null, null));
		Background echec = new Background(new BackgroundFill(Color.RED, null, null));
		Background marquee = new Background(new BackgroundFill(Color.LEMONCHIFFON, null, null));
		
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
		        label.setText("?");
		        label.setAlignment(Pos.CENTER);
		        label.setPrefSize(31, 31);

		        tableau.add(label, i, j);
		        
		        int xi = i;
		        int xj = j;
		        label.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {

					@Override
					public void handle(MouseEvent event) {
						MouseButton button = event.getButton();
						
						if(modele.estPerdu()) {
							event.consume();
						}
						else {
							if(button == MouseButton.PRIMARY) {
								modele.revele(xj, xi);
								label.setText(modele.getText(xj, xi));
								if(modele.estPerdu()) {
									label.setBackground(echec);
								}
								else {
									label.setBackground(libre);
								}
								
							}
							else if(button == MouseButton.SECONDARY) {
								modele.marque(xj, xi);
								label.setText(modele.getText(xj, xi));
								if(label.getText() == "P") {
									label.setBackground(marquee);
								}
								else {
									label.setBackground(inconnu);
								}
							}
						}
					}
		        	
		        });
			}			
		}

	}
    
    
}
