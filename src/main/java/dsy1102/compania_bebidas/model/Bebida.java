package dsy1102.compania_bebidas.model;

public abstract class Bebida {
    private int lote;
    private String nombre_bebida;
    private int cant_bebidas;
    private int ml_unidad;
    private double cant_sodio;
    private double cant_calorias;
    private boolean tiene_sellos;


    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public String getNombre_bebida() {
        return nombre_bebida;
    }

    public void setNombre_bebida(String nombre_bebida) {
        if(nombre_bebida.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar en blanco.");
        }
        else{
            this.nombre_bebida = nombre_bebida;
        }
    }

    public int getCant_bebidas() {
        return cant_bebidas;
    }

    public void setCant_bebidas(int cant_bebidas) {
        if(cant_bebidas <= 0 || cant_bebidas > 24){
            throw new IllegalArgumentException("La cantidad de bebidas por lote no puede ser 0 ni mayor a 24");
        }
        else{
            this.cant_bebidas = cant_bebidas;
        }

    }

    public double getCant_sodio() {
        return cant_sodio;
    }

    public void setCant_sodio(double cant_sodio) {
        if(cant_sodio < 0){
            throw new IllegalArgumentException("No puede ser un valor negativo.");
        }
        else{
            this.cant_sodio = cant_sodio;
        }

    }

    public double getCant_calorias() {
        return cant_calorias;
    }

    public void setCant_calorias(double cant_calorias) {
        if(cant_calorias < 0){
            throw new IllegalArgumentException("No puede ser un valor negativo");
        }
        else{
            this.cant_calorias = cant_calorias;
        }
    }

    public boolean isTiene_sellos() {
        return tiene_sellos;
    }

    public void setTiene_sellos(boolean tiene_sellos) {
        this.tiene_sellos = tiene_sellos;
    }

    public int getMl_unidad() {
        return ml_unidad;
    }

    public void setMl_unidad(int ml_unidad) {
        if(ml_unidad <= 0 || ml_unidad > 6500){
            throw new IllegalArgumentException("Debe ser un valor mayor que 0 y menor que 6500.");
        }
        else{
            this.ml_unidad = ml_unidad;
        }
    }

    public abstract double calcularPrecio();








}
