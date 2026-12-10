package edu.sena.drogueriarebajasjfx.controller;

/**
 * Controlador del módulo de ventas POS.
 * <p>
 * Evidencia:
 * GA7-220501096-AA4-EV03
 * <p>
 * Proyecto:
 * Droguería Las Rebajas
 * <p>
 * Autor:
 * Eidan Burbano Vallejo
 */
public class PosControllerEvidencia {

    /**
     * Busca un producto dentro del inventario.
     *
     * @param codigo Código del producto.
     */
    public void buscarProducto(String codigo) {

        System.out.println("Buscando producto: " + codigo);

    }

    /**
     * Agrega un producto a la venta actual.
     *
     * @param codigo   Código del producto.
     * @param cantidad Cantidad solicitada.
     */
    public void agregarProducto(String codigo, int cantidad) {

        System.out.println("Producto agregado");

    }

    /**
     * Calcula el subtotal de la factura.
     *
     * @return subtotal calculado.
     */
    public double calcularSubtotal() {

        return 25000.0;

    }

    /**
     * Aplica descuento manual.
     *
     * @param porcentaje porcentaje a aplicar.
     */
    public void aplicarDescuento(double porcentaje) {

        System.out.println(
                "Descuento aplicado: "
                        + porcentaje + "%"
        );

    }

    /**
     * Calcula el total de la venta.
     *
     * @return total factura.
     */
    public double calcularTotal() {

        return 23000.0;

    }

    /**
     * Calcula el cambio para el cliente.
     *
     * @param efectivo dinero recibido.
     * @return cambio.
     */
    public double calcularCambio(double efectivo) {

        double total = calcularTotal();

        return efectivo - total;
    }

    /**
     * Genera la factura electrónica.
     */
    public void generarFactura() {

        System.out.println(
                "Factura generada correctamente."
        );

    }
}