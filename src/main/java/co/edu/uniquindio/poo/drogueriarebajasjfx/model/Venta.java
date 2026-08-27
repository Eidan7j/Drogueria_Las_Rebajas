package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Venta {
    private double numDeVenta;
    private double valor;
    private String fecha;
    private TipoDePago tipoDePago;
    private Inventario theInventarioVenta;
    private List<Devolucion> listaDevoluciones;

    public Venta() {
        this.listaDevoluciones = new ArrayList<>();
    }

    public List<Devolucion> getListaDevoluciones() {
        return listaDevoluciones;
    }
}
