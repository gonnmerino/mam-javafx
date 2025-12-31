package com.gonnmerino.mam;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/interfaceView.fxml"));
        Scene loginscene = new Scene(fxmlLoader.load(), 1200, 600);
        loginscene.getStylesheets().add(getClass().getResource("/application.css").toExternalForm());
        Image icon = new Image(getClass().getResourceAsStream("/icon.jpg"));
        stage.getIcons().add(icon);
        stage.setTitle("MAM - Medical Appointment Manager");
        stage.setScene(loginscene);
        stage.show();
    }
}


// 21.0.6 JAVAFX FXML VERSION 21.0.6