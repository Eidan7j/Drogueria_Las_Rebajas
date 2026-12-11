package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.model.*;
import edu.sena.drogueriarebajasjfx.model.BaseDatosInterna.ClienteDAO;
import javafx.application.Platform;
import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;

public class DrogueriaController {
    private static DrogueriaController instance;
    private Drogueria drogueria;
    private ClienteDAO clienteDAO = new ClienteDAO();
    private DrogueriaFacade facade;

    private DrogueriaController() {
        drogueria = new Drogueria("Av. Principal #123", new ArrayList<>(), new ArrayList<>(),
                new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
                new ArrayList<>(), new ArrayList<>(), 800123456, "www.rebajas.com");

        this.facade = new DrogueriaFacade(drogueria, clienteDAO);

        // --- SUSCRIPCIÓN DE OBSERVADORES (PATRÓN OBSERVER) ---
        drogueria.agregarObservadorVencimiento(new AuditorVencimientos());

        drogueria.agregarObservadorVencimiento(producto -> Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Alerta Automática de Vencimiento");
            alert.setHeaderText("¡Producto vencido detectado!");
            alert.setContentText("El artículo '" + producto.getNombreProducto()
                    + "' (Serie: " + producto.getNumSerie()
                    + ") fue registrado con fecha vencida: " + producto.getFechaVencimiento());
            alert.showAndWait();
        }));

        // Cargar todos los datos guardados en MySQL al iniciar la aplicación
        cargarDatosDesdeMySQL();
    }

    private void cargarDatosDesdeMySQL() {
        // 1. Productos
        List<Producto> productosBD = facade.obtenerProductos();
        if (productosBD != null) {
            drogueria.getListInventarioStock().clear();
            drogueria.getListInventarioStock().addAll(productosBD);
        }

        // 2. Ventas
        List<Venta> ventasBD = facade.obtenerVentas();
        if (ventasBD != null) {
            drogueria.getListVentaDrogueria().clear();
            drogueria.getListVentaDrogueria().addAll(ventasBD);
        }

        // 3. Devoluciones
        List<Devolucion> devolucionesBD = facade.obtenerDevoluciones();
        if (devolucionesBD != null) {
            drogueria.mostrarDevoluciones().clear();
            drogueria.mostrarDevoluciones().addAll(devolucionesBD);
        }

        // 4. Usuarios (Administrativos, Vendedores y Clientes)
        drogueria.getListpersonaDrogueria().clear();

        List<Persona> usuariosBD = facade.obtenerUsuariosBD();
        if (usuariosBD != null && !usuariosBD.isEmpty()) {
            drogueria.getListpersonaDrogueria().addAll(usuariosBD);
        } else {
            // Respaldo solo si la tabla usuario estuviera vacía
            drogueria.crearAdministrativo(new Administrativo("123456789", "Calle 10 #5-20", "Admin Principal", 2500000, "ADM-001"));
        }

        List<Cliente> clientesBD = facade.obtenerClientes();
        if (clientesBD != null) {
            drogueria.getListpersonaDrogueria().addAll(clientesBD);
        }
    }

    public static DrogueriaController getInstance() {
        if (instance == null) {
            instance = new DrogueriaController();
        }
        return instance;
    }

    public Drogueria getDrogueria() {
        return drogueria;
    }

    public DrogueriaFacade getFacade() {
        return facade;
    }

    // --- GESTIÓN PARA CLIENTES ---
    public void crearCliente(Cliente c) { facade.crearCliente(c); }
    public boolean eliminarCliente(String cedula) { return facade.eliminarCliente(cedula); }
    public boolean actualizarCliente(String cedula, Cliente c) { return facade.actualizarCliente(cedula, c); }
    public List<Cliente> obtenerClientes() { return facade.obtenerClientes(); }

    // --- PUENTES PARA PRODUCTOS ---
    public void crearProducto(Producto p) { facade.crearProducto(p); }
    public boolean eliminarProducto(String serie) { return facade.eliminarProducto(serie); }
    public boolean actualizarProducto(String serie, Producto p) { return facade.actualizarProducto(serie, p); }
    public Producto buscarProducto(String serie) { return facade.buscarProducto(serie); }
    public List<Producto> obtenerProductos() { return facade.obtenerProductos(); }

    // --- PUENTES PARA ADMINISTRATIVOS ---
    public void crearAdministrativo(Administrativo a) {
        drogueria.crearAdministrativo(a);
        String carnet = (a.getCarnetAdmin() != null && !a.getCarnetAdmin().isEmpty()) ? a.getCarnetAdmin() : a.getCedula();
        facade.registrarUsuarioEnBD(a.getNombrePersona(), carnet, "rebajas77provida", 1);
    }

    public boolean eliminarAdministrativo(String cedula) {
        facade.eliminarUsuarioEnBD(cedula);
        return drogueria.eliminarAdministrativo(cedula);
    }

    public boolean actualizarAdministrativo(String cedula, Administrativo a) {
        String carnet = (a.getCarnetAdmin() != null && !a.getCarnetAdmin().isEmpty()) ? a.getCarnetAdmin() : cedula;
        facade.actualizarUsuarioEnBD(carnet, a.getNombrePersona());
        return drogueria.actualizarAdministrativo(cedula, a);
    }

    // --- PUENTES PARA VENDEDORES ---
    public void crearVendedor(Vendedor v) {
        drogueria.crearVendedor(v);
        String carnet = (v.getCarnetVend() != null && !v.getCarnetVend().isEmpty()) ? v.getCarnetVend() : v.getCedula();
        facade.registrarUsuarioEnBD(v.getNombrePersona(), carnet, "1234", 2);
    }

    public boolean eliminarVendedor(String cedula) {
        facade.eliminarUsuarioEnBD(cedula);
        return drogueria.eliminarVendedor(cedula);
    }

    public boolean actualizarVendedor(String cedula, Vendedor v) {
        String carnet = (v.getCarnetVend() != null && !v.getCarnetVend().isEmpty()) ? v.getCarnetVend() : cedula;
        facade.actualizarUsuarioEnBD(carnet, v.getNombrePersona());
        return drogueria.actualizarVendedor(cedula, v);
    }

    // --- REPORTES Y OTROS ---
    public String obtenerNotificaciones() { return facade.obtenerNotificaciones(); }
    public String obtenerIdeaFidelizacion() { return drogueria.ideaFidelizacion(); }
    public List<Devolucion> obtenerDevoluciones() { return facade.obtenerDevoluciones(); }

    // --- PUENTES PARA CAJA Y REPORTES ---
    public void abrirCaja(Caja c) { drogueria.getListCajaDrogueria().add(c); }
    public List<Caja> obtenerHistorialCaja() { return facade.obtenerHistorialCaja(); }
    public List<Venta> obtenerVentas() { return facade.obtenerVentas(); }
    public void registrarVenta(double valorTotal, TipoDePago tipoDePago) { drogueria.registrarVenta(valorTotal, tipoDePago); }

    public double procesarVentaCompleta(List<Producto> productos, double porcentajeDescuento, TipoDePago tipoDePago) {
        return facade.procesarVentaCompleta(productos, porcentajeDescuento, tipoDePago);
    }

    // --- PUENTE PARA DEVOLUCIONES ---
    public void registrarDevolucion(Venta venta, String motivo) {
        facade.registrarDevolucion(venta, motivo);
    }

    // --- PUENTES PARA CÁLCULOS DE VENTA ---
    public double calcularSubtotalVenta(List<Producto> productos) { return Venta.calcularSubtotal(productos); }
    public double calcularIvaVenta(double subtotal) { return Venta.calcularIva(subtotal); }
    public double calcularTotalFinalVenta(List<Producto> productos, double porcentajeDescuento) {
        return Venta.calcularTotalFinal(productos, porcentajeDescuento);
    }
    public double calcularCambioVenta(double efectivoRecibido, double totalPagar) {
        return Venta.calcularCambio(efectivoRecibido, totalPagar);
    }

    // --- PUENTE PARA LOGIN ---
    public String iniciarSesionAdmin(String carnet, String contrasenia) {
        return facade.iniciarSesionAdmin(carnet, contrasenia);
    }
}