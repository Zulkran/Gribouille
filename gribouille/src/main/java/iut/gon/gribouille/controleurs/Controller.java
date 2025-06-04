package iut.gon.gribouille.controleurs;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import javax.imageio.ImageIO;
import javax.swing.JFileChooser;

import iut.gon.gribouille.Dialogues;
import iut.gon.gribouille.modele.*;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;
import javafx.stage.Window;

public class Controller implements Initializable{
	
	public double prevX;
	public double prevY;
	public final Dessin dessin = new Dessin();
	public final SimpleDoubleProperty precX = new SimpleDoubleProperty();
	public final SimpleDoubleProperty precY = new SimpleDoubleProperty();
	public final SimpleObjectProperty<Color> color = new SimpleObjectProperty<Color>(Color.BLACK);
	public final SimpleIntegerProperty epaisseur = new SimpleIntegerProperty(1);
	
	public Outil outil = new OutilCrayon(this);
	
	public Stage stage;


	@FXML
	public MenusController menusController;
	@FXML
	public CouleursController couleursController;
	@FXML
	public StatutController statutController;
	@FXML
	public DessinController dessinController;

    public Figure actualTrace;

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
		
		statutController.outil.setText("Crayon");

	}
	
	public void setStage(Stage stage) {
		this.stage = stage;
		titleModifier();
	}
	
	public void redessine() {
		dessinController.canvas.getGraphicsContext2D().clearRect(0, 0, dessinController.canvas.getWidth(), dessinController.canvas.getHeight());
		List<Figure> listeFigure = dessin.getFigures();
		int localEpaisseur = epaisseur.get();
		Color localColor = color.get();
		for(Figure figure : listeFigure) {
			if(figure instanceof Trace) {
				List<Point> fig = figure.getPoints();
				for(int j = 0; j < fig.size()-1; j++) {
					this.setEpaisseur(figure.getEpaisseur());
					this.setCouleur(Color.web(figure.getCouleur().toString()));
					dessinController.canvas.getGraphicsContext2D().strokeLine(fig.get(j).getX(), fig.get(j).getY(), fig.get(j+1).getX(), fig.get(j+1).getY());
				}
			}
			else if(figure instanceof Etoile) {
				List<Point> fig = figure.getPoints();
				for(int j = 0; j < fig.size()-1; j++) {
					this.setEpaisseur(figure.getEpaisseur());
					this.setCouleur(Color.web(figure.getCouleur().toString()));
					dessinController.canvas.getGraphicsContext2D().strokeLine(((Etoile) figure).getCentre().getX(), ((Etoile) figure).getCentre().getY(), fig.get(j+1).getX(), fig.get(j+1).getY());
				}
			}
		}
		this.setEpaisseur(localEpaisseur);
		this.setCouleur(localColor);
	}
	
	public void onCrayon() {
		outil = new OutilCrayon(this);
		statutController.outil.setText("Crayon");
	}
	
	public void onEtoile() {
		outil = new OutilEtoile(this);
		statutController.outil.setText("Etoile");
	}
	
	public void setEpaisseur(int e) {
		this.epaisseur.set(e);
		dessinController.setEpaisseur();
	}
	
	public void setCouleur(Color couleur) {
		this.color.set(couleur);
		dessinController.setCouleur(couleur);
	}
	
	public void newTool() {
		if(actualTrace != null) {
			outil.initTool(precX.get(), precY.get());
		}
	}
	
	public void onKeyPressed(String keyPressed) {
		if(actualTrace == null) {
			actualTrace = new Trace(epaisseur.get(), color.get().toString(), 0, 0);
		}
		switch(keyPressed) {
			// Crayon ou étoile
			case "e":
				this.onEtoile();
				newTool();
				break;
			case "c":
				this.onCrayon();
				newTool();
				break;
				
			// Couleur
			case "&":
				this.setCouleur(Color.RED);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "é":
				this.setCouleur(Color.GREEN);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "\"":
				this.setCouleur(Color.BLUE);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "'":
				this.setCouleur(Color.CYAN);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "(":
				this.setCouleur(Color.MAGENTA);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "-":
				this.setCouleur(Color.YELLOW);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "è":
				this.setCouleur(Color.BLACK);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
			case "_":
				this.setCouleur(Color.WHITE);
				actualTrace = actualTrace.changeCouleur(color.get().toString());
                dessin.addFigure(actualTrace);
				break;
				
			// Épaisseur
			case "1":
				this.setEpaisseur(1);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "2":
				this.setEpaisseur(2);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "3":
				this.setEpaisseur(3);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "4":
				this.setEpaisseur(4);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "5":
				this.setEpaisseur(5);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "6":
				this.setEpaisseur(6);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "7":
				this.setEpaisseur(7);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "8":
				this.setEpaisseur(8);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
			case "9":
				this.setEpaisseur(9);
				actualTrace = actualTrace.changeEpaisseur(epaisseur.get());
                dessin.addFigure(actualTrace);
				break;
		}
	}
	
	public boolean sauvegarde() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Save Resource File");
		File selectedFile = fileChooser.showSaveDialog(null);
		if (selectedFile != null) {
			dessin.sauveSous(selectedFile.getAbsolutePath());
			dessin.setNomDuFichier(selectedFile.getName());
			return true;
		}
		return false;
	}
	
	public void charge() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Open Resource File");
		File selectedFile = fileChooser.showOpenDialog(null);
		if (selectedFile != null) {
			dessin.charge(selectedFile.getAbsolutePath());
			dessin.setNomDuFichier(selectedFile.getName());
		}
		redessine();
	}
	
	public void export() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Export Resource File");
		fileChooser.getExtensionFilters().addAll(
		         new ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif"));
		File selectedFile = fileChooser.showSaveDialog(null);
		if (selectedFile != null) {
			WritableImage image = dessinController.canvas.snapshot(new SnapshotParameters(), null);
			try {
                ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", selectedFile);
            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur d'exportation");
                alert.setHeaderText("Impossible d'exporter l'image");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
		}
	}
	
	public void titleModifier() {
		stage.titleProperty().bind(Bindings.when(
				dessin.estModifieProperty()).then(
						Bindings.concat('*',dessin.nomDuFichierProperty()))
				.otherwise(
						dessin.nomDuFichierProperty()));
	}
	
	public void onQuitte() {
		Dialogues.quitterSauvegarde(this);
	}
	
	//public void change
}
