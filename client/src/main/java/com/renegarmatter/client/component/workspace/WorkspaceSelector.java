package com.renegarmatter.client.component.workspace;

import com.renegarmatter.client.PDVApplication;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

import java.io.IOException;
import java.io.UncheckedIOException;

import static com.renegarmatter.client.util.SceneHelper.changeScene;

public class WorkspaceSelector extends HBox {

    @FXML
    Button cashierViewButton;
    @FXML Button productsViewButton;
    @FXML Button reportsViewButton;
    @FXML Button usersViewButton;

    @FXML
    private void initialize(){
        productsViewButton.setOnAction(e -> changeScene(getScene(), "ProductsView.fxml"));
        cashierViewButton.setOnAction(e -> changeScene(getScene(),"CashierView.fxml"));
        reportsViewButton.setOnAction(e -> changeScene(getScene(),"ReportsView.fxml"));
        usersViewButton.setOnAction(e -> changeScene(getScene(),"UsersView.fxml"));
    }



    public WorkspaceSelector() {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("WorkspaceSelector.fxml"));
        loader.setRoot(this);        // o <fx:root> passa a ser este objeto
        loader.setController(this);  // permite usar @FXML nesta classe
        try {
            loader.load();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
