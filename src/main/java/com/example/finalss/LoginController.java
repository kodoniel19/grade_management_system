package com.example.finalss;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private CheckBox rememberCheck;

    @FXML
    private Button loginButton;

    @FXML
    private void initialize() {
        loginButton.setOnAction(e -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Please fill in both fields.");
        } else {
            // Replace with your real authentication logic
            loadDashboard();
        }
    }

    private void loadDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/finalss/dashboard.fxml"));
            Scene dashboardScene = new Scene(loader.load(), 1280, 720);
            dashboardScene.getStylesheets().add(getClass().getResource("/com/example/finalss/style.css").toExternalForm());

            // Get current stage
            Stage currentStage = (Stage) loginButton.getScene().getWindow();
            currentStage.setScene(dashboardScene);
            currentStage.setTitle("Grade Management System | Dashboard");
            currentStage.setResizable(true);  // Dashboard can be resizable
            currentStage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Failed to load dashboard.");
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
