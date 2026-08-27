package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

public class Vendedor extends Personal {
    private String carnetVend;

    public String getCarnetVend() {
        return carnetVend;
    }

    public void setCarnetVend(String carnetVend) {
        this.carnetVend = carnetVend;
    }

    public Vendedor(String cedula, String direccion, String nombrePersona, double salarioBase, String carnetVend) {
        super(cedula, direccion, nombrePersona, salarioBase);
        this.carnetVend = carnetVend;
    }
}
