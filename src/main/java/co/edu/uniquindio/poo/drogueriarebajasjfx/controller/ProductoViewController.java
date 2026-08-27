package co.edu.uniquindio.poo.drogueriarebajasjfx.controller;

import co.edu.uniquindio.poo.drogueriarebajasjfx.model.Producto;
import java.time.LocalDateTime;

public class ProductoViewController {
    
    // Instancia del puente
    DrogueriaController mfc = DrogueriaController.getInstance();

    /**
     * Este método se llamaría desde el botón "Guardar" de tu interfaz
     */
    public void guardarProducto(String serie, String nombre, double precio, LocalDateTime fechaVencimiento) {
        Producto nuevo = new Producto(serie, nombre, precio, fechaVencimiento);
        mfc.crearProducto(nuevo);
        System.out.println("Producto guardado exitosamente en la droguería.");
    }

    /**
     * Este método se llamaría desde el botón "Eliminar"
     */
    public void eliminarProducto(String serie) {
        boolean exito = mfc.eliminarProducto(serie);
        if(exito) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("No se encontró el producto.");
        }
    }
    
    /**
     * Para llenar una tabla en JavaFX
     */
    public java.util.List<Producto> obtenerListaProductos() {
        return mfc.getDrogueria().getListInventarioStock();
    }
}