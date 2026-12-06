package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.dao.BebidaDao;
import dsy1102.compania_bebidas.dao.BebidaDaoSql;
import dsy1102.compania_bebidas.dao.PersistenciaExcepcion;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Objects;

public class BebidaController {

    @FXML
    private TextField cantBebidas;

    @FXML
    private ComboBox<String> cboTipoBebida;
    @FXML
    private TextField txtCantML;
    @FXML
    private TextField txtCantSodio;
    @FXML
    private TextField txtCantCalorias;
    @FXML
    private TextField txtNombreBebida;
    @FXML
    private ComboBox<String> cboEstado;
    @FXML
    private TitledPane titledFantasia;
    @FXML
    private TextField txtSabor;
    @FXML
    private DatePicker dateVencimiento;
    @FXML
    private TitledPane titledAlcohol;
    @FXML
    private ComboBox<String> cboTipoAlcohol;
    @FXML
    private TextField txtPorcentajeAlcohol;
    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnAsignar;
    @FXML
    private Label lblMensajeBebidas;
    @FXML
    private TableView<Bebida> tblBebidas;
    @FXML
    private TableColumn<Bebida,String> colTipo;
    BebidaDao bebidaDao = new BebidaDaoSql();



    public void initialize(){
        cboTipoBebida.getItems().addAll("Alcohol", "Fantasía");
        cboTipoAlcohol.getItems().addAll("Vino", "Cerveza", "Destilados");
        cboEstado.getItems().addAll("");
        cboEnableAlcohol();
        inicializarTablas();
    }


    public void actualizarTabla(){
        tblBebidas.getItems().setAll(bebidaDao.listarBebidas());
    }
    public void onRegistrar(){
        lblMensajeBebidas.setText("hola");
        Bebida bebida;
        if(cboTipoBebida.getValue().equals("Alcohol")){
            bebida = new BebidaAlcoholica(txtNombreBebida.getText(),Integer.parseInt(cantBebidas.getText()),Integer.parseInt(txtCantML.getText()),
                    Double.parseDouble(txtCantSodio.getText()),Double.parseDouble(txtCantCalorias.getText()),cboTipoAlcohol.getSelectionModel().getSelectedItem(),Double.parseDouble(txtPorcentajeAlcohol.getText()));
        }
        else {
            bebida = new BebidaFantasia(txtNombreBebida.getText(),Integer.parseInt(cantBebidas.getText()),Integer.parseInt(txtCantML.getText()),
                    Double.parseDouble(txtCantSodio.getText()),Double.parseDouble(txtCantCalorias.getText()),txtSabor.getText(),dateVencimiento.getValue().toString());
        }
        bebidaDao.registrarBebida(bebida);
        actualizarTabla();
    }

    public void onEditar(){

    }

    public void onAsignar(){

    }

    public void inicializarTablas() {
        if (!hayDao()) {
            tblBebidas.getItems().clear();
            return;
        }
        try {
            colTipo.setCellValueFactory(cell -> {
                Bebida bebida = cell.getValue();
                //Aqui estamos escribiendo los tipos en si, como el tipo base.
                if (bebida instanceof BebidaAlcoholica bebidaAlcoholica){
                    return new SimpleStringProperty("Alcoholica");
                }
                return new SimpleStringProperty("Fantasia");
            });
            tblBebidas.getItems().setAll(bebidaDao.listarBebidas());
        } catch (Exception e) {
            System.out.println("error: "+e.getMessage());
        }

    }

    private boolean hayDao() {
        if (bebidaDao == null) {

            return false;
        }
        return true;
    }

    public void cboEnableAlcohol() {
        titledAlcohol.setDisable(!"Alcohol".equals(cboTipoBebida.getSelectionModel().getSelectedItem()));
        titledFantasia.setDisable(!"Fantasía".equals(cboTipoBebida.getSelectionModel().getSelectedItem()));
    }
}
