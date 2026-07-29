package Encapsulacion;

public class Producto {

    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public void aplicarDescuento(double porcentaje) {

        if (porcentaje > 0 && porcentaje <= 100) {
            double descuento = precio * porcentaje / 100;
            precio = precio - descuento;

            System.out.println("Descuento aplicado: " + porcentaje + "%");
        } else {
            System.out.println("El porcentaje de descuento no es valido.");
        }
    }

    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.printf("Precio: Q%.2f%n", precio);
    }
}