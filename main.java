package com.example.demo1.LAB.Assignment1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent p = FXMLLoader.load(getClass().getResource("/jobApp.fxml"));
        Scene s = new Scene(p);
        stage.setScene(s);
        stage.setTitle("Job Application System");
        stage.show();
    }
}

