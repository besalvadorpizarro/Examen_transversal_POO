package dsy1102.compania_bebidas.model;

public class BebidaAlcoholica extends Bebida implements Despachable{

    private String tipo;
    private double porcentajeAlcohol;

    //se agrega variable para revisar patente del distribuidor
    private boolean patente;

    private static final double PRECIO_BASE_UNITARIO = 1000.0;
    private static final double DESCUENTO_ALCOHOL = 200.0;
    private static final double IMPUESTO_ALCOHOL = 500.0;

    public BebidaAlcoholica() {
    }

    public BebidaAlcoholica(String nombreBebida, int cantBebidas, int mlUnidad, double cantSodio, double cantCalorias,String estado, String tipo, double porcentajeAlcohol) {
        super(nombreBebida, cantBebidas, mlUnidad, cantSodio, cantCalorias,estado);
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
            throw new IllegalArgumentException("El porcentaje de alcohol no puede ser menor que 0%");
        } else if (porcentajeAlcohol > 100) {
            throw new IllegalArgumentException("El porcentaje de alcohol no puede ser mayor al 100%");
        } else if(porcentajeAlcohol == 0 && !tipo.equalsIgnoreCase("Cerveza")){
            throw new IllegalArgumentException("Solo la cerveza puede tener 0.0% alcohol.");
        }
        else{
            this.porcentajeAlcohol = porcentajeAlcohol;
        }

    }

    @Override
    public double calcularPrecio() {
        if(porcentajeAlcohol == 0){
            return (PRECIO_BASE_UNITARIO - DESCUENTO_ALCOHOL) * getCantBebidas();
        }
        else{
            return (PRECIO_BASE_UNITARIO + IMPUESTO_ALCOHOL) * getCantBebidas();
        }
    }

    @Override
    public boolean puedeDespacharse() {
      return patente;
    }
}
