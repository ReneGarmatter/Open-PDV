module com.renegarmatter.client {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.renegarmatter.client to javafx.fxml;
    exports com.renegarmatter.client;
}