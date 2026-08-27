package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Reporte {
    private List<Devolucion> historialDevoluciones;

    public Reporte() {
        this.historialDevoluciones = new ArrayList<>();
    }

    /**
     * Registra una devolución en el reporte (Responsabilidad: Auditoría y reportes)
     */
    public void registrarDevolucion(Devolucion devolucion) {
        historialDevoluciones.add(devolucion);
    }
}
