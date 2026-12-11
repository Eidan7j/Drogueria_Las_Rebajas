package edu.sena.drogueriarebajasjfx.controller;

import edu.sena.drogueriarebajasjfx.model.*;
import edu.sena.drogueriarebajasjfx.model.BaseDatosInterna.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DrogueriaFacade {
    private final Drogueria drogueria;
    private final ClienteDAO clienteDAO;
    private final ProductoDAO productoDAO;
    private final VentaDAO ventaDAO;
    private final DevolucionDAO devolucionDAO;
    private final UsuarioDAO usuarioDAO;

    public DrogueriaFacade(Drogueria drogueria, ClienteDAO clienteDAO) {
        this.drogueria = drogueria;
        this.clienteDAO = clienteDAO;
        this.productoDAO = new ProductoDAO();
        this.ventaDAO = new VentaDAO();
        this.devolucionDAO = new DevolucionDAO();
        this.usuarioDAO = new UsuarioDAO();
    }

    // --- VENTAS ---
    public double procesarVentaCompleta(List<Producto> productos, double porcentajeDescuento, TipoDePago tipoDePago) {
        double totalFinal = Venta.calcularTotalFinal(productos, porcentajeDescuento);
        ventaDAO.insertarVenta(totalFinal);
        drogueria.registrarVenta(totalFinal, tipoDePago);
        return totalFinal;
    }

    public List<Venta> obtenerVentas() {
        List<Venta> ventasBD = ventaDAO.listarVentas();
        return ventasBD.isEmpty() ? drogueria.getListVentaDrogueria() : ventasBD;
    }

    // --- DEVOLUCIONES ---
    public void registrarDevolucion(Venta venta, String motivo) {
        devolucionDAO.insertarDevolucion((int) venta.getNumDeVenta(), motivo);
        drogueria.registrarDevolucion(venta, motivo);
    }

    public List<Devolucion> obtenerDevoluciones() {
        List<Devolucion> devBD = devolucionDAO.listarDevoluciones();
        return devBD.isEmpty() ? drogueria.mostrarDevoluciones() : devBD;
    }

    // --- PRODUCTOS ---
    public void crearProducto(Producto p) {
        drogueria.crearProducto(p);
        productoDAO.insertarProducto(p);
    }

    public boolean eliminarProducto(String serie) {
        drogueria.eliminarProducto(serie);
        return productoDAO.eliminarProducto(serie);
    }

    public boolean actualizarProducto(String serie, Producto p) {
        drogueria.actualizarProducto(serie, p);
        return productoDAO.actualizarProducto(serie, p);
    }

    public Producto buscarProducto(String serie) {
        Producto p = productoDAO.buscarProducto(serie);
        return (p != null) ? p : drogueria.buscarProducto(serie);
    }

    public List<Producto> obtenerProductos() {
        return productoDAO.listarProductos();
    }

    // --- USUARIOS Y LOGIN ---
    public String iniciarSesionAdmin(String carnet, String contrasenia) {
        if (usuarioDAO.validarLogin(carnet, contrasenia)) {
            return "Inicio de sesión exitoso (MySQL).";
        }
        return drogueria.iniciarSesionAdmin(carnet, contrasenia);
    }

    public void registrarUsuarioEnBD(String nombre, String usuario, String password, int idRol) {
        usuarioDAO.insertarUsuario(nombre, usuario, password, idRol);
    }

    public boolean actualizarUsuarioEnBD(String carnet, String nuevoNombre) {
        return usuarioDAO.actualizarUsuario(carnet, nuevoNombre);
    }

    public boolean eliminarUsuarioEnBD(String carnet) {
        return usuarioDAO.eliminarUsuario(carnet);
    }

    public List<Persona> obtenerUsuariosBD() {
        return usuarioDAO.listarUsuarios();
    }

    // --- CLIENTES (Sincroniza MySQL + lista en memoria para la tabla) ---
    public void crearCliente(Cliente c) {
        drogueria.getListpersonaDrogueria().add(c);
        clienteDAO.insertarCliente(c);
    }

    public boolean eliminarCliente(String cedula) {
        drogueria.getListpersonaDrogueria().removeIf(p -> p instanceof Cliente && p.getCedula().equals(cedula));
        return clienteDAO.eliminarCliente(cedula);
    }

    public boolean actualizarCliente(String cedula, Cliente c) {
        for (int i = 0; i < drogueria.getListpersonaDrogueria().size(); i++) {
            Persona p = drogueria.getListpersonaDrogueria().get(i);
            if (p instanceof Cliente && p.getCedula().equals(cedula)) {
                drogueria.getListpersonaDrogueria().set(i, c);
                break;
            }
        }
        return clienteDAO.actualizarCliente(cedula, c);
    }

    public List<Cliente> obtenerClientes() {
        return clienteDAO.listarClientes();
    }

    // --- CAJA Y REPORTES ---
    public void abrirCaja(String baseEfectivo) {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        drogueria.getListCajaDrogueria().add(new Caja(baseEfectivo, fecha, "Pendiente"));
    }

    public String obtenerNotificaciones() { return drogueria.notificarVencimientos(); }
    public List<Caja> obtenerHistorialCaja() { return drogueria.getListCajaDrogueria(); }
}
