package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.model.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * PATRÓN ESTRUCTURAL: FACADE (FACHADA)
 * Unifica y simplifica el acceso a los subsistemas: Drogueria (modelo),
 * ClienteDAO (base de datos MySQL) y Venta (cálculos de facturación).
 */
public class DrogueriaFacade {
    private final Drogueria drogueria;
    private final ClienteDAO clienteDAO;

    public DrogueriaFacade(Drogueria drogueria, ClienteDAO clienteDAO) {
        this.drogueria = drogueria;
        this.clienteDAO = clienteDAO;
    }

    // --- OPERACIONES SIMPLIFICADAS DE ALTO NIVEL (FACHADA) ---

    /**
     * Orquesta en un solo paso el cálculo del total con IVA/descuento
     * y el registro de la venta en el modelo.
     */
    public double procesarVentaCompleta(List<Producto> productos, double porcentajeDescuento, TipoDePago tipoDePago) {
        double totalFinal = Venta.calcularTotalFinal(productos, porcentajeDescuento);
        drogueria.registrarVenta(totalFinal, tipoDePago);
        return totalFinal;
    }

    public void abrirCaja(String baseEfectivo) {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        drogueria.getListCajaDrogueria().add(new Caja(baseEfectivo, fecha, "Pendiente"));
    }

    public void registrarDevolucion(Venta venta, String motivo) {
        drogueria.registrarDevolucion(venta, motivo);
    }

    // --- ACCESO UNIFICADO AL SUBSISTEMA DE BASE DE DATOS (MySQL) ---

    public void crearCliente(Cliente c) { clienteDAO.insertarCliente(c); }
    public boolean eliminarCliente(String cedula) { return clienteDAO.eliminarCliente(cedula); }
    public boolean actualizarCliente(String cedula, Cliente c) { return clienteDAO.actualizarCliente(cedula, c); }
    public List<Cliente> obtenerClientes() { return clienteDAO.listarClientes(); }

    // --- ACCESO UNIFICADO AL SUBSISTEMA DE INVENTARIO Y USUARIOS ---

    public void crearProducto(Producto p) { drogueria.crearProducto(p); }
    public boolean eliminarProducto(String serie) { return drogueria.eliminarProducto(serie); }
    public boolean actualizarProducto(String serie, Producto p) { return drogueria.actualizarProducto(serie, p); }
    public Producto buscarProducto(String serie) { return drogueria.buscarProducto(serie); }

    public String iniciarSesionAdmin(String carnet, String contrasenia) {
        return drogueria.iniciarSesionAdmin(carnet, contrasenia);
    }

    // --- ACCESO UNIFICADO AL SUBSISTEMA DE REPORTES ---

    public String obtenerNotificaciones() { return drogueria.notificarVencimientos(); }
    public List<Venta> obtenerVentas() { return drogueria.getListVentaDrogueria(); }
    public List<Devolucion> obtenerDevoluciones() { return drogueria.mostrarDevoluciones(); }
    public List<Caja> obtenerHistorialCaja() { return drogueria.getListCajaDrogueria(); }
}