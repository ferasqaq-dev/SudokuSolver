module com.example.backtracking {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.backtracking to javafx.fxml;
    exports com.example.backtracking;
}