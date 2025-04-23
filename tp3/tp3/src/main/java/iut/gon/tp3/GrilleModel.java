package iut.gon.tp3;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class GrilleModel {
	
	private SimpleStringProperty strTab[][] = new SimpleStringProperty[3][3];
	
	GrilleModel() {
		for(int l = 0; l < 3; l++) {
			for(int c = 0; c < 3; c++) {
				strTab[l][c] = new SimpleStringProperty(String.format("L%dC%d", l, c));
			}
		}
	}
	
	public SimpleStringProperty getCase(int lg, int col) {
		return strTab[lg][col];
	}
	
	public void setCase(int lg, int col, String string) {
		this.getCase(lg, col).set(string);
	}
}
