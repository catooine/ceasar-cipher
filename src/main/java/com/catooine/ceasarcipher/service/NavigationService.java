package com.catooine.ceasarcipher.service;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import java.io.IOException;

public class NavigationService {

    private static final String FXML_PATH = "/com/catooine/ceasarcipher/";

    public Node loadPage(String fxmlName) throws IOException {
        return FXMLLoader.load(getClass().getResource(FXML_PATH + fxmlName));
    }

    public boolean shouldChangePage(Node currentPage, String exceptedPageId){
        return currentPage == null || !exceptedPageId.equals(currentPage.getId());
    }
}
