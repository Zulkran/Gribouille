package iut.gon.gribouille;

import java.io.IOException;

<<<<<<< HEAD
<<<<<<< HEAD
import iut.gon.gribouille.modele.*;
=======
>>>>>>> gribouille_tp2
=======
import iut.gon.gribouille.modele.*;
>>>>>>> gribouille_tp3
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
<<<<<<< HEAD
<<<<<<< HEAD
    private static Controller controller;

    @Override
    public void start(Stage stage) throws IOException {
    	Dessin dessin = new Dessin();
    	
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        
        controller.setDessin(dessin);
        
        stage.setTitle(dessin.getNomDuFichier());
=======
    private double prevX;
    private double prevY;
    Canvas dessin;
=======
    private static Controller controller;
>>>>>>> gribouille_tp3

    @Override
    public void start(Stage stage) throws IOException {
    	Dessin dessin = new Dessin();
    	
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
<<<<<<< HEAD
        dessin = (Canvas) scene.lookup("Canvas");
>>>>>>> gribouille_tp2
=======
        
        controller.setDessin(dessin);
        
        stage.setTitle(dessin.getNomDuFichier());
>>>>>>> gribouille_tp3
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
            boolean confirm =  Dialogues.confirmation();
            if(!confirm) {
            	event.consume();
            }
        });
<<<<<<< HEAD
<<<<<<< HEAD
=======
        
        dessin.addEventFilter(MouseEvent.MOUSE_PRESSED, new EventHandler<MouseEvent>() {
        	@Override
        	public void handle(MouseEvent event) {
        		prevX = event.getX();
        		prevY = event.getY();
        	}
        });
        
        dessin.addEventFilter(MouseEvent.MOUSE_DRAGGED, new EventHandler<MouseEvent>() {
        	@Override
        	public void handle(MouseEvent evt) {
        		double x = evt.getX();
                double y = evt.getY();
                dessin.getGraphicsContext2D().strokeLine(prevX, prevY, x, y);

                prevX = x;
                prevY = y;
        	}
        });
>>>>>>> gribouille_tp2
=======
>>>>>>> gribouille_tp3
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        Parent root = fxmlLoader.load();
        controller = fxmlLoader.getController();
        return root;
    }

    public static void main(String[] args) {
        launch();
    }

}