package dsy1102.compania_bebidas.model;

public class BebidaFantasia extends Bebida implements Despachable{

    private String sabor;
    private String fechaVenc;
    private static final double PRECIO_BASE_UNITARIO = 800.0;
    private static final double DESCUENTO_SELLOS = 400.0;

    public BebidaFantasia() {
    }

    public BebidaFantasia(String nombreBebida, int cantBebidas, int mlUnidad, double cantSodio, double cantCalorias,String estado, String sabor, String fechaVenc) {
        super(nombreBebida, cantBebidas, mlUnidad, cantSodio, cantCalorias,estado);
        setSabor(sabor);
        setFechaVenc(fechaVenc);
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        if(sabor == null || sabor.isBlank()){
            throw new IllegalArgumentException("El sabor no puede estar en blanco");
        }
        else{
            this.sabor = sabor;
        }
    }

    public String getFechaVenc() {
        return fechaVenc;
    }


    public void setFechaVenc(String fechaVenc) {
        if(fechaVenc == null || fechaVenc.isBlank()){
            throw new IllegalArgumentException("La fecha de vencimiento no puede estar en blanco");
        }
        else{
            this.fechaVenc = fechaVenc;
        }
    }

    @Override
    public double calcularPrecio() {
        if(isTieneSellos()){
            return PRECIO_BASE_UNITARIO* getCantBebidas();
        }
        else{
            return (PRECIO_BASE_UNITARIO - DESCUENTO_SELLOS) * getCantBebidas();
        }
    }

    @Override
    public boolean puedeDespacharse() {
        if(fechaVenc.equalsIgnoreCase("hay que agregar el paquete de fechas.")){
            return false;
        }
        else{
            return true;
        }
    }
}
