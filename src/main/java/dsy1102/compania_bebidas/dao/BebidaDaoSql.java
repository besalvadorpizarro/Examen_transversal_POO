package dsy1102.compania_bebidas.dao;

import dsy1102.compania_bebidas.conexion.ConexionDB;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BebidaDaoSql implements BebidaDao{
    @Override
    public List<Bebida> listarBebidas() {
        String sql_query = "SELECT lote,nombre_bebida,cant_bebidas,ml_unidad,cant_sodio,cant_calorias," +
                "tipo,porcentaje_alcohol,sabor,fecha_vencimiento,id_distribuidora FROM bebida";
        List<Bebida> bebidas = new ArrayList<>();
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ResultSet rs = ps.executeQuery();
            Bebida bebida;
            while (rs.next()){
                if (rs.getObject("porcentaje_alcohol",Double.class) == null){
                    bebida = new BebidaFantasia(
                            rs.getString("nombre_bebida"),
                            rs.getInt("cant_bebidas"),
                            rs.getInt("ml_unidad"),
                            rs.getInt("cant_sodio"),
                            rs.getInt("cant_calorias"),
                            rs.getString("sabor"),
                            rs.getString("fecha_vencimiento")
                    );
                }
                else {
                    bebida = new BebidaAlcoholica(
                            rs.getString("nombre_bebida"),
                            rs.getInt("cant_bebidas"),
                            rs.getInt("ml_unidad"),
                            rs.getInt("cant_sodio"),
                            rs.getInt("cant_calorias"),
                            rs.getString("tipo"),
                            rs.getDouble("porcentaje_alcohol")
                    );

                }
                bebidas.add(bebida);
            }
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo listar las bebidas de la base de datos");
        }

        return bebidas;
    }

    @Override
    public void registrarBebida() {

    }

    @Override
    public void actualizarBebida() {

    }

    @Override
    public void eliminarBebida() {

    }
}
