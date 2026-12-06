package dsy1102.compania_bebidas.dao;

import dsy1102.compania_bebidas.conexion.ConexionDB;
import dsy1102.compania_bebidas.model.Distribuidora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DistribuidoraDaoSql implements DistribuidoraDao{
    @Override
    public List<Distribuidora> listarDistribuidoras() {
        List<Distribuidora> distribuidoras = new ArrayList<>();
        String sql_query = "SELECT id_distribuidora, run_distribuidora,dv_distribuidora, razon_social, telefono_distribuidora, correo_distribuidora, tiene_patente_alcohol FROM distribuidora";
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                Distribuidora distribuidora = new Distribuidora(rs.getInt("id_distribuidora"),
                        rs.getInt("run_distribuidora")+" - "+rs.getString("dv_distribuidora"),
                        rs.getString("razon_social"),rs.getInt("telefono_distribuidora"),rs.getString("correo_distribuidora"),
                        rs.getBoolean("tiene_patente_alcohol"));
                distribuidoras.add(distribuidora);

            }
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudieron listar las distribuidoras: ",e);
        }
        return distribuidoras;
    }
}
