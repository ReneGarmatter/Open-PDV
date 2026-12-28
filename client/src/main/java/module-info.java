module com.renegarmatter.client {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.renegarmatter.client to javafx.fxml;
    exports com.renegarmatter.client;
    exports com.renegarmatter.client.controller;
    opens com.renegarmatter.client.controller to javafx.fxml;
}