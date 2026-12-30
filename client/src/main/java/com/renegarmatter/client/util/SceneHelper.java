package com.renegarmatter.client.util;

import com.renegarmatter.client.PDVApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public class SceneHelper {
    public static void changeScene(Scene scene, String fxml){
        FXMLLoader loader = new FXMLLoader(PDVApplication.class.getResource(fxml));
        try {
            Parent view = loader.load();
            scene.setRoot(view);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
