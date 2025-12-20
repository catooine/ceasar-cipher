package com.catooine.ceasarcipher.controller;

import com.catooine.ceasarcipher.cipher.CaesarCipher;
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


public class CryptPageController {

    private CaesarCipher cipher = new CaesarCipher();

    @FXML
    private Button fileChooseButton;
    private FileChooser fileChooser = new FileChooser();

    {
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt"));
    }

    private String filePath = null;

    @FXML
    private ComboBox<String> comboBox;
    private String[] options = {"Шифровка", "Расшифровка"};

    @FXML
    private TextField keyField;

    @FXML
    private TextField nameField;

    @FXML
    private Button startButton;

    @FXML
    public void initialize() {
        comboBox.getItems().addAll(options);
        comboBox.setValue("Выберите тип шифровки");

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
    }

    public void fileChoose(ActionEvent e) {
        fileChooser.setTitle("Выберите текстовый файл для взлома");
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            filePath = file.getAbsolutePath();
            fileChooseButton.setText(file.getName());
        }
    }

    public void start(ActionEvent e1) {
        try {

            if ("Шифровка".equals(comboBox.getValue())) {
                cipher.encrypt(filePath, nameField.getText(), keyField.getText());
                startButton.setText("Готово!");
                return;
            }

            if ("Расшифровка".equals(comboBox.getValue())) {
                cipher.decrypt(filePath, nameField.getText(), keyField.getText());
                startButton.setText("Готово!");
                return;
            }

            startButton.setText("Не выбран тип");

        } catch (RuntimeException ex) {
            startButton.setText(ex.getMessage());
            throw ex;
        } finally {
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e2 -> startButton.setText("Начать работу"));
            pause.play();
        }
    }
}
