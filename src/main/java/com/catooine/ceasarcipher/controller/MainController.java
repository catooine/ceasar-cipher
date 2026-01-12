package com.catooine.ceasarcipher.controller;


import com.catooine.ceasarcipher.service.NavigationService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.SplitPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;

import java.io.IOException;


public class MainController {

    private final NavigationService nvgsrvc =  new NavigationService();

    @FXML
    private StackPane contentArea;
    @FXML
    private SplitPane root;

    private Node currentPage;

    @FXML
    public void initialize() {
        disableDivider();
        setMenuImage();
    }

    private void disableDivider(){
        Platform.runLater(() -> {
            root.lookupAll(".split-pane-divider").forEach(div -> {
                div.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> e.consume());
                div.addEventFilter(MouseEvent.MOUSE_DRAGGED,  e -> e.consume());
            });
        });
    }

    private void setMenuImage(){
        ImageView image = new ImageView(new Image(getClass().getResourceAsStream("/images/icon.png")));
        contentArea.getChildren().setAll(image);
        image.fitWidthProperty().bind(contentArea.widthProperty());
        image.fitHeightProperty().bind(contentArea.heightProperty());
    }



    @FXML
    public void changeToCrypt() throws Exception {
        changePage("crypt-page.fxml", "cryptPage");
    }

    @FXML
    public void changeToAnalyse() throws IOException {
        changePage("analyse-page.fxml", "analysePage");
    }

    private void changePage(String fxmlFile, String pageId){
        try {
            if(nvgsrvc.shouldChangePage(currentPage, pageId)) {
                Node page = nvgsrvc.loadPage(fxmlFile);
                page.setId(pageId);
                contentArea.getChildren().setAll(page);
                currentPage = page;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
