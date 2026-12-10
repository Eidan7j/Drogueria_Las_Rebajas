package edu.sena.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class AuditorVencimientos implements ObservadorVencimiento {
    private List<String> historialAlertas = new ArrayList<>();

    @Override
    public void notificarProductoVencido(Producto producto) {
        String alerta = "[AUDITORÍA - PRODUCTO VENCIDO] Serie: " + producto.getNumSerie()
                + " | Nombre: " + producto.getNombreProducto()
                + " | Venció el: " + producto.getFechaVencimiento();
        historialAlertas.add(alerta);
        System.out.println(alerta);
    }

    public List<String> getHistorialAlertas() {
        return historialAlertas;
    }
}