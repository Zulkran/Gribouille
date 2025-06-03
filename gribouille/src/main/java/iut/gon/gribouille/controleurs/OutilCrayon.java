package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Point;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil {

	public OutilCrayon(Controller controller) {
		super(controller);
	}

	@Override
	public void onMousePress(MouseEvent evt) {
		controller.prevX = evt.getX();
        controller.prevY = evt.getY();
        controller.actualTrace = new Trace(controller.epaisseur.get(), controller.color.get().toString(), evt.getX(), evt.getY());
        controller.dessin.addFigure(controller.actualTrace);
        
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());
        
	}

	@Override
	public void onMouseDrag(MouseEvent evt) {
		double x = evt.getX();
        double y = evt.getY();
        controller.dessinController.trace(x, y);
        controller.actualTrace.addPoint(new Point(x, y));

        controller.prevX = x;
        controller.prevY = y;
        
        controller.precX.set(evt.getX());
        controller.precY.set(evt.getY());	
        
	}

	@Override
	public void initTool(double d, double e) {
		controller.actualTrace = new Trace(controller.epaisseur.get(), controller.color.get().toString(), d, e);
        controller.dessin.addFigure(controller.actualTrace);
	}

}
