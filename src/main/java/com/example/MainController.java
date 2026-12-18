package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML
    private GridPane grid;

    @FXML 
    private TextField counterField;

    private final List<CheckBox> checkBoxes = new ArrayList<>();

    @FXML
    public void initialize() {
        int columns = 9;

        for (int i = 0; i < 90; i++) {
            CheckBox cb = new CheckBox(String.valueOf(i + 1));
            checkBoxes.add(cb);
            cb.setUserData(i+1);
            grid.add(cb, i % columns, i / columns);

            cb.selectedProperty().addListener((obs, oldVal, newVal) -> updateCounter());
        }
    }

    private void updateCounter() {
        long count = checkBoxes.stream().filter(CheckBox::isSelected).count();
        counterField.setText(String.valueOf(count));
    }

    @FXML
    void onClickAboutBtn(ActionEvent event) {

    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickSaveBtn(ActionEvent event) {
        
    }
}
