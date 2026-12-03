package dsy1102.compania_bebidas.dao;

public class PersistenciaExcepcion extends RuntimeException {
    public PersistenciaExcepcion(String message) {
        super(message);
    }

    public PersistenciaExcepcion(String message, Throwable cause) {
        super(message, cause);
    }
}
