package com.example.finalss;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Load login screen first
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/finalss/login.fxml"));
        Scene loginScene = new Scene(fxmlLoader.load(), 1280, 720);
        loginScene.getStylesheets().add(getClass().getResource("/com/example/finalss/style.css").toExternalForm());

        stage.setTitle("Grade Management System | Login");
        stage.setScene(loginScene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
