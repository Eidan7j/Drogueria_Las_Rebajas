package edu.sena.drogueriarebajasjfx.viewController;

import edu.sena.drogueriarebajasjfx.controller.DrogueriaController;
import co.edu.uniquindio.poo.drogueriarebajasjfx.model.*;
import edu.sena.drogueriarebajasjfx.model.Administrativo;
import edu.sena.drogueriarebajasjfx.model.Cliente;
import edu.sena.drogueriarebajasjfx.model.Persona;
import edu.sena.drogueriarebajasjfx.model.Vendedor;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import java.io.IOException;

public class UsuariosViewController {

    private DrogueriaController mfc = DrogueriaController.getInstance();
    private ObservableList<Persona> listaPersonas = FXCollections.observableArrayList();

    @FXML private ComboBox<String> cmbTipoUsuario;
    @FXML private TextField txtCedula, txtNombre, txtDireccion, txtExtra, txtSalario;
    @FXML private Label lblExtra;
    @FXML private VBox paneSalario;
    
    @FXML private TableView<Persona> tblUsuarios;
    @FXML private TableColumn<Persona, String> colCedula, colNombre, colTipo, colDireccion;

    @FXML
    public void initialize() {
        colCedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombrePersona"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("dirreccion"));
        colTipo.setCellValueFactory(cellData -> {
            String tipo = cellData.getValue().getClass().getSimpleName();
            return new SimpleStringProperty(tipo);
        });

        paneSalario.setVisible(false);
        actualizarTabla();

        // Selección de tabla a campos (Para poder actualizar o eliminar fácilmente)
        tblUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtCedula.setText(newSelection.getCedula());
                txtNombre.setText(newSelection.getNombrePersona());
                txtDireccion.setText(newSelection.getDirreccion());
                
                if (newSelection instanceof Cliente) {
                    cmbTipoUsuario.setValue("CLIENTE");
                    txtExtra.setText(((Cliente) newSelection).getTargetaCliente());
                } else if (newSelection instanceof Vendedor) {
                    cmbTipoUsuario.setValue("VENDEDOR");
                    txtExtra.setText(((Vendedor) newSelection).getCarnetVend());
                    txtSalario.setText(String.valueOf(((Vendedor) newSelection).getSalarioBase()));
                } else if (newSelection instanceof Administrativo) {
                    cmbTipoUsuario.setValue("ADMINISTRATIVO");
                    txtExtra.setText(((Administrativo) newSelection).getCarnetAdmin());
                    txtSalario.setText(String.valueOf(((Administrativo) newSelection).getSalarioBase()));
                }
                onTipoUsuarioChange(); // Ajustar visibilidad de campos
            }
        });
    }

    @FXML
    void onTipoUsuarioChange() {
        String tipo = cmbTipoUsuario.getValue();
        if (tipo == null) return;

        if (tipo.equals("CLIENTE")) {
            lblExtra.setText("Tarjeta Cliente:");
            paneSalario.setVisible(false);
        } else {
            lblExtra.setText(tipo.equals("VENDEDOR") ? "Carnet Vendedor:" : "Carnet Admin:");
            paneSalario.setVisible(true);
        }
    }

    @FXML
    void onCrearUsuario() {
        String tipo = cmbTipoUsuario.getValue();
        try {
            if (tipo.equals("CLIENTE")) {
                Cliente c = new Cliente(txtCedula.getText(), txtDireccion.getText(), txtNombre.getText(), txtExtra.getText());
                mfc.crearCliente(c);
            } else if (tipo.equals("VENDEDOR")) {
                Vendedor v = new Vendedor(txtCedula.getText(), txtDireccion.getText(), txtNombre.getText(), 
                                         Double.parseDouble(txtSalario.getText()), txtExtra.getText());
                mfc.crearVendedor(v);
            } else if (tipo.equals("ADMINISTRATIVO")) {
                Administrativo a = new Administrativo(txtCedula.getText(), txtDireccion.getText(), txtNombre.getText(), 
                                                     Double.parseDouble(txtSalario.getText()), txtExtra.getText());
                mfc.crearAdministrativo(a);
            }
            actualizarTabla();
            onLimpiarCampos();
        } catch (Exception e) {
            mostrarAlerta("Error", "Revise los campos numéricos.");
        }
    }

    @FXML
    void onActualizarUsuario() {
        String tipo = cmbTipoUsuario.getValue();
        String cedula = txtCedula.getText();
        try {
            if (tipo.equals("CLIENTE")) {
                Cliente c = new Cliente(cedula, txtDireccion.getText(), txtNombre.getText(), txtExtra.getText());
                mfc.actualizarCliente(cedula, c);
            } else if (tipo.equals("VENDEDOR")) {
                Vendedor v = new Vendedor(cedula, txtDireccion.getText(), txtNombre.getText(), 
                                         Double.parseDouble(txtSalario.getText()), txtExtra.getText());
                mfc.actualizarVendedor(cedula, v);
            } else if (tipo.equals("ADMINISTRATIVO")) {
                Administrativo a = new Administrativo(cedula, txtDireccion.getText(), txtNombre.getText(), 
                                                     Double.parseDouble(txtSalario.getText()), txtExtra.getText());
                mfc.actualizarAdministrativo(cedula, a);
            }
            actualizarTabla();
            mostrarAlerta("Éxito", "Datos de " + tipo.toLowerCase() + " actualizados correctamente.");
        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo actualizar el usuario. Verifique los campos.");
        }
    }

    @FXML
    void onEliminarUsuario() {
        Persona seleccion = tblUsuarios.getSelectionModel().getSelectedItem();
        if (seleccion != null) {
            if (seleccion instanceof Cliente) mfc.eliminarCliente(seleccion.getCedula());
            else if (seleccion instanceof Vendedor) mfc.eliminarVendedor(seleccion.getCedula());
            else if (seleccion instanceof Administrativo) mfc.eliminarAdministrativo(seleccion.getCedula());
            actualizarTabla();
        }
    }

    private void actualizarTabla() {
        listaPersonas.setAll(mfc.getDrogueria().getListpersonaDrogueria());
        tblUsuarios.setItems(listaPersonas);
    }

    @FXML
    void onLimpiarCampos() {
        txtCedula.clear(); txtNombre.clear(); txtDireccion.clear(); txtExtra.clear(); txtSalario.clear();
    }

    @FXML
    void onOpenVentas() throws IOException {
        cambiarEscena("/edu/sena/drogueriarebajasjfx/view/VentasView.fxml");
    }

    @FXML
    void onOpenInventario() throws IOException {
        cambiarEscena("/edu/sena/drogueriarebajasjfx/view/InventarioView.fxml");
    }

    @FXML
    void onOpenCajaReportes() throws IOException {
        cambiarEscena("/edu/sena/drogueriarebajasjfx/view/CajaReportesView.fxml");
    }

    private void cambiarEscena(String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
        Parent root = loader.load();
        txtCedula.getScene().setRoot(root);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}