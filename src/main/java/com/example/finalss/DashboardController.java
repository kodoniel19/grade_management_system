package com.example.finalss;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private Button logoutButton;

    @FXML
    public void initialize() {
        logoutButton.setOnAction(event -> {
            try {
                Main main = new Main();
                main.start(new Stage()); // reopen login window
                ((Stage) logoutButton.getScene().getWindow()).close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
