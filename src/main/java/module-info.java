module cl.duoc.estacionamientocentral {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.estacionamientocentral to javafx.fxml;
    exports cl.duoc.estacionamientocentral;
}