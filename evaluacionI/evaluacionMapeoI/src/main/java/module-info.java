module uacm.edu.mx.practica1mapeoor {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens uacm.edu.mx.practica1mapeoor to javafx.fxml;
    exports uacm.edu.mx.practica1mapeoor;
}