package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.dao.DistribuidoraDao;
import dsy1102.compania_bebidas.dao.DistribuidoraDaoSql;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class DistribuidoraController {
    @FXML
    private Label lblNombreBebida,lblLoteBebida,lblCantBebida,lblMlUnidadBebida,lblUnico,lblUnicoValor,lblPrecio,lblMensaje;
    @FXML
    private TableView tblDist;

    private DistribuidoraDao dao = new DistribuidoraDaoSql();

    public void initialize(){
        inicializarTablas();
    }

    public void cargarDatosBebida(Bebida bebida){
        lblNombreBebida.setText(bebida.getNombreBebida());
        lblLoteBebida.setText(String.format("%07d",bebida.getLote()));
        lblCantBebida.setText(String.valueOf(bebida.getCantBebidas()));
        lblMlUnidadBebida.setText(String.valueOf(bebida.getMlUnidad()));
        if(bebida instanceof BebidaAlcoholica bebidaAlcoholica){
            setLabelUnico("Porcentaje de Alcohol",bebidaAlcoholica.getPorcentajeAlcohol() + "%");
        }
        if(bebida instanceof BebidaFantasia bebidaFantasia){
            setLabelUnico("Sabor",bebidaFantasia.getSabor());
        }
        lblPrecio.setText("$"+bebida.calcularPrecio());
    }


    public void inicializarTablas() {
        if (!hayDao()) {
            tblDist.getItems().clear();
            return;
        }
        try {
            tblDist.getItems().setAll(dao.listarDistribuidoras());
        } catch (Exception e) {
            System.out.println("error: "+e.getMessage());
        }

    }

    private boolean hayDao() {
        if (dao == null) {

            return false;
        }
        return true;
    }


    public void setLabelUnico(String tipoUnico, String valorUnico){
        lblUnico.setText(tipoUnico);
        lblUnicoValor.setText(valorUnico);
    }

    public void onDespachar(){

    }
}
