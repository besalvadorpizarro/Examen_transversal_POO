package dsy1102.compania_bebidas.model;

public class BebidaAlcoholica extends Bebida implements Despachable{

    private String tipo;
    private double porcentajeAlcohol;

    private static final double PRECIO_BASE_UNITARIO = 800.0;
    private static final double DESCUENTO_ALCOHOL = 200.0;
    private static final double IMPUESTO_ALCOHOL = 500.0;

    public BebidaAlcoholica() {
    }

    public BebidaAlcoholica(int lote, String nombreBebida, int cantBebidas, int mlUnidad, double cantSodio, double cantCalorias, String tipo, double porcentajeAlcohol) {
        super(lote, nombreBebida, cantBebidas, mlUnidad, cantSodio, cantCalorias);
        setTipo(tipo);
        setPorcentajeAlcohol(porcentajeAlcohol);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if(tipo == null || tipo.isEmpty()){
            throw new IllegalArgumentException("No puede estar vacío.");
        }
        else{
            this.tipo = tipo;
        }

    }

    public double getPorcentajeAlcohol() {
        return porcentajeAlcohol;
    }

    public void setPorcentajeAlcohol(double porcentajeAlcohol) {
        if(porcentajeAlcohol < 0){
            throw new IllegalArgumentException("El valor no puede ser negativo");
        }
        else if(porcentajeAlcohol == 0 && !tipo.equalsIgnoreCase("Cerveza")){
            throw new IllegalArgumentException("Solo la cerveza puede tener 0.0% alcohol.");
        }
        else{
            this.porcentajeAlcohol = porcentajeAlcohol;
        }

    }

    @Override
    public double calcularPrecio() {
        if(porcentajeAlcohol == 0){
            return PRECIO_BASE_UNITARIO * getCantBebidas();
        }
        else{
            return (PRECIO_BASE_UNITARIO - DESCUENTO_ALCOHOL) * getCantBebidas();
        }
    }

    @Override
    public boolean puedeDespacharse() {
        if(tipo.equalsIgnoreCase("Error en la logica de despachable del documento.")){
            return false;
        }
        else{
            return true;
        }
    }
}
