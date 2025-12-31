module com.gonnmerino.mam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;

    opens com.gonnmerino.mam.controller to javafx.fxml;
    opens com.gonnmerino.mam to javafx.fxml;
    opens com.gonnmerino.mam.model to javafx.base;

    exports com.gonnmerino.mam.controller;
    exports com.gonnmerino.mam;
}