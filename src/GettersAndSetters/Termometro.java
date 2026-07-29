package GettersAndSetters;

public class Termometro {

    private double celsius;

    public Termometro(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double temperatura) {
        if (temperatura >= -273.15) {
            this.celsius = temperatura;
        } else {
            System.out.println(
                    "Error: la temperatura no puede ser menor "
                    + "a -273.15 C."
            );

            this.celsius = -273.15;
        }
    }

    public double getFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public void mostrarTemperatura() {
        System.out.printf(
                "Temperatura Celsius: %.2f C%n",
                getCelsius()
        );

        System.out.printf(
                "Temperatura Fahrenheit: %.2f F%n",
                getFahrenheit()
        );
    }
}
