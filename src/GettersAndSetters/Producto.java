package GettersAndSetters;

public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println(
                    "Error: el precio debe ser mayor que cero."
            );
            this.precio = 0;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println(
                    "Error: el stock no puede ser negativo."
            );
            this.stock = 0;
        }
    }

    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println(
                    "Error: la cantidad debe ser mayor que cero."
            );
        } else if (cantidad <= stock) {
            stock = stock - cantidad;
            System.out.println(
                    "Venta realizada. Unidades vendidas: " + cantidad
            );
        } else {
            System.out.println(
                    "Venta rechazada: no hay suficiente stock."
            );
        }
    }

    public void mostrar() {
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.printf("Precio: $%.2f%n", getPrecio());
        System.out.println("Stock disponible: " + getStock());
    }
}
