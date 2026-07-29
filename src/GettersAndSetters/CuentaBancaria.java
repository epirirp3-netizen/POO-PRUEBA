package GettersAndSetters;

public class CuentaBancaria {

    private String titular;
    private double saldo;
    private int pin;

    public CuentaBancaria(String titular, double saldo, int pin) {
        this.titular = titular;
        setSaldo(saldo);
        this.pin = pin;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println(
                    "Error: el saldo inicial no puede ser negativo."
            );
            this.saldo = 0;
        }
    }

    public void retirar(double monto, int pinIngresado) {

        if (pinIngresado != pin) {
            System.out.println(
                    "Retiro rechazado: el PIN ingresado es incorrecto."
            );
        } else if (monto <= 0) {
            System.out.println(
                    "Retiro rechazado: el monto debe ser mayor que cero."
            );
        } else if (monto > saldo) {
            System.out.println(
                    "Retiro rechazado: saldo insuficiente."
            );
        } else {
            saldo = saldo - monto;

            System.out.printf(
                    "Retiro realizado correctamente: Q%.2f%n",
                    monto
            );
        }
    }

    public void mostrarCuenta() {
        System.out.println("Titular: " + getTitular());
        System.out.printf("Saldo disponible: Q%.2f%n", getSaldo());
    }
}
