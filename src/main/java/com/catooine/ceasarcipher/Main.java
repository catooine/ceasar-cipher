package com.catooine.ceasarcipher;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Wizard Cat");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));

        stage.setMinWidth(416);
        stage.setMinHeight(239);

        Parent root = FXMLLoader.load(getClass().getResource("/com/catooine/ceasarcipher/main-controller.fxml"));
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}