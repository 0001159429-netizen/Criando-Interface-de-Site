module com.example.criacaointerface {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.criacaointerface to javafx.fxml;
    exports com.example.criacaointerface;
    exports com.example.criacaointerface.controller;
    opens com.example.criacaointerface.controller to javafx.fxml;
}