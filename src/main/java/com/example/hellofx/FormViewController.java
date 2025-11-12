package com.example.hellofx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormViewController implements Initializable {
    
    @FXML
    private ListView<String> itemList;
    
    @FXML
    private TextField firstNameField;
    
    @FXML
    private TextField lastNameField;
    
    @FXML
    private Button submitButton;
    
    private ObservableList<String> items;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialize the ListView with sample data
        items = FXCollections.observableArrayList(
            "Item 1",
            "Item 2", 
            "Item 3",
            "Sample Entry",
            "Another Item"
        );
        itemList.setItems(items);
        
        // Set up list selection listener to populate fields
        itemList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // For demo purposes, split the selected item into first/last name
                String[] parts = newValue.split(" ");
                if (parts.length >= 2) {
                    firstNameField.setText(parts[0]);
                    lastNameField.setText(parts[1]);
                } else {
                    firstNameField.setText(newValue);
                    lastNameField.setText("");
                }
            }
        });
    }
    
    @FXML
    protected void onSubmitClick() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        
        if (!firstName.isEmpty() && !lastName.isEmpty()) {
            // Add new entry to the list
            String newItem = firstName + " " + lastName;
            items.add(newItem);
            
            // Clear the fields
            firstNameField.clear();
            lastNameField.clear();
            
            // Select the newly added item
            itemList.getSelectionModel().select(newItem);
        }
    }
}