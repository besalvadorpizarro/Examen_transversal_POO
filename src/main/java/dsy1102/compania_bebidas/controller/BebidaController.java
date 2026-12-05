package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.dao.BebidaDao;
import dsy1102.compania_bebidas.dao.BebidaDaoSql;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import javafx.beans.property.SimpleStringProperty;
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
        cboEnableAlcohol();
        inicializarTablas();
    }

    public void inicializarTablas(){
        cboTipoBebida.getItems().addAll("Alcohol", "Fantasía");
        cboTipoAlcohol.getItems().addAll("Vino", "Cerveza", "Destilados");
        cboEstado.getItems().addAll("");
        colTipo.setCellValueFactory(cell -> {
            Bebida bebida = cell.getValue();
            if (bebida instanceof BebidaAlcoholica bebidaAlcoholica){
                return new SimpleStringProperty(bebidaAlcoholica.getTipo());
            }
            return new SimpleStringProperty("");
        });
        tblBebidas.getItems().setAll(bebidaDao.listarBebidas());
    }

    public void actualizarTabla(){
        tblBebidas.getItems().setAll(bebidaDao.listarBebidas());
    }
    public void onRegistrar(){
        lblMensajeBebidas.setText("hola");
    }

    public void onEditar(){

    }

    public void onAsignar(){

    }



    public void cboEnableAlcohol() {
        titledAlcohol.setDisable(!"Alcohol".equals(cboTipoBebida.getSelectionModel().getSelectedItem()));
        titledFantasia.setDisable(!"Fantasía".equals(cboTipoBebida.getSelectionModel().getSelectedItem()));
    }
}
