module co.edu.uniquindio.poo.drogueriarebajasjfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.poo.drogueriarebajasjfx to javafx.fxml;
    exports co.edu.uniquindio.poo.drogueriarebajasjfx;
    exports co.edu.uniquindio.poo.drogueriarebajasjfx.controller;
    opens co.edu.uniquindio.poo.drogueriarebajasjfx.controller to javafx.fxml;
    exports co.edu.uniquindio.poo.drogueriarebajasjfx.model;
    opens co.edu.uniquindio.poo.drogueriarebajasjfx.model to javafx.fxml;
    exports co.edu.uniquindio.poo.drogueriarebajasjfx.viewController;
    opens co.edu.uniquindio.poo.drogueriarebajasjfx.viewController to javafx.fxml;
}