package co.edu.uniquindio.poo.drogueriarebajasjfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Cargamos la vista de ventas que creamos anteriormente
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/VentasView.fxml"));
        Parent root = loader.load();
        
        Scene scene = new Scene(root);
        stage.setTitle("Droguería Las Rebajas - Sistema POS");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}