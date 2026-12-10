package edu.sena.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Venta {
    private double numDeVenta;
    private double valor;
    private String fecha;
    private TipoDePago tipoDePago;
    private Inventario theInventarioVenta;
    private List<Devolucion> listaDevoluciones;

    public static final double IVA = 0.19;

    public Venta() {
        this.listaDevoluciones = new ArrayList<>();
    }

    public Venta(double numDeVenta, double valor, String fecha, TipoDePago tipoDePago) {
        this.numDeVenta = numDeVenta;
        this.valor = valor;
        this.fecha = fecha;
        this.tipoDePago = tipoDePago;
        this.listaDevoluciones = new ArrayList<>();
    }

    // Constructor privado usado por el Builder
    private Venta(Builder builder) {
        this.numDeVenta = builder.numDeVenta;
        this.valor = builder.valor;
        this.fecha = builder.fecha;
        this.tipoDePago = builder.tipoDePago;
        this.theInventarioVenta = builder.theInventarioVenta;
        this.listaDevoluciones = builder.listaDevoluciones != null ? builder.listaDevoluciones : new ArrayList<>();
    }

    // --- PATRÓN BUILDER ---
    public static class Builder {
        private double numDeVenta;
        private double valor;
        private String fecha;
        private TipoDePago tipoDePago;
        private Inventario theInventarioVenta;
        private List<Devolucion> listaDevoluciones = new ArrayList<>();

        public Builder numDeVenta(double numDeVenta) {
            this.numDeVenta = numDeVenta;
            return this;
        }

        public Builder valor(double valor) {
            this.valor = valor;
            return this;
        }

        public Builder fecha(String fecha) {
            this.fecha = fecha;
            return this;
        }

        public Builder tipoDePago(TipoDePago tipoDePago) {
            this.tipoDePago = tipoDePago;
            return this;
        }

        public Builder inventario(Inventario theInventarioVenta) {
            this.theInventarioVenta = theInventarioVenta;
            return this;
        }

        public Builder listaDevoluciones(List<Devolucion> listaDevoluciones) {
            this.listaDevoluciones = listaDevoluciones;
            return this;
        }

        public Venta build() {
            return new Venta(this);
        }
    }

    // --- CÁLCULOS DE VENTA ---
    public static double calcularSubtotal(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return 0.0;
        }
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public static double calcularIva(double subtotal) {
        return subtotal * IVA;
    }

    public static double calcularTotalConIva(double subtotal) {
        return subtotal + calcularIva(subtotal);
    }

    public static double calcularTotalFinal(List<Producto> productos, double porcentajeDescuento) {
        double subtotal = calcularSubtotal(productos);
        double totalConIva = calcularTotalConIva(subtotal);

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            porcentajeDescuento = 0;
        }

        double descuento = totalConIva * (porcentajeDescuento / 100.0);
        return totalConIva - descuento;
    }

    public static double calcularCambio(double efectivoRecibido, double totalPagar) {
        return efectivoRecibido - totalPagar;
    }

    // --- GETTERS ---
    public double getNumDeVenta() {
        return numDeVenta;
    }

    public double getValor() {
        return valor;
    }

    public String getFecha() {
        return fecha;
    }

    public TipoDePago getTipoDePago() {
        return tipoDePago;
    }

    public Inventario getTheInventarioVenta() {
        return theInventarioVenta;
    }

    public List<Devolucion> getListaDevoluciones() {
        return listaDevoluciones;
    }
}