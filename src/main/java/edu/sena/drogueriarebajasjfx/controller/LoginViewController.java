package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.controller.DrogueriaController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginViewController {

    private DrogueriaController mfc = DrogueriaController.getInstance();

    @FXML private TextField txtCarnet;
    @FXML private PasswordField txtContrasenia;
    @FXML private Label lblMensaje;

    @FXML
    void onIngresar(ActionEvent event) {
        String carnet = txtCarnet.getText().trim();
        String contrasenia = txtContrasenia.getText();

        if (carnet.isEmpty() || contrasenia.isEmpty()) {
            lblMensaje.setText("Por favor, ingrese su carnet y contraseña.");
            return;
        }

        String resultado = mfc.iniciarSesionAdmin(carnet, contrasenia);

        if (resultado.startsWith("Inicio de sesión exitoso")) {
            abrirSistemaPrincipal();
        } else {
            lblMensaje.setText(resultado);
        }
    }

    private void abrirSistemaPrincipal() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/sena/drogueriarebajasjfx/view/VentasView.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) txtCarnet.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Droguería Las Rebajas - Sistema POS");
            stage.centerOnScreen();
        } catch (IOException e) {
            lblMensaje.setText("Error al cargar la ventana principal.");
            e.printStackTrace();
        }
    }
}