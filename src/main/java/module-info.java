module com.catooine.ceasarcipher {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.catooine.ceasarcipher to javafx.fxml;
    opens com.catooine.ceasarcipher.controller to javafx.fxml;

    exports com.catooine.ceasarcipher;
    exports com.catooine.ceasarcipher.controller;
}