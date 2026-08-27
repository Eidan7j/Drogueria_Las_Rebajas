package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Personal extends Persona {
    private double salarioBase;
    private List<Vendedor> listaVendedores;
    private List<Administrativo> listaAdministradores;

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public List<Vendedor> getListaVendedores() {
        return listaVendedores; }

    public List<Administrativo> getListaAdministradores() {
        return listaAdministradores; }

    public Personal(String cedula, String dirreccion, String nombrePersona, double salarioBase) {
        super(cedula, dirreccion, nombrePersona);
        this.salarioBase = salarioBase;
        this.listaVendedores = new ArrayList<>();
        this.listaAdministradores = new ArrayList<>();
    }
}
