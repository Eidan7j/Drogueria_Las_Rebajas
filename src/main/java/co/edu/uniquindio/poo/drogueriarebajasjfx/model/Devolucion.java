package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.List;

public class Devolucion {
    private String fechaDevolucion;
    private String motivoDevolucion;
    private String productoDevolucion;

    private Venta theVentaDevolucion;
    private Inventario theInventarioDevolucion;
    private List<Producto>listproductoDevolucion;
    private Reporte theReporteDevolucion;

    public Devolucion(String fechaDevolucion, List<Producto> listproductoDevolucion, String motivoDevolucion, String productoDevolucion, Inventario theInventarioDevolucion, Reporte theReporteDevolucion, Venta theVentaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
        this.listproductoDevolucion = listproductoDevolucion;
        this.motivoDevolucion = motivoDevolucion;
        this.productoDevolucion = productoDevolucion;
        this.theInventarioDevolucion = theInventarioDevolucion;
        this.theReporteDevolucion = theReporteDevolucion;
        this.theVentaDevolucion = theVentaDevolucion;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public List<Producto> getListproductoDevolucion() {
        return listproductoDevolucion;
    }

    public void setListproductoDevolucion(List<Producto> listproductoDevolucion) {
        this.listproductoDevolucion = listproductoDevolucion;
    }

    public String getMotivoDevolucion() {
        return motivoDevolucion;
    }

    public void setMotivoDevolucion(String motivoDevolucion) {
        this.motivoDevolucion = motivoDevolucion;
    }

    public String getProductoDevolucion() {
        return productoDevolucion;
    }

    public void setProductoDevolucion(String productoDevolucion) {
        this.productoDevolucion = productoDevolucion;
    }

    public Inventario getTheInventarioDevolucion() {
        return theInventarioDevolucion;
    }

    public void setTheInventarioDevolucion(Inventario theInventarioDevolucion) {
        this.theInventarioDevolucion = theInventarioDevolucion;
    }

    public Reporte getTheReporteDevolucion() {
        return theReporteDevolucion;
    }

    public void setTheReporteDevolucion(Reporte theReporteDevolucion) {
        this.theReporteDevolucion = theReporteDevolucion;
    }

    public Venta getTheVentaDevolucion() {
        return theVentaDevolucion;
    }

    public void setTheVentaDevolucion(Venta theVentaDevolucion) {
        this.theVentaDevolucion = theVentaDevolucion;
    }

    // Método para registrar una devolución
    public String gestionDevolucion(Producto producto, String motivo) {
        if (producto == null) return "Error: Producto nulo";

        // 1. Agregar producto a la lista interna de esta devolución
        if (listproductoDevolucion != null) {
            listproductoDevolucion.add(producto);
        }

        // 2. Responsabilidad de Inventario: Reincorporar stock
        if (theInventarioDevolucion != null) {
            theInventarioDevolucion.agregarProducto(producto);
        }

        // 3. Responsabilidad de Venta: Mantener su historial de devoluciones
        if (theVentaDevolucion != null) {
            theVentaDevolucion.getListaDevoluciones().add(this);
        }

        // 4. Responsabilidad de Reporte: Auditoría
        if (theReporteDevolucion != null) {
            theReporteDevolucion.registrarDevolucion(this);
        }

        return "Devolución registrada: Producto " + producto.getNombreProducto() +
                " | Motivo: " + motivo +
                " | Fecha: " + fechaDevolucion;
    }


}
