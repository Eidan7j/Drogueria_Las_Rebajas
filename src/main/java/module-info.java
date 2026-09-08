module co.edu.uniquindio.poo.drogueriarebajasjfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // 👈 esta línea habilita el acceso a JDBC


    opens edu.sena.drogueriarebajasjfx to javafx.fxml;
    exports edu.sena.drogueriarebajasjfx;
    exports edu.sena.drogueriarebajasjfx.controller;
    opens edu.sena.drogueriarebajasjfx.controller to javafx.fxml;
    exports edu.sena.drogueriarebajasjfx.model;
    opens edu.sena.drogueriarebajasjfx.model to javafx.fxml;
    exports edu.sena.drogueriarebajasjfx.viewController;
    opens edu.sena.drogueriarebajasjfx.viewController to javafx.fxml;
}