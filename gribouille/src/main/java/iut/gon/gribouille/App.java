package iut.gon.gribouille;

import java.io.IOException;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private double prevX;
    private double prevY;
    Canvas dessin;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("CadreGribouille"), 640, 480);
        dessin = (Canvas) scene.lookup("Canvas");
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
            boolean confirm =  Dialogues.confirmation();
            if(!confirm) {
            	event.consume();
            }
        });
        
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
        
        Pane pane = (Pane) dessin.getParent();
        
        pane.addEventFilter(MouseEvent.MOUSE_PRESSED, new EventHandler<MouseEvent>() {
        	@Override
        	public void handle(MouseEvent evt) {
        		if(evt.getButton() == MouseButton.SECONDARY) {
                    Circle c = new Circle(evt.getX(), evt.getY(), 5, Color.BLACK);
                    
                    c.setMouseTransparent(true);

                    pane.getChildren().add(c);

                    evt.consume();
                    
                    double x = evt.getX();
                    double y = evt.getY();
                    prevX = x;
                    prevY = y;
        		}
        	}
        });
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}