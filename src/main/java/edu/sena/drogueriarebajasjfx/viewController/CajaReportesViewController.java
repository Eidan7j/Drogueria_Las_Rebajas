package edu.sena.drogueriarebajasjfx.viewController;

import edu.sena.drogueriarebajasjfx.controller.DrogueriaController;
import edu.sena.drogueriarebajasjfx.model.Caja;
import edu.sena.drogueriarebajasjfx.model.Devolucion;
import edu.sena.drogueriarebajasjfx.model.Venta;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CajaReportesViewController {
    private DrogueriaController mfc = DrogueriaController.getInstance();

    @FXML private TextField txtBaseCaja;
    @FXML private TableView<Caja> tblHistorialCaja;
    @FXML private TableColumn<Caja, String> colBase, colApertura, colCierre;
    @FXML private TableView<Venta> tblVentas;
    @FXML private TableColumn<Venta, Double> colVentaNum, colVentaValor;
    @FXML private TableColumn<Venta, String> colVentaFecha;
    @FXML private TableView<Devolucion> tblDevoluciones;
    @FXML private TableColumn<Devolucion, String> colDevFecha, colDevMotivo;

    @FXML
    public void initialize() {
        colBase.setCellValueFactory(new PropertyValueFactory<>("baseEfectivo"));
        colApertura.setCellValueFactory(new PropertyValueFactory<>("horaApertura"));
        colCierre.setCellValueFactory(new PropertyValueFactory<>("horaCierre"));

        colVentaNum.setCellValueFactory(new PropertyValueFactory<>("numDeVenta"));
        colVentaValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        colVentaFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        colDevFecha.setCellValueFactory(new PropertyValueFactory<>("fechaDevolucion"));
        colDevMotivo.setCellValueFactory(new PropertyValueFactory<>("motivoDevolucion"));

        actualizarDatos();
    }

    private void actualizarDatos() {
        tblHistorialCaja.setItems(FXCollections.observableArrayList(mfc.obtenerHistorialCaja()));
        tblVentas.setItems(FXCollections.observableArrayList(mfc.obtenerVentas()));
        tblDevoluciones.setItems(FXCollections.observableArrayList(mfc.obtenerDevoluciones()));
    }

    @FXML
    void onAbrirCaja() {
        if (txtBaseCaja.getText().isEmpty()) return;
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        mfc.abrirCaja(new Caja(txtBaseCaja.getText(), fecha, "Pendiente"));
        actualizarDatos();
        txtBaseCaja.clear();
    }

    @FXML
    void onCerrarCaja() {
        Caja seleccion = tblHistorialCaja.getSelectionModel().getSelectedItem();
        if (seleccion != null && seleccion.getHoraCierre().equals("Pendiente")) {
            seleccion.setHoraCierre(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            actualizarDatos();
        }
    }

    @FXML
    void onRegistrarDevolucion() {
        Venta ventaSeleccionada = tblVentas.getSelectionModel().getSelectedItem();
        if (ventaSeleccionada == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Selección requerida");
            alerta.setHeaderText(null);
            alerta.setContentText("Por favor, seleccione primero una venta de la tabla 'Historial de Ventas'.");
            alerta.showAndWait();
            return;
        }

        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("Registrar Devolución");
        dialogo.setHeaderText("Devolución para la Venta #" + (int) ventaSeleccionada.getNumDeVenta());
        dialogo.setContentText("Ingrese el motivo de la devolución:");

        dialogo.showAndWait().ifPresent(motivo -> {
            if (!motivo.trim().isEmpty()) {
                mfc.registrarDevolucion(ventaSeleccionada, motivo.trim());
                actualizarDatos();
            }
        });
    }

    @FXML
    void onGenerarReporteVencimiento() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Notificación de Vencimientos");
        alert.setHeaderText(null);
        alert.setContentText(mfc.obtenerNotificaciones());
        alert.showAndWait();
    }

    @FXML void onOpenVentas() throws IOException { cambiarEscena("/edu/sena/drogueriarebajasjfx/view/VentasView.fxml"); }
    @FXML void onOpenInventario() throws IOException { cambiarEscena("/edu/sena/drogueriarebajasjfx/view/InventarioView.fxml"); }
    @FXML void onOpenUsuarios() throws IOException { cambiarEscena("/edu/sena/drogueriarebajasjfx/view/UsuariosView.fxml"); }

    private void cambiarEscena(String fxml) throws IOException {
        Parent root = new FXMLLoader(getClass().getResource(fxml)).load();
        tblVentas.getScene().setRoot(root);
    }
}