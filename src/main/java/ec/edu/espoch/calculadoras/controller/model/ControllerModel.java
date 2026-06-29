package ec.edu.espoch.calculadoras.controller.model;

import ec.edu.espoch.calculadoras.controller.interfaces.InterfaceCalculadoraController;
import ec.edu.espoch.calculadoras.model.access.InterCalculadora;
import ec.edu.espoch.calculadoras.model.data.Calculadoras;
import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public class ControllerModel {

    private Calculadora calculadora;
    private InterfaceCalculadoraController controllerInterface;
    private InterCalculadora metodosCalcu = new Calculadoras();

    public ControllerModel(InterfaceCalculadoraController controllerInterface) {
        calculadora = new Calculadora();
        this.controllerInterface = controllerInterface;
    }

    public void controlador(String operacion) {
        try {

            double numero1 = Double.parseDouble(controllerInterface.getNumero1().trim());
            double numero2 = Double.parseDouble(controllerInterface.getNumero2().trim());

            calculadora.setNumero1(numero1);
            calculadora.setNumero2(numero2);

            double resultados = 0;

            switch (operacion) {
                case "sumar":
                    resultados = metodosCalcu.sumar(calculadora);
                    break;

                case "restar":
                    resultados = metodosCalcu.restar(calculadora);
                    break;

                case "multiplicar":
                    resultados = metodosCalcu.multiplicar(calculadora);
                    break;

                case "dividir":
                    resultados = metodosCalcu.dividir(calculadora);
                    break;

                default:
                    controllerInterface.mostrarerror();
                    return;
            }

            controllerInterface.mostrar(resultados);

        } catch (NumberFormatException e) {
            controllerInterface.mostrarerror();

        } catch (ArithmeticException e) {
            controllerInterface.mostrarMensaje(e.getMessage());
        }
    }
}
