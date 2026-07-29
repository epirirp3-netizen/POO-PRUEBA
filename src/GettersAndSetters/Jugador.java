package GettersAndSetters;

public class Jugador {

    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public Jugador(String nombre, int puntajeActual, int puntajeMaximo) {
        this.nombre = nombre;
        setPuntajeActual(puntajeActual);

        if (puntajeMaximo >= 0) {
            this.puntajeMaximo = puntajeMaximo;
        } else {
            System.out.println(
                    "Error: el puntaje máximo no puede ser negativo."
            );
            this.puntajeMaximo = 0;
        }

        if (this.puntajeActual > this.puntajeMaximo) {
            this.puntajeMaximo = this.puntajeActual;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntajeActual() {
        return puntajeActual;
    }

    public void setPuntajeActual(int puntajeActual) {
        if (puntajeActual >= 0) {
            this.puntajeActual = puntajeActual;
        } else {
            System.out.println(
                    "Error: el puntaje actual no puede ser negativo."
            );
            this.puntajeActual = 0;
        }
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {

        if (nuevoPuntaje < 0) {
            System.out.println(
                    "Error: el nuevo puntaje no puede ser negativo."
            );
            return;
        }

        puntajeActual = nuevoPuntaje;

        if (nuevoPuntaje > puntajeMaximo) {
            puntajeMaximo = nuevoPuntaje;

            System.out.println(
                    "Nuevo puntaje maximo registrado!"
            );
        } else {
            System.out.println(
                    "Puntaje actualizado, pero no superó el maximo."
            );
        }
    }

    public void mostrarJugador() {
        System.out.println("Jugador: " + getNombre());
        System.out.println("Puntaje actual: " + getPuntajeActual());
        System.out.println("Puntaje maximo: " + getPuntajeMaximo());
    }
}
