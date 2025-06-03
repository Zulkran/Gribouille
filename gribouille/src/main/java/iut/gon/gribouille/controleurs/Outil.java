package iut.gon.gribouille.controleurs;

import javafx.scene.input.MouseEvent;

public abstract class Outil {
	
	protected Controller controller;
	
	public Outil(Controller controller) {
		this.controller = controller;
	}
	
	public abstract void onMousePress(MouseEvent evt);
	
	public abstract void onMouseDrag(MouseEvent evt);

	public abstract void initTool(double d, double e);

}
