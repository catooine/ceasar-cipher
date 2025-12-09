package com.catooine.ceasarcipher.controller;

import com.catooine.ceasarcipher.analyser.Analyser;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;


public class AnalysePageController {

    private Analyser analyser = new Analyser();

    @FXML
    private Button fileChooseButton;
    private FileChooser fileChooser = new FileChooser();

    {
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt"));
    }

    private String filePath = null;

    @FXML
    private ComboBox<String> comboBox;
    private String[] options = {"Взлом силой", "Взлом анализом"};

    @FXML
    private Button exampleChooseButton;
    private String examplePath = null;

    @FXML
    private TextField nameField;

    @FXML
    private Button startButton;

    @FXML
    public void initialize() {
        comboBox.getItems().addAll(options);
        comboBox.setValue("Выберите тип взлома");

        ListCell<String> list = new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setAlignment(Pos.CENTER);
            }
        };

        comboBox.setButtonCell(list);
        comboBox.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setAlignment(Pos.CENTER);
            }
        });

        comboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if ("Взлом анализом".equals(newVal)) {
                exampleChooseButton.setDisable(false);
            } else {
                examplePath = null;
                exampleChooseButton.setText("Выберите файл с примером");
                exampleChooseButton.setDisable(true);
            }
        });
    }


    public void fileChoose(ActionEvent e) {
        fileChooser.setTitle("Выберите текстовый файл для взлома");
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            filePath = file.getAbsolutePath();
            fileChooseButton.setText(file.getName());
        }
    }

    public void exampleChoose(ActionEvent e) {
        fileChooser.setTitle("Выберите текстовый файл с примером");
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            examplePath = file.getAbsolutePath();
            exampleChooseButton.setText(file.getName());
        }
    }

    public void start(ActionEvent e) {
        try {

            if ("Взлом силой".equals(comboBox.getValue())) {
                analyser.bruteForce(filePath, nameField.getText());
                startButton.setText("Готово!");
                return;
            }

            if ("Взлом анализом".equals(comboBox.getValue())) {
                analyser.statisticalAnalyse(filePath, examplePath, nameField.getText());
                startButton.setText("Готово!");
                return;
            }

            startButton.setText("Не выбран тип");

        } catch (RuntimeException ex) {
            startButton.setText(ex.getMessage());
        } finally {
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e2 -> startButton.setText("Начать работу"));
            pause.play();
        }
    }
}
