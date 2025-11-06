module com.example.finalss {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.finalss to javafx.fxml;
    exports com.example.finalss;
}
