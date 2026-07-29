package GettersAndSetters;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" EJERCICIO 1: PERSONA ENCAPSULADA");
        System.out.println("======================================");

        Persona persona1 = new Persona(
                "Erick",
                "Pirir",
                25
        );

        System.out.println("\nDatos iniciales");
        System.out.println("----------------------");
        persona1.mostrar();

        System.out.println("\nDatos obtenidos con getters");
        System.out.println("----------------------");
        System.out.println("Nombre: " + persona1.getNombre());
        System.out.println("Apellido: " + persona1.getApellido());
        System.out.println("Edad: " + persona1.getEdad());

        System.out.println("\nModificación con setters");
        System.out.println("----------------------");

        persona1.setNombre("Samuel");
        persona1.setApellido("Gómez");
        persona1.setEdad(30);

        persona1.mostrar();

        System.out.println("\nPrueba con edad negativa");
        System.out.println("----------------------");

        persona1.setEdad(-10);

        System.out.println(
                "Edad almacenada: " + persona1.getEdad()
        );

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 1");
        System.out.println("======================================");

        // ========================================
// EJERCICIO 2: PRODUCTO
// ========================================
        System.out.println("\n======================================");
        System.out.println(" EJERCICIO 2: PRODUCTO CON VALIDACIONES");
        System.out.println("======================================");

        Producto producto1 = new Producto(
                "P001",
                "Teclado mecanico",
                350.00,
                10
        );

        System.out.println("\nDatos iniciales del producto");
        System.out.println("----------------------");
        producto1.mostrar();

        System.out.println("\nVenta de 3 unidades");
        System.out.println("----------------------");
        producto1.vender(3);
        producto1.mostrar();

        System.out.println("\nIntento de vender 10 unidades");
        System.out.println("----------------------");
        producto1.vender(10);
        producto1.mostrar();

        System.out.println("\nPrueba con precio invalido");
        System.out.println("----------------------");
        producto1.setPrecio(-200);
        System.out.printf(
                "Precio almacenado: $%.2f%n",
                producto1.getPrecio()
        );

        System.out.println("\nPrueba con stock negativo");
        System.out.println("----------------------");
        producto1.setStock(-5);
        System.out.println(
                "Stock almacenado: " + producto1.getStock()
        );

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 2");
        System.out.println("======================================");

// ========================================
// EJERCICIO 3: CUENTA CON PIN
// ========================================
        System.out.println("\n======================================");
        System.out.println("     EJERCICIO 3: CUENTA CON PIN");
        System.out.println("======================================");

        CuentaBancaria cuenta1 = new CuentaBancaria(
                "Samuel Pirir",
                1500.00,
                1234
        );

        System.out.println("\nEstado inicial de la cuenta");
        System.out.println("----------------------");
        cuenta1.mostrarCuenta();

        System.out.println("\nIntento con PIN incorrecto");
        System.out.println("----------------------");
        cuenta1.retirar(300.00, 9999);
        cuenta1.mostrarCuenta();

        System.out.println("\nIntento con PIN correcto");
        System.out.println("----------------------");
        cuenta1.retirar(300.00, 1234);
        cuenta1.mostrarCuenta();

        System.out.println("\nIntento de retirar mas del saldo");
        System.out.println("----------------------");
        cuenta1.retirar(2000.00, 1234);
        cuenta1.mostrarCuenta();

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 3");
        System.out.println("======================================");

        // ========================================
// EJERCICIO 4: CURSO Y CALIFICACIONES
// ========================================
        System.out.println("\n======================================");
        System.out.println(" EJERCICIO 4: CURSO Y CALIFICACIONES");
        System.out.println("======================================");

        Curso curso1 = new Curso(
                "Programacion II",
                75,
                80,
                90
        );

        Curso curso2 = new Curso(
                "Matematica",
                45,
                55,
                60
        );

        System.out.println("\nCurso 1");
        System.out.println("----------------------");
        curso1.mostrarCurso();

        System.out.println("\nCurso 2");
        System.out.println("----------------------");
        curso2.mostrarCurso();

        System.out.println("\nPrueba con nota invalida");
        System.out.println("----------------------");

        curso2.setNota1(120);

        System.out.println(
                "Nota almacenada: " + curso2.getNota1()
        );

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 4");
        System.out.println("======================================");

        // ========================================
// EJERCICIO 5: ESTUDIANTE Y BECA
// ========================================
        System.out.println("\n======================================");
        System.out.println("    EJERCICIO 5: ESTUDIANTE Y BECA");
        System.out.println("======================================");

        Estudiante estudiante1 = new Estudiante(
                "2026001",
                "Erick Pirir",
                90
        );

        Estudiante estudiante2 = new Estudiante(
                "2026002",
                "Samuel Lopez",
                78
        );

        System.out.println("\nEstudiante 1");
        System.out.println("----------------------");
        estudiante1.mostrarEstudiante();

        System.out.println("\nEstudiante 2");
        System.out.println("----------------------");
        estudiante2.mostrarEstudiante();

        System.out.println("\nPrueba con promedio invalido");
        System.out.println("----------------------");

        estudiante2.setPromedio(150);

        System.out.println(
                "Promedio almacenado: " + estudiante2.getPromedio()
        );

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 5");
        System.out.println("======================================");

        // ========================================
