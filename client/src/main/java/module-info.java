module com.renegarmatter.client {
    requires javafx.controls;
    requires java.net.http;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind; requires tools.jackson.databind;

    opens com.renegarmatter.client.component.password to javafx.fxml;
    opens com.renegarmatter.client.component.workspace to javafx.fxml;

    opens com.renegarmatter.client to javafx.fxml, com.fasterxml.jackson.databind;
    exports com.renegarmatter.client;
    exports com.renegarmatter.client.controller;
    opens com.renegarmatter.client.controller to javafx.fxml, com.fasterxml.jackson.databind;
}