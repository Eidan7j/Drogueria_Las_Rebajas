package co.edu.uniquindio.poo.drogueriarebajasjfx.model;

public class Caja {
    private String horaApertura;
    private String horaCierre;
    private String baseEfectivo;

    public Caja(String baseEfectivo, String horaApertura, String horaCierre) {
        this.baseEfectivo = baseEfectivo;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
    }

    public String getBaseEfectivo() {
        return baseEfectivo;
    }

    public void setBaseEfectivo(String baseEfectivo) {
        this.baseEfectivo = baseEfectivo;
    }

    public String getHoraApertura() {
        return horaApertura;
    }

    public void setHoraApertura(String horaApertura) {
        this.horaApertura = horaApertura;
    }

    public String getHoraCierre() {
        return horaCierre;
    }

    public void setHoraCierre(String horaCierre) {
        this.horaCierre = horaCierre;
    }
}
