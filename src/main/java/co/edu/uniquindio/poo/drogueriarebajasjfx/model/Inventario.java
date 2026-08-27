package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto al inventario (Responsabilidad: Manejar el stock)
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
}
