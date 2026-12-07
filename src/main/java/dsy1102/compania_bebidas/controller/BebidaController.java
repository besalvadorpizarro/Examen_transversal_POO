package dsy1102.compania_bebidas.controller;

import dsy1102.compania_bebidas.App;
import dsy1102.compania_bebidas.dao.BebidaDao;
import dsy1102.compania_bebidas.dao.BebidaDaoSql;
import dsy1102.compania_bebidas.dao.PersistenciaExcepcion;
import dsy1102.compania_bebidas.model.Bebida;
import dsy1102.compania_bebidas.model.BebidaAlcoholica;
import dsy1102.compania_bebidas.model.BebidaFantasia;
import javafx.animation.PauseTransition;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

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
    private TextField txtLote;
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

        if(seleccionada != null){

            if(!checkearTxtDatos()){
                return;
            }

            btnEditar.setDisable(false);
            btnAsignar.setDisable(false);
            Bebida bebida = crearBebida();
            bebida.setLote(seleccionada.getLote());
            bebidaDao.actualizarBebida(bebida);
            seleccionada = null;
            vaciarTabla();
            actualizarTabla();
            btnEliminarOrCancelar.setText("Eliminar");
            btnEliminarOrCancelar.setStyle("");
            btnRegistrar.setText("Registrar");
            btnRegistrar.setStyle("");
            return;
        }
        if(checkearTxtDatos()){
            if(!cboEstado.getSelectionModel().getSelectedItem().equalsIgnoreCase("En bodega")){
                mostrarMensaje("El estado inicial del lote debe ser 'En bodega'.",cboEstado);
                return;
            }
            btnEditar.setDisable(false);
            btnAsignar.setDisable(false);
            bebidaDao.registrarBebida(crearBebida());
            actualizarTabla();
            vaciarTabla();
        }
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
        txtLote.setText("");
        txtLote.setPromptText("");

    }
    public boolean checkearTxtDatos(){
        if(cboTipoBebida.getSelectionModel().getSelectedItem() == null){
            mostrarMensaje("El tipo de bebida no puede estar vacio",cboTipoBebida);
            return false;
        }
        if(txtNombreBebida.getText() == null || txtNombreBebida.getText().isBlank()){
            mostrarMensaje("El nombre de la bebida no puede estar vacio",txtNombreBebida);
            return false;
        }
        try {
            int n = Integer.parseInt(cantBebidas.getText());
            if (n <= 0 || n > 24){
                mostrarMensaje("La cantidad de bebidas no esta dentro del rango (1 - 24)",cantBebidas);
                return false;
            }
        }catch (NumberFormatException e){
            mostrarMensaje("La cantidad de bebidas debe ser un numero entero",cantBebidas);
            return false;
        }
        try {
            int n = Integer.parseInt(txtCantML.getText());
            if (n <= 0 || n > 6500){
                mostrarMensaje("El militraje de la bebida por unidad no esta dentro del rango (1 - 6500)",txtCantML);
                return false;
            }
        }catch (NumberFormatException e){
            mostrarMensaje("El militraje de la bebida por unidad debe ser un numero entero",txtCantML);
            return false;
        }
        try {
            double n = Double.parseDouble(txtCantSodio.getText());
            if (n < 0){
                mostrarMensaje("La cantidad de sodio no puede ser menor que 0",txtCantSodio);
                return false;
            }
        }catch (NumberFormatException e){
            mostrarMensaje("La cantidad de sodio debe ser un numero decimal",txtCantSodio);
            return false;
        }
        try {
            double n = Double.parseDouble(txtCantCalorias.getText());
            if (n < 0){
                mostrarMensaje("La cantidad de calorias no puede ser menor que 0",txtCantCalorias);
                return false;
            }
        }catch (NumberFormatException e){
            mostrarMensaje("La cantidad de calorias debe ser un numero decimal",txtCantCalorias);
            return false;
        }
        if(cboEstado.getSelectionModel().getSelectedItem() == null){
            mostrarMensaje("Debes seleccionar un estado para el lote",cboEstado);
            return false;
        }
        if(cboTipoBebida.getSelectionModel().getSelectedItem().equals("Alcohol")){
            if(cboTipoAlcohol.getSelectionModel().getSelectedItem() == null){
                mostrarMensaje("Debes seleccionar un tipo de Alcohol para la Bebida Alcoholica",cboTipoAlcohol);
                return false;
            }
            try {
                double n = Double.parseDouble(txtPorcentajeAlcohol.getText());
                if (n < 0 || n > 100){
                    mostrarMensaje("El porcentaje de Alcohol debe ser dentro del rango (0-100)",txtPorcentajeAlcohol);
                    return false;
                }
            }catch (NumberFormatException e){
                mostrarMensaje("El porcentaje de Alcohol debe ser un numero decimal",txtPorcentajeAlcohol);
                return false;
            }
        }
        if (cboTipoBebida.getSelectionModel().getSelectedItem().equals("Fantasía")){
            if(txtSabor.getText() == null || txtSabor.getText().isEmpty()){
                mostrarMensaje("El sabor no puede estar vacio ",txtSabor);
                return false;
            }
            if(dateVencimiento.getValue() == null){
                mostrarMensaje("La fecha de vencimiento no puede estar vacia",dateVencimiento);
                return false;
            }
        }
        return true;
    }
    public void mostrarMensaje(String mensaje,Control control){
        lblMensajeBebidas.setText(mensaje);
        control.requestFocus();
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
        btnEditar.setDisable(true);
        btnAsignar.setDisable(true);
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
        txtLote.setPromptText(String.valueOf(seleccionada.getLote()));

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
        if(!seleccionada.getEstado().equals("En bodega")){
            lblMensajeBebidas.setText("Seleccione una bebida la cual este EN BODEGA.");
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
            distController.stage = stage;
            stage.showAndWait();
            actualizarTabla();
        }catch (IOException e){
            lblMensajeBebidas.setText("Error al abrir la ventana: " + e.getMessage());
        }
    }

    public void onDespachar(){
        List<Bebida> bebidasDespachables = new ArrayList<>();
        List<Bebida> tempList = new ArrayList<>();
        tempList.addAll(tblBebidas.getItems());
        for (Bebida bebida : tempList) {
            if(bebida.getEstado().equals("Listo para reparto")){
                bebidasDespachables.add(bebida);
                bebida.setEstado("En reparto");
                bebidaDao.actualizarBebida(bebida);
                terminarEntrega(bebida);
            }
        }
        if(bebidasDespachables.isEmpty()){
            lblMensajeBebidas.setText("Ninguna bebida pudo ser despachada");
        } else if (bebidasDespachables.size() == 1) {
            lblMensajeBebidas.setText("Se despacho 1 bebida");
        }else {
            lblMensajeBebidas.setText("Se despacharon "+ bebidasDespachables.size()+" bebidas");
        }
        actualizarTabla();
    }

    public void terminarEntrega(Bebida bebida){
        Random random = new Random();
        int tiempoEntrega = random.nextInt(11)+5;
        if(bebida instanceof BebidaAlcoholica bebidaAlcoholica && bebida.getEstado().equals("En reparto")){
            bebida.setEstado("Fiscalizando");
            bebidaDao.actualizarBebida(bebida);
            actualizarTabla();
            PauseTransition espera = new PauseTransition(Duration.seconds(tiempoEntrega));
            espera.setOnFinished(event ->  terminarEntrega(bebida));
            espera.play();
            return;
        } else {
            bebida.setEstado("Entregado");
            PauseTransition espera = new PauseTransition(Duration.seconds(tiempoEntrega));
            espera.setOnFinished(event -> {bebidaDao.actualizarBebida(bebida);
                                                        actualizarTabla();});
            espera.play();
            return;
        }


    }

    public void onEliminarOrCancelar(){
        btnEditar.setDisable(false);
        btnAsignar.setDisable(false);
        if (seleccionada != null){
            btnEliminarOrCancelar.setText("Eliminar");
            btnEliminarOrCancelar.setStyle("");
            btnRegistrar.setText("Registrar");
            btnRegistrar.setStyle("");
            vaciarTabla();
            seleccionada = null;
            return;
        }
        else {
            Bebida bebidaEliminar = tblBebidas.getSelectionModel().getSelectedItem();
            if(bebidaEliminar != null){
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                        "Desea eliminar el lote " + bebidaEliminar.getLote() + "?", ButtonType.YES,ButtonType.NO);
                alert.setTitle("Eliminar Lote");
                alert.setHeaderText(null);
                ButtonType respuesta = alert.showAndWait().get();
                if (respuesta == ButtonType.YES){
                    bebidaDao.eliminarBebida(bebidaEliminar.getLote());
                    actualizarTabla();
                }
            }
            else {
                lblMensajeBebidas.setText("Debes seleccionar una bebida del listado para poder borrarlo de la base de datos");
            }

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
