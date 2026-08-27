package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private String nombrePersona;
    private String dirreccion;
    private String cedula;
    private List<Cliente> listaClientes;
    private List<Personal> listaPersonal;

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDirreccion() {
        return dirreccion;
    }

    public void setDirreccion(String dirreccion) {
        this.dirreccion = dirreccion;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }
    public List<Cliente> getListaClientes() {
        return listaClientes; }

    public List<Personal> getListaPersonal() {
        return listaPersonal; }

    public Persona(String cedula, String dirreccion, String nombrePersona) {
        this.cedula = cedula;
        this.dirreccion = dirreccion;
        this.nombrePersona = nombrePersona;
        this.listaClientes = new ArrayList<>();
        this.listaPersonal = new ArrayList<>();
    }
}
