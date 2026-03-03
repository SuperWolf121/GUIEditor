module org.example.guieditor {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.scripting;

    opens org.example.guieditor to javafx.fxml;
    exports org.example.guieditor;
}