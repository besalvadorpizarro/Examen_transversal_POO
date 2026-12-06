package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.App;
import dsy1102.compania_bebidas.dao.BebidaDao;
import dsy1102.compania_bebidas.dao.BebidaDaoSql;
import dsy1102.compania_bebidas.dao.PersistenciaExcepcion;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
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
    private Button btnEliminarOrCancelar;
    @FXML
    private Button btnAsignar;
    @FXML
    private Label lblMensajeBebidas;
    @FXML
    private TableView<Bebida> tblBebidas;
    @FXML
    private TableColumn<Bebida,String> colTipo;

    Bebida seleccionada;
    BebidaDao bebidaDao = new BebidaDaoSql();



    public void initialize(){
        cboTipoBebida.getItems().addAll("Alcohol", "Fantasía");
        cboTipoAlcohol.getItems().addAll("Vino", "Cerveza", "Destilados");
        cboEstado.getItems().addAll("En bodega","Listo para reparto","En reparto","Entregado");
        cboEnableAlcohol();
        inicializarTablas();
    }


    public void actualizarTabla(){
        tblBebidas.getItems().setAll(bebidaDao.listarBebidas());
    }
    public void onRegistrar(){
        lblMensajeBebidas.setText("hola");
        if(seleccionada != null){
            bebidaDao.actualizarBebida(crearBebida());
            btnRegistrar.setText("Registrar");
            btnRegistrar.setBackground(Background.EMPTY);
            seleccionada = null;
            vaciarTabla();
            return;
        }
        bebidaDao.registrarBebida(crearBebida());
        actualizarTabla();
        vaciarTabla();
    }

    public void vaciarTabla(){
        txtNombreBebida.setText("");
        cboEstado.getSelectionModel().select(null);
        txtCantCalorias.setText("");
        txtCantSodio.setText("");
        txtCantML.setText("");
        cantBebidas.setText("");
        cboTipoBebida.getSelectionModel().select(null);
        txtSabor.setText("");
        dateVencimiento.setValue(null);
        txtPorcentajeAlcohol.setText("");
        cboTipoAlcohol.getSelectionModel().select(null);

    }
    public Bebida crearBebida(){
        Bebida bebida;

        if(cboTipoBebida.getValue().equals("Alcohol")){
            bebida = new BebidaAlcoholica(txtNombreBebida.getText(),Integer.parseInt(cantBebidas.getText()),Integer.parseInt(txtCantML.getText()),
                    Double.parseDouble(txtCantSodio.getText()),Double.parseDouble(txtCantCalorias.getText()),cboEstado.getSelectionModel().getSelectedItem(), cboTipoAlcohol.getSelectionModel().getSelectedItem(),Double.parseDouble(txtPorcentajeAlcohol.getText()));
        }
        else {
            bebida = new BebidaFantasia(txtNombreBebida.getText(),Integer.parseInt(cantBebidas.getText()),Integer.parseInt(txtCantML.getText()),
                    Double.parseDouble(txtCantSodio.getText()),Double.parseDouble(txtCantCalorias.getText()),cboEstado.getSelectionModel().getSelectedItem(), txtSabor.getText(),dateVencimiento.getValue().toString());
        }

        return bebida;
    }

    public void onEditar(){
        seleccionada = tblBebidas.getSelectionModel().getSelectedItem();
        if(seleccionada == null){
            lblMensajeBebidas.setText("DEBE seleccionar una bebida antes de poder editar");
            return;
        }
        repoblarDatos(seleccionada);
        btnRegistrar.setText("Actualizar");
        btnRegistrar.setStyle("-fx-background-color: #7FB3D5;");
        btnEliminarOrCancelar.setText("Cancelar");
        btnEliminarOrCancelar.setStyle("-fx-background-color: #D98880;");
    }

    private void repoblarDatos(Bebida seleccionada) {
        txtNombreBebida.setText(seleccionada.getNombreBebida());
        cboEstado.getSelectionModel().select(seleccionada.getEstado());
        txtCantCalorias.setText(String.valueOf(seleccionada.getCantCalorias()));
        txtCantSodio.setText(String.valueOf(seleccionada.getCantSodio()));
        txtCantML.setText(String.valueOf(seleccionada.getMlUnidad()));
        cantBebidas.setText(String.valueOf(seleccionada.getCantBebidas()));

        if(seleccionada instanceof BebidaFantasia bebidaFantasia){
            cboTipoBebida.getSelectionModel().select("Fantasía");
            txtSabor.setText(bebidaFantasia.getSabor());
            dateVencimiento.setValue(LocalDate.parse(bebidaFantasia.getFechaVenc()));
        }
        if(seleccionada instanceof BebidaAlcoholica bebidaAlcoholica){
            cboTipoBebida.getSelectionModel().select("Alcohol");
            txtPorcentajeAlcohol.setText(String.valueOf(bebidaAlcoholica.getPorcentajeAlcohol()));
            cboTipoAlcohol.getSelectionModel().select(bebidaAlcoholica.getTipo());
        }
    }

    public void onAsignar(){
        seleccionada = tblBebidas.getSelectionModel().getSelectedItem();
        if(seleccionada == null){
            lblMensajeBebidas.setText("Seleccione una bebida de la tabla antes de poder seleccionar al distribuidor.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("view/asignar-dist-view.fxml"));
            Scene scene = new Scene(loader.load());

            DistribuidoraController distController = loader.getController();
            distController.cargarDatosBebida(seleccionada);

            Stage stage = new Stage();
            stage.setTitle("Compañia_Bebidas - La Calera / Asignar Distribuidora");
            stage.setScene(scene);
            stage.showAndWait();
            actualizarTabla();
        }catch (IOException e){
            lblMensajeBebidas.setText("Error al abrir la ventana: " + e.getMessage());
        }
    }

    public void onEliminarOrCancelar(){
        if (seleccionada != null){
            btnEliminarOrCancelar.setText("Eliminar");
            btnEliminarOrCancelar.setStyle("");
            btnRegistrar.setText("Registrar");
            btnRegistrar.setStyle("");
            vaciarTabla();
            return;
        }
        else {
            Bebida bebidaEliminar = tblBebidas.getSelectionModel().getSelectedItem();
            bebidaDao.eliminarBebida(bebidaEliminar.getLote());
            actualizarTabla();
        }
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
        if(cboTipoBebida.getSelectionModel().getSelectedItem() != null){
            if(cboTipoBebida.getSelectionModel().getSelectedItem().equals("Alcohol")){
                if(!cboEstado.getItems().contains("Fiscalizando")){
                    cboEstado.getItems().add("Fiscalizando");
                }
            }
            else {
                cboEstado.getItems().remove("Fiscalizando");
            }
        }


    }
}
