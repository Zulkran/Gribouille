package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Etoile;
import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil {

	public OutilEtoile(Controller controller) {
		super(controller);
	}

	@Override
	public void onMousePress(MouseEvent evt) {
		controller.prevX = evt.getX();
        controller.prevY = evt.getY();
        controller.actualTrace = new Etoile(1, "black", evt.getX(), evt.getY());
        controller.dessin.addFigure(controller.actualTrace);
        
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());	
        
        controller.redessine();
	}

	@Override
	public void onMouseDrag(MouseEvent evt) {
		double x = evt.getX();
        double y = evt.getY();
        controller.dessinController.canvas.getGraphicsContext2D().strokeLine(controller.prevX, controller.prevY, x, y);
        controller.actualTrace.addPoint(new Point(x, y));

        controller.prevX = x;
        controller.prevY = y;
        
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());	
        
        controller.redessine();
	}

}
