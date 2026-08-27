package co.edu.uniquindio.poo.drogueriarebajasjfx.model;
import java.time.LocalDateTime;
public class Producto {
        private String numSerie;
        private String nombreProducto;
        private double precio;
        private LocalDateTime fechaVencimiento;

        public Producto(String numSerie, String nombreProducto, double precio, LocalDateTime fechaVencimiento) {
            this.numSerie = numSerie;
            this.nombreProducto = nombreProducto;
            this.precio = precio;
            this.fechaVencimiento = fechaVencimiento;
        }

        public String getNumSerie() { return numSerie; }
        public String getNombreProducto() { return nombreProducto; }
        public double getPrecio() { return precio; }
        public LocalDateTime getFechaVencimiento() { return fechaVencimiento; }
    }

