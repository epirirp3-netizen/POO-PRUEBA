package GettersAndSetters;

public class Estudiante {

    private String carnet;
    private String nombre;
    private double promedio;

    public Estudiante(String carnet, String nombre, double promedio) {
        this.carnet = carnet;
        this.nombre = nombre;
        setPromedio(promedio);
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 100) {
            this.promedio = promedio;
        } else {
            System.out.println(
                    "Error: el promedio debe estar entre 0 y 100."
            );
            this.promedio = 0;
        }
    }

    public boolean esBecado() {
        return promedio >= 85;
    }

    public void mostrarEstudiante() {
        System.out.println("Carnet: " + getCarnet());
        System.out.println("Nombre: " + getNombre());
        System.out.printf("Promedio: %.2f%n", getPromedio());

        if (esBecado()) {
            System.out.println("Estado de beca: Becado");
        } else {
            System.out.println("Estado de beca: No becado");
        }
    }
}
