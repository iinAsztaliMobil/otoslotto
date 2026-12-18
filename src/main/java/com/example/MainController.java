package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    void onClickAboutBtn(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("about.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) grid.getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickSaveBtn(ActionEvent event) {
        List<Integer> selected = checkBoxes.stream()
                .filter(CheckBox::isSelected)
                .map(cb -> (int) cb.getUserData())
                .collect(Collectors.toList());

        if (selected.isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Nothing is selected.").showAndWait();
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save numbers");
        chooser.setInitialFileName("numbers.txt");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text files", "*.txt"));

        File file = chooser.showSaveDialog(grid.getScene().getWindow());
        if (file == null) return; // user cancelled

        String text = selected.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        try {
            Files.writeString(file.toPath(), text);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Could not save: " + e.getMessage()).showAndWait();
        }
    }
}
