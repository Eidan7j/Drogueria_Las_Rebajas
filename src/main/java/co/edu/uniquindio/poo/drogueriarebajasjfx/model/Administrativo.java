package co.edu.uniquindio.poo.drogueriarebajasjfx.model;



public class Administrativo extends Personal implements ISesion {
    private String carnetAdmin;

    public String getCarnetAdmin() {
        return carnetAdmin;
    }

    public void setCarnetAdmin(String carnetAdmin) {
        this.carnetAdmin = carnetAdmin;
    }

    public Administrativo(String cedula, String dirreccion, String nombrePersona, double salarioBase, String carnetAdmin) {
        super(cedula, dirreccion, nombrePersona, salarioBase);
        this.carnetAdmin=carnetAdmin;
    }

    @Override
    public String inicioSesion(String contraseniaIngresado) {
        if (CONTRASENIA_SISTEMA.equals(contraseniaIngresado)) {
            return "Inicio de sesión exitoso como Administrativo: "+ getNombrePersona();
        } else {
            return "Contraseña incorrecta para el administrativo.";
        }
    }

}
