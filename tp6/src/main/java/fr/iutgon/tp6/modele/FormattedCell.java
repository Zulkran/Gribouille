package fr.iutgon.tp6.modele;

import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

import java.text.DecimalFormat;

public class FormattedCell extends TableCell<Ligne, Number> {

    private PseudoClass NEGATIF = PseudoClass.getPseudoClass("negatif");

    public FormattedCell() {
        setAlignment(Pos.CENTER_RIGHT);
    }

    @Override
    protected void updateItem(Number value, boolean empty) {
        super.updateItem(value, empty);

        if (empty || value == null) {
            setText(null);
            setGraphic(null);
            pseudoClassStateChanged(NEGATIF, false);
        } else {
            setText(String.format("%.2f €", value.doubleValue()));

            boolean isNegative = value.doubleValue() < 0;
            pseudoClassStateChanged(NEGATIF, isNegative);
        }
    }
}
