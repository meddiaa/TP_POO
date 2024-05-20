module com.example.tp {
    opens com.example.tp.Models to javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.tp to javafx.fxml;
    exports com.example.tp;
    exports com.example.tp.Controllers;
    opens com.example.tp.Controllers to javafx.fxml;
}
