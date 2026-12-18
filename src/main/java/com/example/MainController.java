package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML
    private GridPane grid;

    private final List<CheckBox> checkBoxes = new ArrayList<>();

    @FXML
    public void initialize() {
        int columns = 10;

        for (int i = 0; i < 90; i++) {
            CheckBox cb = new CheckBox("Item " + (i + 1));
            checkBoxes.add(cb);
            grid.add(cb, i % columns, i / columns);
        }
    }
}
