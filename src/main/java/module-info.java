module joptionpane.modalnomodal {
    requires javafx.controls;
    requires javafx.fxml;

    opens joptionpane.modalnomodal to javafx.fxml;
    exports joptionpane.modalnomodal;
}
