package com.renegarmatter.client;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PDVApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        String fxml;



        FXMLLoader fxmlLoader = new FXMLLoader(PDVApplication.class.getResource("CashierView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}
