package fr.iutgon.tp6;

import fr.iutgon.tp6.modele.FabriqueProduits;
import fr.iutgon.tp6.modele.Ligne;
import fr.iutgon.tp6.modele.Produit;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableNumberValue;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.ChoiceBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.Callback;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

import java.net.URL;
import java.util.List;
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
	
	private NumberExpression sommeTotale = new SimpleFloatProperty(0);
	/**
   Called to initialize a controller after its root element has been completely processed.

   @param location  The location used to resolve relative paths for the root object, or
   {@code null} if the location is not known.
   @param resources The resources used to localize the root object, or {@code null} if
	 */
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		qte.setCellValueFactory(new PropertyValueFactory<>("qte"));
		qte.setCellFactory(cell -> new TextFieldTableCell<>(new IntegerStringConverter()));
		
		ObservableList<Produit> listeProduits = FXCollections.observableList(FabriqueProduits.getProduits());
		
		StringConverter<Produit> produitConverter = new StringConverter<Produit>() {
			@Override
			public String toString(Produit prod) {
				return prod.getNom();
			}
			
			@Override
			public Produit fromString(String nom) {
				List<Produit> listProd = new FabriqueProduits().getProduits();
				for(int i = 0; i < listProd.size(); i++) {
					if(listProd.get(i).getNom() == nom) {
						return listProd.get(i);
					}
				}
				return null;
			}
		};
		
		produit.setCellFactory(ChoiceBoxTableCell.forTableColumn(produitConverter, listeProduits));
		
		produit.setCellValueFactory(
			    new Callback<TableColumn.CellDataFeatures<Ligne, Produit>, ObservableValue<Produit>>() {
			        @Override
			        public ObservableValue<Produit> call(CellDataFeatures<Ligne, Produit> param) {
			            return param.getValue().produitProperty();
			        }
			    });
		
		prixUnitaire.setCellValueFactory(
			    new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
					@Override
			        public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
			        	return param.getValue().getProduit().prixProperty();
			        }
			    });
		
		totalHT.setCellValueFactory(
			    new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
			        @Override
			        public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
			            return param.getValue().totalHTProperty();
			        }
			    });
		
		totalTTC.setCellValueFactory(
			    new Callback<TableColumn.CellDataFeatures<Ligne, Number>, ObservableValue<Number>>() {
			        @Override
			        public ObservableValue<Number> call(CellDataFeatures<Ligne, Number> param) {
			            return param.getValue().totalTTCProperty();
			        }
			    });
		
		sommeFacture.textProperty().bind(Bindings.format("%.2f €", sommeTotale));
	}

	public void onAjouter(ActionEvent actionEvent) {
		Random rand = new Random();
		Ligne ligne = new Ligne(rand.nextInt(2)+1, new FabriqueProduits().getProduits().get(rand.nextInt(2)+1));

		table.getItems().add(ligne);
		
		sommeTotale = Bindings.add(sommeTotale, ligne.totalTTCProperty());
		
		sommeFacture.textProperty().bind(Bindings.format("%.2f €", sommeTotale));
	}
}
