package Encapsulacion;

public class Calculadora {

    public double sumar(double numero1, double numero2) {
        return numero1 + numero2;
    }

    public double restar(double numero1, double numero2) {
        return numero1 - numero2;
    }

    public double multiplicar(double numero1, double numero2) {
        return numero1 * numero2;
    }

    public double dividir(double numero1, double numero2) {

        if (numero2 == 0) {
            System.out.println("Error: no se puede dividir entre cero.");
            return 0;
        }

        return numero1 / numero2;
    }
}