package GettersAndSetters;

public class Contacto {

    private String nombre;
    private String telefono;
    private String email;

    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        setTelefono(telefono);
        setEmail(email);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {

        if (telefono != null && telefono.matches("\\d{8}")) {
            this.telefono = telefono;
        } else {
            System.out.println(
                    "Error: el telefono debe tener exactamente 8 digitos."
            );

            this.telefono = "00000000";
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println(
                    "Error: el correo electronico debe contener @."
            );

            this.email = "correo@invalido.com";
        }
    }

    public void mostrarContacto() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Telefono: " + getTelefono());
        System.out.println("Correo electronico: " + getEmail());
    }
}
