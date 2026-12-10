package edu.sena.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Devolucion {
    private String fechaDevolucion;
    private String motivoDevolucion;
    private String productoDevolucion;

    private Venta theVentaDevolucion;
    private Inventario theInventarioDevolucion;
    private List<Producto> listproductoDevolucion;
    private Reporte theReporteDevolucion;

    public Devolucion(String fechaDevolucion, List<Producto> listproductoDevolucion, String motivoDevolucion,
                      String productoDevolucion, Inventario theInventarioDevolucion,
                      Reporte theReporteDevolucion, Venta theVentaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
        this.listproductoDevolucion = listproductoDevolucion;
        this.motivoDevolucion = motivoDevolucion;
        this.productoDevolucion = productoDevolucion;
        this.theInventarioDevolucion = theInventarioDevolucion;
        this.theReporteDevolucion = theReporteDevolucion;
        this.theVentaDevolucion = theVentaDevolucion;
    }

    // Constructor privado usado por el Builder
    private Devolucion(Builder builder) {
        this.fechaDevolucion = builder.fechaDevolucion;
        this.motivoDevolucion = builder.motivoDevolucion;
        this.productoDevolucion = builder.productoDevolucion;
        this.theVentaDevolucion = builder.theVentaDevolucion;
        this.theInventarioDevolucion = builder.theInventarioDevolucion;
        this.listproductoDevolucion = builder.listproductoDevolucion != null ? builder.listproductoDevolucion : new ArrayList<>();
        this.theReporteDevolucion = builder.theReporteDevolucion;
    }

    // --- PATRÓN BUILDER ---
    public static class Builder {
        private String fechaDevolucion;
        private String motivoDevolucion;
        private String productoDevolucion;
        private Venta theVentaDevolucion;
        private Inventario theInventarioDevolucion;
        private List<Producto> listproductoDevolucion = new ArrayList<>();
        private Reporte theReporteDevolucion;

        public Builder fechaDevolucion(String fechaDevolucion) {
            this.fechaDevolucion = fechaDevolucion;
            return this;
        }

        public Builder motivoDevolucion(String motivoDevolucion) {
            this.motivoDevolucion = motivoDevolucion;
            return this;
        }

        public Builder productoDevolucion(String productoDevolucion) {
            this.productoDevolucion = productoDevolucion;
            return this;
        }

        public Builder venta(Venta theVentaDevolucion) {
            this.theVentaDevolucion = theVentaDevolucion;
            return this;
        }

        public Builder inventario(Inventario theInventarioDevolucion) {
            this.theInventarioDevolucion = theInventarioDevolucion;
            return this;
        }

        public Builder listaProductos(List<Producto> listproductoDevolucion) {
            this.listproductoDevolucion = listproductoDevolucion;
            return this;
        }

        public Builder reporte(Reporte theReporteDevolucion) {
            this.theReporteDevolucion = theReporteDevolucion;
            return this;
        }

        public Devolucion build() {
            return new Devolucion(this);
        }
    }

    // --- GETTERS Y SETTERS ---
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

        if (listproductoDevolucion != null) {
            listproductoDevolucion.add(producto);
        }
        if (theInventarioDevolucion != null) {
            theInventarioDevolucion.agregarProducto(producto);
        }
        if (theVentaDevolucion != null) {
            theVentaDevolucion.getListaDevoluciones().add(this);
        }
        if (theReporteDevolucion != null) {
            theReporteDevolucion.registrarDevolucion(this);
        }

        return "Devolución registrada: Producto " + producto.getNombreProducto() +
                " | Motivo: " + motivo +
                " | Fecha: " + fechaDevolucion;
    }
}