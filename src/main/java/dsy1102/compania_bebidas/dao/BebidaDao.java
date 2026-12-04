package dsy1102.compania_bebidas.dao;

import dsy1102.compania_bebidas.model.Bebida;

import java.util.List;

public interface BebidaDao {
    List<Bebida> listarBebidas ();

    void registrarBebida ();

    void actualizarBebida ();

    void eliminarBebida ();
}
