package ec.edu.espoch.calculadoras.controller.interfaces;

import ec.edu.espoch.calculadoras.controller.model.ControllerModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class InterfaceCalculadoraController {

    private ControllerModel controllerModel;

    @FXML
    private TextField txtNumeroUno;

    @FXML
    private TextField txtNumeroDos;

    @FXML
    private Label lblResultado;

    @FXML
    private void initialize() {
        controllerModel = new ControllerModel(this);
    }

    @FXML
    private void sumarNumeros() {
        controllerModel.controlador("sumar");
    }

    @FXML
    private void restarNumeros() {
        controllerModel.controlador("restar");
    }

    @FXML
    private void multiplicarNumeros() {
        controllerModel.controlador("multiplicar");
    }

    @FXML
    private void dividirNumeros() {
        controllerModel.controlador("dividir");
    }

    // --- NUEVO MÉTODO PARA EL BOTÓN LIMPIAR ---
    @FXML
    private void limpiarCampos() {
        txtNumeroUno.setText("");
        txtNumeroDos.setText("");
        lblResultado.setText("Tu Resultado Es : ");
        cambiarEstilo("result-label"); // Regresa al color verde por defecto
        txtNumeroUno.requestFocus();   // Pone el cursor en la primera caja
    }

    public String getNumero1() {
        return txtNumeroUno.getText();
    }

    public String getNumero2() {
        return txtNumeroDos.getText();
    }

    private void cambiarEstilo(String claseCss) {
        lblResultado.getStyleClass().removeAll("result-label", "error-label");
        lblResultado.getStyleClass().add(claseCss);
    }

    public void mostrar(double resultado) {
        cambiarEstilo("result-label"); 
        lblResultado.setText("Tu Resultado Es : " + resultado);
    }

    public void mostrarerror() {
        cambiarEstilo("error-label"); 
        lblResultado.setText("Error de datos");
    }

    public void mostrarMensaje(String mensaje) {
        cambiarEstilo("error-label"); 
        lblResultado.setText(mensaje);
    }
}
