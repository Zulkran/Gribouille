package iut.gon.tp3;

public class GrilleModel {
	
	private String strTab[][] = new String[3][3];
	
	GrilleModel() {
		for(int l = 0; l < 3; l++) {
			for(int c = 0; c < 3; c++) {
				strTab[l][c] = String.format("L%dC%d", l, c);
			}
		}
	}
	
	public String getCase(int lg, int col) {
		return strTab[lg][col];
	}
	
	public void setCase(int lg, int col, String texte) {
		String cas = this.getCase(lg, col);
		cas = texte;
	}
}
