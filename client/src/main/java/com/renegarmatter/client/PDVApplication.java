package com.renegarmatter.client;

import com.google.inject.Guice;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PDVApplication extends Application {
    private final Injector injector = Guice.createInjector();

    @Override
    public void start(Stage stage) throws IOException {
        String fxml;

        FXMLLoader fxmlLoader = new FXMLLoader(PDVApplication.class.getResource("CashierView.fxml"));
        fxmlLoader.setControllerFactory(injector::getInstance);

        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}
