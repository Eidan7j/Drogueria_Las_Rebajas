module co.edu.uniquindio.poo.drogueriarebajasjfx {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens edu.sena.drogueriarebajasjfx to javafx.fxml;
    exports edu.sena.drogueriarebajasjfx;

    exports edu.sena.drogueriarebajasjfx.model;
    opens edu.sena.drogueriarebajasjfx.model to javafx.fxml;

    exports edu.sena.drogueriarebajasjfx.viewController;
    opens edu.sena.drogueriarebajasjfx.viewController to javafx.fxml;

    opens edu.sena.drogueriarebajasjfx.controller to javafx.fxml;
    exports edu.sena.drogueriarebajasjfx.controller;
    exports edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;
    opens edu.sena.drogueriarebajasjfx.model.BaseDatosInterna to javafx.fxml;
}