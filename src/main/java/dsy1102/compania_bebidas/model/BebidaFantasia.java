package dsy1102.compania_bebidas.model;

public class BebidaFantasia extends Bebida implements Despachable{

    private String sabor;
    private String fecha_venc;
    private static final double PRECIO_BASE_UNITARIO = 800.0;
    private static final double DESCUENTO_SELLOS = -400.0;

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getFecha_venc() {
        return fecha_venc;
    }

    public void setFecha_venc(String fecha_venc) {
        if(fecha_venc.isBlank()){
            throw new IllegalArgumentException("El sabor no puede estar en blanco.");
        }
        else{
            this.fecha_venc = fecha_venc;
        }
    }

    @Override
    public double calcularPrecio() {
        if(isTiene_sellos()){
            return PRECIO_BASE_UNITARIO* getCant_bebidas();
        }
        else{
            return (PRECIO_BASE_UNITARIO - DESCUENTO_SELLOS) * getCant_bebidas();
        }
    }

    @Override
    public boolean puedeDespacharse() {
        if(fecha_venc.equalsIgnoreCase("hay que agregar el paquete de fechas.")){
            return false;
        }
        else{
            return true;
        }
    }
}
