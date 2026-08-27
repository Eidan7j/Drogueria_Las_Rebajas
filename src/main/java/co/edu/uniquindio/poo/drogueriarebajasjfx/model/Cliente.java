package co.edu.uniquindio.poo.drogueriarebajasjfx.model;
public class Cliente extends Persona {
    private String targetaCliente;

    public String getTargetaCliente() {
        return targetaCliente;
    }

    public void setTargetaCliente(String targetaCliente) {
        this.targetaCliente = targetaCliente;
    }

    public Cliente(String cedula, String dirreccion, String nombrePersona, String targetaCliente) {
        super(cedula, dirreccion, nombrePersona);
        this.targetaCliente = targetaCliente;
    }
}
