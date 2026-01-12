package com.catooine.ceasarcipher.controller;

import com.catooine.ceasarcipher.dto.AnalyserRequest;
import com.catooine.ceasarcipher.exception.FileManagerException;
import com.catooine.ceasarcipher.exception.ServiceException;
import com.catooine.ceasarcipher.exception.UserInterfaceException;
import com.catooine.ceasarcipher.service.AnalyseService;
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


public class AnalysePageController {

    private AnalyseService analyseService = new AnalyseService();
    private UserIntefaceInputValidator uiValidator = new UserIntefaceInputValidator();

    @FXML
    private Button fileChooseButton;
    private FileChooser fileChooser;
    private String filePath;

    @FXML
    private ComboBox<String> comboBox;
    private String[] options = {"Взлом силой", "Взлом анализом"};

    @FXML
    private Button exampleChooseButton;
    private String examplePath;

    @FXML
    private TextField nameField;

    @FXML
    private Button startButton;

    @FXML
    public void initialize() {
        setFileChooser();
        setOptions();
        arrangeOptionText();
        enableExample();
    }

    private void setFileChooser() {
        fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Текстовые файлы", "*.txt"));
    }

    private void setOptions() {
        comboBox.getItems().addAll(options);
        comboBox.setValue("Выберите тип взлома");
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

    private void enableExample(){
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
            uiValidator.validateBlankFile(filePath);
            uiValidator.validateBlankCombobox(comboBox.getValue(), "Выберите тип взлома");
            if("Взлом анализом".equals(comboBox.getValue())){
                uiValidator.validateBlankFile(examplePath);
            }
            uiValidator.validateBlankName(nameField.getText());

            AnalyserRequest request = new AnalyserRequest(filePath,
                    AnalyserRequest.AnalyserOperationType.getType(comboBox.getValue()),
                    examplePath,
                    nameField.getText());

            analyseService.processAnalyse(request);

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
