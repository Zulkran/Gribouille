module iut.gon.gribouille {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.base;

    opens iut.gon.gribouille to javafx.fxml;
    exports iut.gon.gribouille;
}
