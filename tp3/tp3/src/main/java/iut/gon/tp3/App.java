package iut.gon.tp3;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private GrilleModel model;
    private static GrilleController control;

    @Override
    public void start(Stage stage) throws IOException {
    	model = new GrilleModel();
        control = new GrilleController(model);
        scene = new Scene(loadFXML("main"), 640, 480);
        stage.setScene(scene);
        stage.show();
        
        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
        	switch (event.getText()) {
        	case "1" : model.setCase(2,0, "Touche"); break;// en bas à gauche
        	case "2" : model.setCase(2,1, "Touche"); break;// en bas au milieu
        	case "3" : model.setCase(2,2, "Touche"); break;// en bas à droite
        	case "4" : model.setCase(1,0, "Touche"); break;// au milieu à gauche
        	case "5" : model.setCase(1,1, "Touche"); break;// au milieu au milieu
        	case "6" : model.setCase(1,2, "Touche"); break;// au milieu à droite
        	case "7" : model.setCase(0,0, "Touche"); break;// en haut à gauche
        	case "8" : model.setCase(0,1, "Touche"); break;// en haut au milieu
        	case "9" : model.setCase(0,2, "Touche"); break;// en haut à droite
        	}
        });
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        fxmlLoader.setController(control);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}