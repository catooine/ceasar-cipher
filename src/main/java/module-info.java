module com.catooine.ceasarcipher {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.catooine.ceasarcipher.controller to javafx.fxml;
    exports com.catooine.ceasarcipher.controller;
}