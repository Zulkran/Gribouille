module iut.gon.gribouille {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.base;
	requires javafx.graphics;
	requires java.desktop;
	requires javafx.base;

    opens iut.gon.gribouille to javafx.fxml;
    exports iut.gon.gribouille;
    opens iut.gon.gribouille.controleurs to javafx.fxml;
    exports iut.gon.gribouille.controleurs;
}
