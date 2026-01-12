package com.catooine.ceasarcipher.controller;

import com.catooine.ceasarcipher.dto.CipherRequest;
import com.catooine.ceasarcipher.exception.FileManagerException;
import com.catooine.ceasarcipher.exception.ServiceException;
import com.catooine.ceasarcipher.exception.UserInterfaceException;
import com.catooine.ceasarcipher.service.CipherService;
import com.catooine.ceasarcipher.validator.UserIntefaceInputValidator;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.Duration;

import java.io.File;


public class CryptPageController {

    private CipherService cipherService = new CipherService();
    private UserIntefaceInputValidator uiValidator = new UserIntefaceInputValidator();

    @FXML
    private Button fileChooseButton;
    private FileChooser fileChooser;
    private String filePath;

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
        setFileChooser();
        setOptions();
        arrangeOptionText();
    }

    private void setFileChooser(){
        fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt"));
    }

    private void setOptions() {
        comboBox.getItems().addAll(options);
        comboBox.setValue("Выберите тип шифровки");
    }

    private void arrangeOptionText() {
        Callback<ListView<String>, ListCell<String>> cellFactory = lv -> new ListCell<>(){
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setAlignment(Pos.CENTER);
            }
        };

        comboBox.setButtonCell(cellFactory.call(null));
        comboBox.setCellFactory(cellFactory);
    }

    public void fileChoose(ActionEvent e) {
        fileChooser.setTitle("Выберите текстовый файл для взлома");
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            filePath = file.getAbsolutePath();
            fileChooseButton.setText(file.getName());
        }
    }


    public void start(ActionEvent e) {
        try {
            uiValidator.validateBlankFile(filePath);
            uiValidator.validateBlankCombobox(comboBox.getValue(), "Выберите тип шифровки");
            uiValidator.validateKey(keyField.getText());
            uiValidator.validateBlankName(nameField.getText());

            CipherRequest request = new CipherRequest(filePath,
                    CipherRequest.CipherOperationType.getType(comboBox.getValue()),
                    keyField.getText(),
                    nameField.getText());

            cipherService.processCipher(request);

            startButton.setText("Готово!");
        } catch (UserInterfaceException | ServiceException | FileManagerException ex) {
            startButton.setText(ex.getMessage());
            throw ex;
        } finally {
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(_ -> startButton.setText("Начать работу"));
            pause.play();
        }
    }
}
