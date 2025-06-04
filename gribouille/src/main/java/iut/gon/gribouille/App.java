package iut.gon.gribouille;

import java.io.IOException;

import iut.gon.gribouille.controleurs.Controller;
import iut.gon.gribouille.modele.*;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static Controller controller;

    @Override
    public void start(Stage stage) throws IOException {
    	Dessin dessin = new Dessin();
    	
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        
        controller.setStage(stage);
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
            boolean confirm =  Dialogues.quitterSauvegarde(controller);
            if(!confirm) {
            	event.consume();
            }
        });
        
        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
        	controller.onKeyPressed(event.getText());
        });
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