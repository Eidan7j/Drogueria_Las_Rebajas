package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Platform;
import javafx.scene.control.Alert;


public class DrogueriaController {
    private static DrogueriaController instance;
    private Drogueria drogueria;
    private ClienteDAO clienteDAO = new ClienteDAO();
    private DrogueriaFacade facade;

    private DrogueriaController() {
        // Inicializamos la droguería con listas vacías para evitar NullPointerException
        drogueria = new Drogueria("Av. Principal #123", new ArrayList<>(), new ArrayList<>(),
                new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
                new ArrayList<>(), new ArrayList<>(), 800123456, "www.rebajas.com");

        //al arrancar el programa, estás creando al recepcionista y entregándole acceso a los dos departamentos internos
        this.facade = new DrogueriaFacade(drogueria, clienteDAO);

        // --- SUSCRIPCIÓN DE OBSERVADORES (PATRÓN OBSERVER)
        // se aplico el patrón observer en el model para desacoplar la detección de productos vencidos
        // de tal forma que el sistema reaccione al registro de un producto con fecha ya vencida
        // Drogueria actua como el objeto observable, asi entendemos que cada vez aue se detecta un producto
        // vencido los suscriptotres se dan de cuenta de esto por que implementan la interfaz ObservadorVencimiento
        // asi la drogueria no puede conocer ni depender de las fechas que la interfaz grafica visual muestra si no que ya le aparecera
        // la alerta---
        // Observador 1: Registro en consola / auditoría
        drogueria.agregarObservadorVencimiento(new AuditorVencimientos());

        // Observador 2: Alerta visual automática en JavaFX
        drogueria.agregarObservadorVencimiento(producto -> Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Alerta Automática de Vencimiento");
            alert.setHeaderText("¡Producto vencido detectado!");
            alert.setContentText("El artículo '" + producto.getNombreProducto()
                    + "' (Serie: " + producto.getNumSerie()
                    + ") fue registrado con fecha vencida: " + producto.getFechaVencimiento());
            alert.showAndWait();
        }));


        // Datos de prueba para que la búsqueda funcione al ejecutar
        drogueria.crearProducto(new Producto("001", "Aspirina", 5000, LocalDateTime.now().plusMonths(6)));
        drogueria.crearProducto(new Producto("002", "Ibuprofeno", 8500, LocalDateTime.now().plusMonths(12)));
        // Administrativo de prueba para el Login (Carnet: ADM-001)
        drogueria.crearAdministrativo(new Administrativo("123456789", "Calle 10 #5-20", "Admin Principal", 2500000, "ADM-001"));
    }
// --- GESTION PARA CLIENTES ---

    public void crearCliente(Cliente c) {
        clienteDAO.insertarCliente(c);
    }

    public boolean eliminarCliente(String cedula) {
        return clienteDAO.eliminarCliente(cedula);
    }

    public boolean actualizarCliente(String cedula, Cliente c) {
        return clienteDAO.actualizarCliente(cedula, c);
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

    // --- PUENTES PARA PRODUCTOS ---
    public void crearProducto(Producto p) { drogueria.crearProducto(p); }
    public boolean eliminarProducto(String serie) { return drogueria.eliminarProducto(serie); }
    public boolean actualizarProducto(String serie, Producto p) { return drogueria.actualizarProducto(serie, p); }
    public Producto buscarProducto(String serie) { return drogueria.buscarProducto(serie); }



    public List<Cliente> obtenerClientes() {
        return clienteDAO.listarClientes();
    }
    // --- PUENTES PARA ADMINISTRATIVOS ---
    public void crearAdministrativo(Administrativo a) { drogueria.crearAdministrativo(a); }
    public boolean eliminarAdministrativo(String cedula) { return drogueria.eliminarAdministrativo(cedula); }
    public boolean actualizarAdministrativo(String cedula, Administrativo a) { return drogueria.actualizarAdministrativo(cedula, a); }

    // --- PUENTES PARA VENDEDORES ---
    public void crearVendedor(Vendedor v) { drogueria.crearVendedor(v); }
    public boolean eliminarVendedor(String cedula) { return drogueria.eliminarVendedor(cedula); }
    public boolean actualizarVendedor(String cedula, Vendedor v) { return drogueria.actualizarVendedor(cedula, v); }

    // --- REPORTES Y OTROS ---
    public String obtenerNotificaciones() { return drogueria.notificarVencimientos(); }
    public String obtenerIdeaFidelizacion() { return drogueria.ideaFidelizacion(); }
    public List<Devolucion> obtenerDevoluciones() { return drogueria.mostrarDevoluciones(); }

    // --- PUENTES PARA CAJA Y REPORTES ---
    public void abrirCaja(Caja c) { drogueria.getListCajaDrogueria().add(c); }
    public List<Caja> obtenerHistorialCaja() { return drogueria.getListCajaDrogueria(); }
    public List<Venta> obtenerVentas() { return drogueria.getListVentaDrogueria(); }
    public void registrarVenta(double valorTotal, TipoDePago tipoDePago) {drogueria.registrarVenta(valorTotal, tipoDePago);}
    // --- PUENTE PARA DEVOLUCIONES ---
    public void registrarDevolucion(Venta venta, String motivo) {
        drogueria.registrarDevolucion(venta, motivo);
    }
    // --- PUENTES PARA CÁLCULOS DE VENTA ---
    public double calcularSubtotalVenta(List<Producto> productos) {
        return Venta.calcularSubtotal(productos);
    }

    public double calcularIvaVenta(double subtotal) {
        return Venta.calcularIva(subtotal);
    }

    public double calcularTotalFinalVenta(List<Producto> productos, double porcentajeDescuento) {
        return Venta.calcularTotalFinal(productos, porcentajeDescuento);
    }

    public double calcularCambioVenta(double efectivoRecibido, double totalPagar) {
        return Venta.calcularCambio(efectivoRecibido, totalPagar);
    }
    // --- PUENTE PARA LOGIN ---
    public String iniciarSesionAdmin(String carnet, String contrasenia) {
        return drogueria.iniciarSesionAdmin(carnet, contrasenia);
    }
    public DrogueriaFacade getFacade() {
        return facade;
    }

    public double procesarVentaCompleta(List<Producto> productos, double porcentajeDescuento, TipoDePago tipoDePago) {
        return facade.procesarVentaCompleta(productos, porcentajeDescuento, tipoDePago);
    }
}