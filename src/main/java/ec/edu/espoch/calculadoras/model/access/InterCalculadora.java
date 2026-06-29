package ec.edu.espoch.calculadoras.model.access;

import ec.edu.espoch.calculadoras.model.objects.Calculadora;

public interface InterCalculadora {

    public double sumar(Calculadora calculadora);

    public double restar(Calculadora calculadora);

    public double multiplicar(Calculadora calculadora);

    public double dividir(Calculadora calculadora);
}