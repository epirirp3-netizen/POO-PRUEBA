package GettersAndSetters;

public class Factura {

    private String codigoFactura;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public Factura(String codigoFactura,
            String descripcion,
            int cantidad,
            double precioUnitario) {

        this.codigoFactura = codigoFactura;
        this.descripcion = descripcion;
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
    }

    public String getCodigoFactura() {
        return codigoFactura;
    }

    public void setCodigoFactura(String codigoFactura) {
        this.codigoFactura = codigoFactura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            System.out.println(
                    "Error: la cantidad debe ser mayor que cero."
            );
            this.cantidad = 1;
        }
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario > 0) {
            this.precioUnitario = precioUnitario;
        } else {
            System.out.println(
                    "Error: el precio unitario debe ser mayor que cero."
            );
            this.precioUnitario = 1;
        }
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public void mostrarFactura() {
        System.out.println("Codigo de factura: " + getCodigoFactura());
        System.out.println("Descripcion: " + getDescripcion());
        System.out.println("Cantidad: " + getCantidad());

        System.out.printf(
                "Precio unitario: $%.2f%n",
                getPrecioUnitario()
        );

        System.out.printf(
                "Total: $%.2f%n",
                calcularTotal()
        );
    }
}
