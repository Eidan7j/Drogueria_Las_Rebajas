package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class DrogueriaController {
    private static DrogueriaController instance;
    private Drogueria drogueria;
    private ClienteDAO clienteDAO = new ClienteDAO();


    private DrogueriaController() {
        // Inicializamos la droguería con listas vacías para evitar NullPointerException
        drogueria = new Drogueria("Av. Principal #123", new ArrayList<>(), new ArrayList<>(), 
                                 new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), 
                                 new ArrayList<>(), new ArrayList<>(), 800123456, "www.rebajas.com");
        
        // Datos de prueba para que la búsqueda funcione al ejecutar
        drogueria.crearProducto(new Producto("001", "Aspirina", 5000, LocalDateTime.now().plusMonths(6)));
        drogueria.crearProducto(new Producto("002", "Ibuprofeno", 8500, LocalDateTime.now().plusMonths(12)));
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
}