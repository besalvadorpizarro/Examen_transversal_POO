package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.dao.BebidaDao;
import dsy1102.compania_bebidas.dao.BebidaDaoSql;
import dsy1102.compania_bebidas.dao.DistribuidoraDao;
import dsy1102.compania_bebidas.dao.DistribuidoraDaoSql;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import dsy1102.compania_bebidas.model.Distribuidora;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class DistribuidoraController {
    @FXML
    private Label lblNombreBebida,lblLoteBebida,lblCantBebida,lblMlUnidadBebida,lblUnico,lblUnicoValor,lblPrecio,lblMensaje;
    @FXML
    private TableView<Distribuidora> tblDist;

    private Bebida bebidaActual;

    private DistribuidoraDao dao = new DistribuidoraDaoSql();
    private BebidaDao bebidaDao = new BebidaDaoSql();

    protected Stage stage;

    public void initialize(){
        inicializarTablas();
    }

    public void cargarDatosBebida(Bebida bebida){
        bebidaActual = bebida;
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
        Distribuidora distribuidora = tblDist.getSelectionModel().getSelectedItem();
        if(distribuidora != null){
            if (bebidaActual instanceof BebidaAlcoholica bebida){
                if (distribuidora.isTienePatenteAlcohol()){
                    bebidaActual.setEstado("Listo para reparto");
                    bebidaDao.actualizarBebida(bebidaActual,distribuidora.getIdDistribuidora());
                    stage.close();
                }
                else{
                    lblMensaje.setText("La distribuidora DEBE tener patente para expendido de alcohol.");
                }
            }
            else{
                bebidaActual.setEstado("Listo para reparto");
                bebidaDao.actualizarBebida(bebidaActual,distribuidora.getIdDistribuidora());
                stage.close();
            }

        }else {
            lblMensaje.setText("DEBE seleccionar una distribuidora antes de poder despachar la bebida hacia la distribuidora.");
        }
    }
}
