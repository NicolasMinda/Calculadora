package ec.edu.espoch.calculadoras.model.data;

import ec.edu.espoch.calculadoras.model.access.InterCalculadora;
import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public class Calculadoras implements InterCalculadora {

    @Override
    public double sumar(Calculadora calculadora) {
        return calculadora.getNumero1() + calculadora.getNumero2();
    }

    @Override
    public double restar(Calculadora calculadora) {
        return calculadora.getNumero1() - calculadora.getNumero2();
    }

    @Override
    public double multiplicar(Calculadora calculadora) {
        return calculadora.getNumero1() * calculadora.getNumero2();
    }

    @Override
    public double dividir(Calculadora calculadora) {
        if (calculadora.getNumero2() == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }

        return calculadora.getNumero1() / calculadora.getNumero2();
    }
}