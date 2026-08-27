package co.edu.uniquindio.poo.drogueriarebajasjfx.viewController;

import co.edu.uniquindio.poo.drogueriarebajasjfx.controller.DrogueriaController;
import co.edu.uniquindio.poo.drogueriarebajasjfx.model.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;

public class VentasViewController {

    // Instancia del controlador de lógica (Puente)
    private DrogueriaController mfc = DrogueriaController.getInstance();
    
    // Lista observable para la tabla (Reactiva)
    private ObservableList<Producto> listaVentaActual = FXCollections.observableArrayList();

    @FXML private TextField txtCodigoProducto;
    @FXML private Button btnAgregarItem;
    
    @FXML private TableView<Producto> tblProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colDescripcion;
    @FXML private TableColumn<Producto, Double> colPrecioUnitario;
    // Nota: Para una implementación real, usarías una clase "DetalleVenta" que incluya Cantidad
    
    @FXML private TextField txtDescuento;
    @FXML private ComboBox<String> cmbMedioPago;
    @FXML private TextField txtEfectivoRecibido;
    
    @FXML private Label lblSubtotal;
    @FXML private Label lblCambio;
    @FXML private Label lblTotalPagar;

    /**
     * Se ejecuta automáticamente al cargar el FXML
     */
    @FXML
    public void initialize() {
        configurarTabla();
        configurarEventos();
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("numSerie"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colPrecioUnitario.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
        tblProductos.setItems(listaVentaActual);
    }

    private void configurarEventos() {
        btnAgregarItem.setOnAction(event -> manejarAgregarProducto());
        
        // Listener para calcular el cambio automáticamente cuando escriben el efectivo
        txtEfectivoRecibido.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularCambio();
        });
    }

    /**
     * MÉTODO: Buscar producto en el modelo y añadirlo a la vista
     */
    private void manejarAgregarProducto() {
        String codigo = txtCodigoProducto.getText();
        
        if (codigo.isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar un código de producto.");
            return;
        }

        // Conexión con el controlador (ModelFactory)
        Producto productoEncontrado = mfc.buscarProducto(codigo);

        if (productoEncontrado != null) {
            listaVentaActual.add(productoEncontrado);
            actualizarTotales();
            txtCodigoProducto.clear();
        } else {
            mostrarAlerta("No encontrado", "El producto con código " + codigo + " no existe en el inventario.");
        }
    }

    /**
     * MÉTODO: Lógica de cálculos financieros
     */
    private void actualizarTotales() {
        double subtotal = listaVentaActual.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();

        double porcentajeDescuento = 0;
        try {
            if (!txtDescuento.getText().isEmpty()) {
                porcentajeDescuento = Double.parseDouble(txtDescuento.getText());
            }
        } catch (NumberFormatException e) {
            porcentajeDescuento = 0;
        }

        double descuento = subtotal * (porcentajeDescuento / 100);
        double total = subtotal - descuento;

        lblSubtotal.setText(String.format("SUBTOTAL: $%.2f", subtotal));
        lblTotalPagar.setText(String.format("TOTAL A PAGAR: $%.2f", total));
        
        calcularCambio();
    }

    private void calcularCambio() {
        try {
            String totalStr = lblTotalPagar.getText().replace("TOTAL A PAGAR: $", "").replace(",", ".");
            double total = Double.parseDouble(totalStr);
            double recibido = Double.parseDouble(txtEfectivoRecibido.getText());
            
            double cambio = recibido - total;
            if (cambio >= 0) {
                lblCambio.setText(String.format("CAMBIO: $%.2f", cambio));
            } else {
                lblCambio.setText("CAMBIO: $0.00 (Falta dinero)");
            }
        } catch (Exception e) {
            lblCambio.setText("CAMBIO: $0.00");
        }
    }

    /**
     * MÉTODO: Finalizar proceso
     */
    @FXML
    private void onGenerarFactura() {
        if (listaVentaActual.isEmpty()) {
            mostrarAlerta("Error", "No hay productos en la venta actual.");
            return;
        }
        
        // Aquí llamarías a mfc.getDrogueria().crearVenta(...)
        mostrarAlerta("Éxito", "Factura generada correctamente.");
        listaVentaActual.clear();
        actualizarTotales();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    void onOpenInventario(ActionEvent event) throws IOException {
        // Obtener la referencia al stage actual y cambiar la raíz
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/InventarioView.fxml"));
        Parent root = loader.load();
        
        // Cambiamos el contenido de la escena actual
        txtCodigoProducto.getScene().setRoot(root);
    }

    @FXML
    void onOpenUsuarios(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/UsuariosView.fxml"));
        txtCodigoProducto.getScene().setRoot(loader.load());
    }

    @FXML
    void onOpenCajaReportes(ActionEvent event) throws IOException {
        txtCodigoProducto.getScene().setRoot(new FXMLLoader(getClass().getResource("/co/edu/uniquindio/poo/drogueriarebajasjfx/view/CajaReportesView.fxml")).load());
    }
}