module com.example.criacaointerface {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.criacaointerface to javafx.fxml;
    exports com.example.criacaointerface;
}