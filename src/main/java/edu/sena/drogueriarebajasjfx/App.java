package edu.sena.drogueriarebajasjfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import edu.sena.drogueriarebajasjfx.controller.LoginViewController;

public class App extends Application {

        // Cargamos la vista de ventas que creamos anteriormente
        @Override
        public void start (Stage stage) throws IOException {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("view/LoginView.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setTitle("Droguería Las Rebajas - Inicio de Sesión");
            stage.setScene(scene);
            stage.show();
        }


        public static void main (String[]args){
            launch();
        }
    }