// EJERCICIO 6: TERMÓMETRO INTELIGENTE
// ========================================
        System.out.println("\n======================================");
        System.out.println(" EJERCICIO 6: TERMOMETRO INTELIGENTE");
        System.out.println("======================================");

        Termometro termometro1 = new Termometro(25);

        System.out.println("\nTemperatura inicial");
        System.out.println("----------------------");
        termometro1.mostrarTemperatura();

        System.out.println("\nCambio de temperatura");
        System.out.println("----------------------");

        termometro1.setCelsius(100);
        termometro1.mostrarTemperatura();

        System.out.println("\nPrueba con temperatura invalida");
        System.out.println("----------------------");

        termometro1.setCelsius(-300);
        termometro1.mostrarTemperatura();

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 6");
        System.out.println("======================================");

        // ========================================
// EJERCICIO 7: RELOJ CON FORMATO
// ========================================
        System.out.println("\n======================================");
        System.out.println("    EJERCICIO 7: RELOJ CON FORMATO");
        System.out.println("======================================");

        Reloj reloj1 = new Reloj(8, 5, 9);

        System.out.println("\nHora inicial");
        System.out.println("----------------------");
        System.out.println("Hora: " + reloj1.mostrarHora());

        System.out.println("\nCambio de hora");
        System.out.println("----------------------");

        reloj1.setHora(14);
        reloj1.setMinuto(30);
        reloj1.setSegundo(45);

        System.out.println("Hora: " + reloj1.mostrarHora());

        System.out.println("\nPrueba con valores invalidos");
        System.out.println("----------------------");

        reloj1.setHora(25);
        reloj1.setMinuto(70);
        reloj1.setSegundo(-5);

        System.out.println(
                "Hora almacenada: " + reloj1.mostrarHora()
        );

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 7");
        System.out.println("======================================");

// ========================================
// EJERCICIO 8: CONTACTO CON TELÉFONO
// ========================================
        System.out.println("\n======================================");
        System.out.println(" EJERCICIO 8: CONTACTO CON TELEFONO");
        System.out.println("======================================");

        Contacto contacto1 = new Contacto(
                "Erick Pirir",
                "55551234",
                "erick@gmail.com"
        );

        System.out.println("\nContacto valido");
        System.out.println("----------------------");
        contacto1.mostrarContacto();

        System.out.println("\nPrueba con telefono invalido");
        System.out.println("----------------------");

        contacto1.setTelefono("12345");
        System.out.println(
                "Telefono almacenado: " + contacto1.getTelefono()
        );

        System.out.println("\nPrueba con correo invalido");
        System.out.println("----------------------");

        contacto1.setEmail("samuelgmail.com");
        System.out.println(
                "Correo almacenado: " + contacto1.getEmail()
        );

        System.out.println("\nModificacion con datos validos");
        System.out.println("----------------------");

        contacto1.setTelefono("41234567");
        contacto1.setEmail("samuel@correo.com");

        contacto1.mostrarContacto();

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 8");
        System.out.println("======================================");

// ========================================
// EJERCICIO 9: JUGADOR Y PUNTAJE MÁXIMO
// ========================================
        System.out.println("\n======================================");
        System.out.println(" EJERCICIO 9: JUGADOR Y PUNTAJE MÁXIMO");
        System.out.println("======================================");

        Jugador jugador1 = new Jugador(
                "Erick",
                500,
                1000
        );

        System.out.println("\nDatos iniciales");
        System.out.println("----------------------");
        jugador1.mostrarJugador();

        System.out.println("\nNuevo puntaje menor al maximo");
        System.out.println("----------------------");

        jugador1.actualizarPuntaje(800);
        jugador1.mostrarJugador();

        System.out.println("\nNuevo puntaje mayor al maximo");
        System.out.println("----------------------");

        jugador1.actualizarPuntaje(1500);
        jugador1.mostrarJugador();

        System.out.println("\nPrueba con puntaje negativo");
        System.out.println("----------------------");

        jugador1.actualizarPuntaje(-100);
        jugador1.mostrarJugador();

        System.out.println("\n======================================");
        System.out.println("       FIN DEL EJERCICIO 9");
        System.out.println("======================================");

// ========================================
// EJERCICIO 10: FACTURA CON TOTAL
// ========================================
        System.out.println("\n======================================");
        System.out.println("    EJERCICIO 10: FACTURA CON TOTAL");
        System.out.println("======================================");

        Factura factura1 = new Factura(
                "FAC-001",
                "Monitor de computadora",
                3,
                250.00
        );

        System.out.println("\nDatos iniciales de la factura");
        System.out.println("----------------------");
        factura1.mostrarFactura();

        System.out.println("\nModificacion con valores validos");
        System.out.println("----------------------");

        factura1.setCantidad(5);
        factura1.setPrecioUnitario(300.00);

        factura1.mostrarFactura();

        System.out.println("\nPrueba con cantidad invalida");
        System.out.println("----------------------");

        factura1.setCantidad(0);

        System.out.println(
                "Cantidad almacenada: " + factura1.getCantidad()
        );

        System.out.println("\nPrueba con precio invalido");
        System.out.println("----------------------");

        factura1.setPrecioUnitario(-50);

        System.out.printf(
                "Precio almacenado: $%.2f%n",
                factura1.getPrecioUnitario()
        );

        System.out.println("\nFactura despues de las validaciones");
        System.out.println("----------------------");
        factura1.mostrarFactura();

        System.out.println("\n======================================");
        System.out.println("      FIN DEL EJERCICIO 10");
        System.out.println("======================================");
    }

}
