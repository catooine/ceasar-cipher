package com.catooine.ceasarcipher.controller;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainController extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Wizard Cat");
        Image icon = new Image(getClass().getResourceAsStream("/images/icon.png"));
        stage.getIcons().add(icon);

        stage.setMinWidth(416);
        stage.setMinHeight(239);
        stage.setResizable(true);

        Parent root = FXMLLoader.load(getClass().getResource("/com/catooine/ceasarcipher/main-controller.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void launch(String[] args){
        Application.launch(args);
    }

    @FXML
    private StackPane contentArea;
    @FXML
    private SplitPane root;

    private Node currentPage;

    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            root.lookupAll(".split-pane-divider").forEach(div -> {
                div.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> e.consume());
                div.addEventFilter(MouseEvent.MOUSE_DRAGGED,  e -> e.consume());
            });
        });

        ImageView image = new ImageView(new Image(getClass().getResourceAsStream("/images/icon.png")));
        contentArea.getChildren().setAll(image);
        image.fitWidthProperty().bind(contentArea.widthProperty());
        image.fitHeightProperty().bind(contentArea.heightProperty());
    }

    @FXML
    public void changeToCrypt() throws Exception {
        if (currentPage == null || !"cryptPage".equals(currentPage.getId())) {
            Node cryptPage = FXMLLoader.load(getClass().getResource("/com/catooine/ceasarcipher/crypt-page.fxml"));
            cryptPage.setId("cryptPage");
            contentArea.getChildren().setAll(cryptPage);
            currentPage = cryptPage;
        }
    }

    @FXML
    public void changeToAnalyse() throws Exception {
        if (currentPage == null || !"analysePage".equals(currentPage.getId())) {
            Node analysePage = FXMLLoader.load(getClass().getResource("/com/catooine/ceasarcipher/analyse-page.fxml"));
            analysePage.setId("analysePage");
            contentArea.getChildren().setAll(analysePage);
            currentPage = analysePage;
        }
    }
}
