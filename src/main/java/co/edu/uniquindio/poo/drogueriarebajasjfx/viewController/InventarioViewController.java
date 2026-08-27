package co.edu.uniquindio.poo.drogueriarebajasjfx.viewController;

import co.edu.uniquindio.poo.drogueriarebajasjfx.controller.DrogueriaController;
import co.edu.uniquindio.poo.drogueriarebajasjfx.model.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.time.LocalDateTime;

public class InventarioViewController {

    private DrogueriaController mfc = DrogueriaController.getInstance();
    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML private TextField txtSerie, txtNombre, txtPrecio;
    @FXML private DatePicker dpVencimiento;
    @FXML private TableView<Producto> tblInventario;
    @FXML private TableColumn<Producto, String> colSerie, colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, LocalDateTime> colVencimiento;

    @FXML
    public void initialize() {
        colSerie.setCellValueFactory(new PropertyValueFactory<>("numSerie"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colVencimiento.setCellValueFactory(new PropertyValueFactory<>("fechaVencimiento"));
        
        actualizarTabla();

        // Selección de tabla a campos
        tblInventario.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtSerie.setText(newSelection.getNumSerie());
                txtNombre.setText(newSelection.getNombreProducto());
                txtPrecio.setText(String.valueOf(newSelection.getPrecio()));
                dpVencimiento.setValue(newSelection.getFechaVencimiento().toLocalDate());
            }
        });
    }

    private void actualizarTabla() {
        listaProductos.setAll(mfc.getDrogueria().getListInventarioStock());
        tblInventario.setItems(listaProductos);
    }

    @FXML
    void onCrearProducto() {
        try {
            Producto p = new Producto(txtSerie.getText(), txtNombre.getText(), 
                        Double.parseDouble(txtPrecio.getText()), dpVencimiento.getValue().atStartOfDay());
            mfc.crearProducto(p);
            actualizarTabla();
            onLimpiarCampos();
        } catch (Exception e) {
            mostrarAlerta("Error", "Verifique los datos ingresados.");
        }
    }

    @FXML
    void onActualizarProducto() {
        try {
            Producto p = new Producto(txtSerie.getText(), txtNombre.getText(), 
                        Double.parseDouble(txtPrecio.getText()), dpVencimiento.getValue().atStartOfDay());
            if (mfc.actualizarProducto(txtSerie.getText(), p)) {
                actualizarTabla();
                mostrarAlerta("Éxito", "Producto actualizado.");
            }
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo actualizar.");
        }
    }

    @FXML
    void onEliminarProducto() {
        String serie = txtSerie.getText();
        if (mfc.eliminarProducto(serie)) {
            actualizarTabla();
            onLimpiarCampos();
            mostrarAlerta("Eliminado", "Producto removido del stock.");
        } else {
            mostrarAlerta("Error", "No se encontró el producto.");
        }
    }

    @FXML
    void onLimpiarCampos() {
        txtSerie.clear();
        txtNombre.clear();
        txtPrecio.clear();
        dpVencimiento.setValue(null);
    }

    @FXML
    void onOpenVentas() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/VentasView.fxml"));
        Parent root = loader.load();
        txtSerie.getScene().setRoot(root);
    }

    @FXML
    void onOpenUsuarios() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/UsuariosView.fxml"));
        Parent root = loader.load();
        txtSerie.getScene().setRoot(root);
    }

    @FXML
    void onOpenCajaReportes() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/CajaReportesView.fxml"));
        Parent root = loader.load();
        txtSerie.getScene().setRoot(root);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}