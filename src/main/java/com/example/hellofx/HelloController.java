package com.example.hellofx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Scene;
import java.io.IOException;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick(ActionEvent event) {
        // Replace the current scene root with the form view
        try {
            // Try multiple resource loading approaches
            FXMLLoader loader = new FXMLLoader();
            
            // First try: relative to this class
            java.net.URL fxmlUrl = getClass().getResource("form-view.fxml");
            if (fxmlUrl == null) {
                // Second try: absolute path from classpath root
                fxmlUrl = getClass().getResource("/com/example/hellofx/form-view.fxml");
            }
            
            if (fxmlUrl == null) {
                throw new IOException("Could not find form-view.fxml resource");
            }
            
            loader.setLocation(fxmlUrl);
            Parent formRoot = loader.load();
            
            // Get the FormViewController instance from the loader
            FormViewController formController = loader.getController();
            
            // Get scene from any node in the event
            Scene scene = ((Node) event.getSource()).getScene();
            scene.setRoot(formRoot);
            
            // Optional: You can now interact with the FormViewController if needed
            // For example: formController.someMethod();
            
        } catch (IOException e) {
            // Fallback: show a message in the original view if loading fails
            if (welcomeText != null) {
                welcomeText.setText("Failed to load form: " + e.getMessage());
            }
            e.printStackTrace();
        }
    }
}
