package dsy1102.compania_bebidas.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/embotelladora_calera";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public ConexionDB() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /** Prueba rápida: ejecuta esta clase para comprobar que la conexión funciona. */
    public static void main(String[] args) {
        try (Connection con = ConexionDB.getConnection()) {
            System.out.println("Conexión exitosa.");
        } catch (SQLException e) {
            System.out.println("No fue posible conectarse: " + e.getMessage());
        }
    }

}
