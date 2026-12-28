module bg.tu_varna.sit.realestateagency {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens bg.tu_varna.sit.realestateagency to javafx.fxml;
    exports bg.tu_varna.sit.realestateagency;
}