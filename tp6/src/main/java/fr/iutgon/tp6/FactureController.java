package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberExpression;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class FactureController implements Initializable {
	public TableView<Ligne> table;
	public TableColumn<Ligne, Integer> qte;
	public TableColumn<Ligne, Produit> produit;
	public TableColumn<Ligne, Number> prixUnitaire;
	public TableColumn<Ligne, Number> totalHT;
	public TableColumn<Ligne, Number> totalTTC;
	public TextField sommeFacture;

	/**
   Called to initialize a controller after its root element has been completely processed.

   @param location  The location used to resolve relative paths for the root object, or
   {@code null} if the location is not known.
   @param resources The resources used to localize the root object, or {@code null} if
	 */
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		qte.setCellValueFactory(cellData -> cellData.getValue().qteProperty().asObject());

		produit.setCellValueFactory(cellData ->
		Bindings.select(cellData.getValue().produitProperty(), "nom")
				);

		prixUnitaire.setCellValueFactory(cellData ->
		Bindings.selectFloat(cellData.getValue().produitProperty(), "prix")
				);

		totalHT.setCellValueFactory(cellData -> cellData.getValue().totalHTProperty());

		totalTTC.setCellValueFactory(cellData -> cellData.getValue().totalTTCProperty());

		sommeFacture.textProperty().bind(
				Bindings.createStringBinding(() ->
				String.format("%.2f €",
						table.getItems().stream()
						.mapToDouble(l -> l.getTotalTTC().doubleValue())
						.sum()
						),
				table.getItems()
						)
				);
	}

	public void onAjouter(ActionEvent actionEvent) {
		Random rand = new Random();
		Ligne ligne = new Ligne(rand.nextInt(2)+1, new FabriqueProduits().getProduits().get(rand.nextInt(2)+1));

		table.getItems().add(ligne);
	}
}
