package dsy1102.compania_bebidas.model;

public class Distribuidora {
    private int idDistribuidora;
    private String run;
    private String razonSocial;
    private int telefonoDistribuidora;
    private String correoDistribuidora;
    private boolean tienePatenteAlcohol;

    public Distribuidora() {
    }

    public Distribuidora(int idDistribuidora, String run, String razonSocial, int telefonoDistribuidora, String correoDistribuidora, boolean tienePatenteAlcohol) {
        this.idDistribuidora = idDistribuidora;
        this.run = run;
        this.razonSocial = razonSocial;
        this.telefonoDistribuidora = telefonoDistribuidora;
        this.correoDistribuidora = correoDistribuidora;
        this.tienePatenteAlcohol = tienePatenteAlcohol;
    }

    public int getIdDistribuidora() {
        return idDistribuidora;
    }

    public void setIdDistribuidora(int idDistribuidora) {
        this.idDistribuidora = idDistribuidora;
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) {
        this.run = run;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public int getTelefonoDistribuidora() {
        return telefonoDistribuidora;
    }

    public void setTelefonoDistribuidora(int telefonoDistribuidora) {
        this.telefonoDistribuidora = telefonoDistribuidora;
    }

    public String getCorreoDistribuidora() {
        return correoDistribuidora;
    }

    public void setCorreoDistribuidora(String correoDistribuidora) {
        this.correoDistribuidora = correoDistribuidora;
    }

    public boolean isTienePatenteAlcohol() {
        return tienePatenteAlcohol;
    }

    public void setTienePatenteAlcohol(boolean tienePatenteAlcohol) {
        this.tienePatenteAlcohol = tienePatenteAlcohol;
    }

    @Override
    public String toString() {
        return razonSocial;
    }
}
