module com.example.project2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;


    opens com.example.project2 to javafx.fxml;
    exports com.example.project2;
    exports com.example.project2.models;
    opens com.example.project2.models to javafx.fxml;
    exports com.example.project2.threads;
    opens com.example.project2.threads to javafx.fxml;
}