package dsy1102.compania_bebidas.model;

public abstract class Bebida {
    private int lote;
    private String nombreBebida;
    private int cantBebidas;
    private int mlUnidad;
    private double cantSodio;
    private double cantCalorias;

    private String estado;

    private Distribuidora distribuidora;

    protected Bebida() {
    }

    protected Bebida(String nombreBebida, int cantBebidas, int mlUnidad, double cantSodio, double cantCalorias, String estado) {
        setNombreBebida(nombreBebida);
        setCantBebidas(cantBebidas);
        setMlUnidad(mlUnidad);
        setCantSodio(cantSodio);
        setCantCalorias(cantCalorias);
        setEstado(estado);
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public String getNombreBebida() {
        return nombreBebida;
    }

    protected void setNombreBebida(String nombreBebida) {
        if(nombreBebida == null || nombreBebida.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar en blanco.");
        }
        else{
            this.nombreBebida = nombreBebida;
        }
    }

    public int getCantBebidas() {
        return cantBebidas;
    }

    protected void setCantBebidas(int cantBebidas) {
        if(cantBebidas <= 0 || cantBebidas > 24){
            throw new IllegalArgumentException("La cantidad de bebidas por lote no puede ser 0 ni mayor a 24");
        }
        else{
            this.cantBebidas = cantBebidas;
        }

    }

    public double getCantSodio() {
        return cantSodio;
    }

    protected void setCantSodio(double cantSodio) {
        if(cantSodio < 0){
            throw new IllegalArgumentException("No puede ser un valor negativo.");
        }
        else{
            this.cantSodio = cantSodio;
        }

    }

    public double getCantCalorias() {
        return cantCalorias;
    }

    protected void setCantCalorias(double cantCalorias) {
        if(cantCalorias < 0){
            throw new IllegalArgumentException("No puede ser un valor negativo");
        }
        else{
            this.cantCalorias = cantCalorias;
        }
    }

    public boolean isTieneSellos() {
        return cantCalorias > 70 || cantSodio > 100;
    }

    public int getMlUnidad() {
        return mlUnidad;
    }

    protected void setMlUnidad(int mlUnidad) {
        if(mlUnidad <= 0 || mlUnidad > 6500){
            throw new IllegalArgumentException("Debe ser un valor entre 1 y 6500.");
        }
        else{
            this.mlUnidad = mlUnidad;
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Distribuidora getDistribuidora() {
        return distribuidora;
    }

    public void setDistribuidora(Distribuidora distribuidora) {
        this.distribuidora = distribuidora;
    }

    public abstract double calcularPrecio();








}
