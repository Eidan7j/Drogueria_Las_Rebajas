package edu.sena.drogueriarebajasjfx.viewController;

import edu.sena.drogueriarebajasjfx.controller.DrogueriaController;
import edu.sena.drogueriarebajasjfx.model.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import edu.sena.drogueriarebajasjfx.model.TipoDePago;

public class VentasViewController {

    // Instancia del controlador de lógica (Puente)
    private DrogueriaController mfc = DrogueriaController.getInstance();
    
    // Lista observable para la tabla (Reactiva)
    private ObservableList<Producto> listaVentaActual = FXCollections.observableArrayList();
    private double totalActual = 0.0;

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

        txtEfectivoRecibido.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularCambio();
        });

        txtDescuento.textProperty().addListener((observable, oldValue, newValue) -> {
            actualizarTotales();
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
        double porcentajeDescuento = 0;
        try {
            if (!txtDescuento.getText().isEmpty()) {
                porcentajeDescuento = Double.parseDouble(txtDescuento.getText());
            }
        } catch (NumberFormatException e) {
            porcentajeDescuento = 0;
        }

        double subtotal = mfc.calcularSubtotalVenta(listaVentaActual);
        double iva = mfc.calcularIvaVenta(subtotal);
        totalActual = mfc.calcularTotalFinalVenta(listaVentaActual, porcentajeDescuento);

        // Muestra subtotal e IVA sin obligarte a modificar el archivo FXML
        lblSubtotal.setText(String.format("SUBTOTAL: $%.2f | IVA (19%%): $%.2f", subtotal, iva));
        lblTotalPagar.setText(String.format("TOTAL A PAGAR: $%.2f", totalActual));

        calcularCambio();
    }

    private void calcularCambio() {
        try {
            double recibido = Double.parseDouble(txtEfectivoRecibido.getText());
            double cambio = mfc.calcularCambioVenta(recibido, totalActual);

            if (cambio >= 0) {
                lblCambio.setText(String.format("CAMBIO: $%.2f", cambio));
            } else {
                lblCambio.setText("CAMBIO: $0.00 (Falta dinero)");
            }
        } catch (NumberFormatException e) {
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
    //Primera línea: solo revisa si escribiste algo en la cajita de descuento (txtDescuento). Si está vacía, usa 0.0; si escribiste un número
        // (por ejemplo 10), lo convierte a decimal.
        double descuento = txtDescuento.getText().isEmpty() ? 0.0 : Double.parseDouble(txtDescuento.getText());

        //Segunda línea: en vez de que la pantalla de ventas haga todo por partes, simplemente le dice a la fachada:
        // "toma estos productos, este descuento y este medio de pago, y encárgate tú de calcular el IVA,
        // restar el descuento y guardar la venta".
        mfc.procesarVentaCompleta(listaVentaActual, descuento, TipoDePago.EFECTIVO);

        mostrarAlerta("Éxito", "Factura generada y venta registrada correctamente.");
        listaVentaActual.clear();
        txtDescuento.clear();
        txtEfectivoRecibido.clear();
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
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/sena/drogueriarebajasjfx/view/InventarioView.fxml"));
        Parent root = loader.load();
        
        // Cambiamos el contenido de la escena actual
        txtCodigoProducto.getScene().setRoot(root);
    }

    @FXML
    void onOpenUsuarios(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/edu/sena/drogueriarebajasjfx/view/UsuariosView.fxml"));
        txtCodigoProducto.getScene().setRoot(loader.load());
    }

    @FXML
    void onOpenCajaReportes(ActionEvent event) throws IOException {
        txtCodigoProducto.getScene().setRoot(new FXMLLoader(getClass().getResource("/edu/sena/drogueriarebajasjfx/view/CajaReportesView.fxml")).load());
    }
}