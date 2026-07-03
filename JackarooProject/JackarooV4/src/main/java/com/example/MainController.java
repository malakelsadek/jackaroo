package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import com.example.AlertBox;

public class MainController {
    
    @FXML
    private TextField inputField;
    
    @FXML
    private Label outputLabel;
    
    @FXML
    private void handleButtonClick() {
        String input = inputField.getText();
        if (input.isEmpty()) {
            AlertBox.display("Input Required", "Please enter some text!");
            outputLabel.setText("");
        } else {
            outputLabel.setText("You entered: " + input);
        }
    }
} 