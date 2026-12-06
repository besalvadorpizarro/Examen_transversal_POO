package dsy1102.compania_bebidas.dao;

import dsy1102.compania_bebidas.conexion.ConexionDB;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import dsy1102.compania_bebidas.model.Distribuidora;

import java.lang.reflect.Type;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BebidaDaoSql implements BebidaDao{
    @Override
    public List<Bebida> listarBebidas() {
        String sql_query = "SELECT b.lote,b.nombre_bebida,b.cant_bebidas,b.ml_unidad,b.cant_sodio,b.cant_calorias," +
                "b.tipo,b.porcentaje_alcohol,b.sabor,b.fecha_vencimiento,b.id_distribuidora,b.estado," +
                "d.id_distribuidora, d.run_distribuidora,d.dv_distribuidora, d.razon_social, d.telefono_distribuidora," +
                "d.correo_distribuidora, d.tiene_patente_alcohol " +
                "FROM bebida b " +
                "LEFT JOIN distribuidora d ON b.id_distribuidora = d.id_distribuidora";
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
                            rs.getDouble("cant_sodio"),
                            rs.getDouble("cant_calorias"),
                            rs.getString("estado"),
                            rs.getString("sabor"),
                            rs.getString("fecha_vencimiento")
                    );
                }
                else {
                    bebida = new BebidaAlcoholica(
                            rs.getString("nombre_bebida"),
                            rs.getInt("cant_bebidas"),
                            rs.getInt("ml_unidad"),
                            rs.getDouble("cant_sodio"),
                            rs.getDouble("cant_calorias"),
                            rs.getString("estado"),
                            rs.getString("tipo"),
                            rs.getDouble("porcentaje_alcohol")
                    );

                }
                bebida.setLote(rs.getInt("lote"));
                if(rs.getObject("id_distribuidora",Integer.class) != null){
                    Distribuidora distribuidora = new Distribuidora(rs.getInt("id_distribuidora"),rs.getInt("run_distribuidora")+"-"+rs.getString("dv_distribuidora"),
                            rs.getString("razon_social"),rs.getInt("telefono_distribuidora"),rs.getString("correo_distribuidora"),
                            rs.getBoolean("tiene_patente_alcohol"));
                    bebida.setDistribuidora(distribuidora);
                }

                bebidas.add(bebida);
            }
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo listar las bebidas de la base de datos",e);
        }

        return bebidas;
    }

    @Override
    public void registrarBebida(Bebida bebida) {
        String sql_query = "INSERT INTO bebida(nombre_bebida,cant_bebidas,ml_unidad,cant_sodio,cant_calorias,tipo,porcentaje_alcohol,sabor,fecha_vencimiento,estado) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ps.setString(1,bebida.getNombreBebida());
            ps.setInt(2,bebida.getCantBebidas());
            ps.setInt(3,bebida.getMlUnidad());
            ps.setDouble(4,bebida.getCantSodio());
            ps.setDouble(5,bebida.getCantCalorias());

            if(bebida instanceof BebidaFantasia bebidaFantasia){
                ps.setNull(6,Types.VARCHAR);
                ps.setNull(7, Types.DOUBLE);
                ps.setString(8,bebidaFantasia.getSabor());
                ps.setString(9,bebidaFantasia.getFechaVenc());
            }
            if (bebida instanceof  BebidaAlcoholica bebidaAlcoholica){
                ps.setString(6,bebidaAlcoholica.getTipo());
                ps.setDouble(7,bebidaAlcoholica.getPorcentajeAlcohol());
                ps.setNull(8,Types.VARCHAR);
                ps.setNull(9,Types.VARCHAR);
            }
            ps.setString(10, bebida.getEstado());

            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo registrar la bebida a la base de datos",e);
        }
    }

    @Override
    public void actualizarBebida(Bebida bebida) {
        String sql_query = "UPDATE bebida SET nombre_bebida=?,cant_bebidas=?,ml_unidad=?,cant_sodio=?,cant_calorias=?,tipo=?,porcentaje_alcohol=?,sabor=?,fecha_vencimiento=?,estado=? WHERE lote = ?";
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ps.setString(1,bebida.getNombreBebida());
            ps.setInt(2,bebida.getCantBebidas());
            ps.setInt(3,bebida.getMlUnidad());
            ps.setDouble(4,bebida.getCantSodio());
            ps.setDouble(5,bebida.getCantCalorias());
            ps.setString(10, bebida.getEstado());
            ps.setInt(11,bebida.getLote());
            if(bebida instanceof BebidaFantasia bebidaFantasia){
                ps.setNull(6,Types.VARCHAR);
                ps.setNull(7, Types.DOUBLE);
                ps.setString(8,bebidaFantasia.getSabor());
                ps.setString(9,bebidaFantasia.getFechaVenc());
            }
            if (bebida instanceof  BebidaAlcoholica bebidaAlcoholica){
                ps.setString(6,bebidaAlcoholica.getTipo());
                ps.setDouble(7,bebidaAlcoholica.getPorcentajeAlcohol());
                ps.setNull(8,Types.VARCHAR);
                ps.setNull(9,Types.VARCHAR);
            }
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo actualizar la bebida a la base de datos",e);
        }
    }

    public void actualizarBebida(Bebida bebida,int distribuidora) {
        String sql_query = "UPDATE bebida SET id_distribuidora=?, estado=? WHERE lote = ?";
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ps.setInt(1,distribuidora);
            ps.setString(2, bebida.getEstado());
            ps.setInt(3,bebida.getLote());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo asignar distribuidora a la bebida en la base de datos",e);
        }
    }


    @Override
    public void eliminarBebida(int id) {
        String sql_query = "DELETE FROM bebida WHERE lote = ?";
        try (Connection con = ConexionDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql_query);
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaExcepcion("No se pudo eliminar la bebida de la base de datos",e);
        }
    }
}
