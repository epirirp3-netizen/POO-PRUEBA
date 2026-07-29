package Encapsulacion;
// Erick Pirir 

public class Main {

    public static void main(String[] args) {

        // ========================================
        // EJERCICIO 1: PERSONA
        // ========================================
        System.out.println("================================");
        System.out.println("       EJERCICIO 1: PERSONA");
        System.out.println("================================");

        Persona persona1 = new Persona("Erick", "Gomez", 25);
        Persona persona2 = new Persona("Samuel", "Lopez", 30);
        Persona persona3 = new Persona("Alexander", "Ramírez", 20);

        System.out.println("\nPersona 1");
        System.out.println("----------------");
        persona1.mostrar();

        System.out.println("\nPersona 2");
        System.out.println("----------------");
        persona2.mostrar();

        System.out.println("\nPersona 3");
        System.out.println("----------------");
        persona3.mostrar();

        // ========================================
        // EJERCICIO 2: RECTÁNGULO
        // ========================================
        System.out.println("\n================================");
        System.out.println("      EJERCICIO 2: RECTANGULO");
        System.out.println("================================");

        Rectangulo rectangulo1 = new Rectangulo(10, 5);
        Rectangulo rectangulo2 = new Rectangulo(8, 7);

        System.out.println("\nRectangulo 1");
        System.out.println("----------------");
        rectangulo1.mostrar();

        System.out.println("\nRectangulo 2");
        System.out.println("----------------");
        rectangulo2.mostrar();

        System.out.println("\nComparacion de areas");
        System.out.println("----------------");

        if (rectangulo1.area() > rectangulo2.area()) {
            System.out.println("El rectangulo 1 tiene mayor area.");
        } else if (rectangulo2.area() > rectangulo1.area()) {
            System.out.println("El rectangulo 2 tiene mayor area.");
        } else {
            System.out.println("Los dos rectangulos tienen la misma area.");
        }
// ========================================
// EJERCICIO 3: PRODUCTO
// ========================================

        System.out.println("\n================================");
        System.out.println("       EJERCICIO 3: PRODUCTO");
        System.out.println("================================");

        Producto producto1 = new Producto(
                "P001",
                "Teclado",
                250.00
        );

        Producto producto2 = new Producto(
                "P002",
                "Monitor",
                1500.00
        );

        System.out.println("\nProducto 1 antes del descuento");
        System.out.println("----------------");
        producto1.mostrar();

        producto1.aplicarDescuento(10);

        System.out.println("\nProducto 1 despues del descuento");
        System.out.println("----------------");
        producto1.mostrar();

        System.out.println("\nProducto 2 antes del descuento");
        System.out.println("----------------");
        producto2.mostrar();

        producto2.aplicarDescuento(15);

        System.out.println("\nProducto 2 despues del descuento");
        System.out.println("----------------");
        producto2.mostrar();

// ========================================
// EJERCICIO 4: CUENTA
// ========================================
        System.out.println("\n================================");
        System.out.println("        EJERCICIO 4: CUENTA");
        System.out.println("================================");

        Cuenta cuenta1 = new Cuenta("Carlos Gomez", 1000.00);

        System.out.println("\nEstado inicial");
        System.out.println("----------------");
        cuenta1.mostrarSaldo();

        System.out.println("\nOperacion 1");
        System.out.println("----------------");
        cuenta1.depositar(500.00);
        cuenta1.mostrarSaldo();

        System.out.println("\nOperacion 2");
        System.out.println("----------------");
        cuenta1.retirar(300.00);
        cuenta1.mostrarSaldo();

        System.out.println("\nOperacion 3");
        System.out.println("----------------");
        cuenta1.retirar(1500.00);
        cuenta1.mostrarSaldo();

        System.out.println("\nOperacion 4");
        System.out.println("----------------");
        cuenta1.depositar(200.00);
        cuenta1.mostrarSaldo();

        System.out.println("\nSaldo final");
        System.out.println("----------------");
        cuenta1.mostrarSaldo();

// ========================================
// EJERCICIO 5: LIBRO
// ========================================
        System.out.println("\n================================");
        System.out.println("        EJERCICIO 5: LIBRO");
        System.out.println("================================");

        Libro libro1 = new Libro(
                "El Principito",
                "Antoine de Saint-Exupery",
                120
        );

        Libro libro2 = new Libro(
                "Cien años de soledad",
                "Gabriel Garcia Marquez",
                471
        );

        Libro libro3 = new Libro(
                "Don Quijote de la Mancha",
                "Miguel de Cervantes",
                863
        );

        System.out.println("\nLibro 1");
        System.out.println("----------------");
        libro1.mostrar();

        System.out.println("\nLibro 2");
        System.out.println("----------------");
        libro2.mostrar();

        System.out.println("\nLibro 3");
        System.out.println("----------------");
        libro3.mostrar();

        System.out.println("\nLibros con mas de 300 paginas");
        System.out.println("----------------");

        if (libro1.esLargo()) {
            System.out.println("- El Principito");
        }

        if (libro2.esLargo()) {
            System.out.println("- Cien años de soledad");
        }

        if (libro3.esLargo()) {
            System.out.println("- Don Quijote de la Mancha");
        }

        // ========================================
// EJERCICIO 6: CALCULADORA
// ========================================
        System.out.println("\n================================");
        System.out.println("     EJERCICIO 6: CALCULADORA");
        System.out.println("================================");

        Calculadora calculadora = new Calculadora();

        double numero1 = 20;
        double numero2 = 5;

        System.out.println("\nNumeros utilizados");
        System.out.println("----------------");
        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);

        System.out.println("\nResultados");
        System.out.println("----------------");
        System.out.println("Suma: " + calculadora.sumar(numero1, numero2));
        System.out.println("Resta: " + calculadora.restar(numero1, numero2));
        System.out.println("Multiplicacion: "
                + calculadora.multiplicar(numero1, numero2));
        System.out.println("Division: "
                + calculadora.dividir(numero1, numero2));

        System.out.println("\nPrueba de division entre cero");
        System.out.println("----------------");
        double resultadoDivisionCero = calculadora.dividir(numero1, 0);
        System.out.println("Resultado: " + resultadoDivisionCero);

        // ========================================
// EJERCICIO 7: FECHA
// ========================================
        System.out.println("\n================================");
        System.out.println("        EJERCICIO 7: FECHA");
        System.out.println("================================");

        Fecha fecha1 = new Fecha(15, 7, 2026);
        Fecha fecha2 = new Fecha(35, 5, 2026);
        Fecha fecha3 = new Fecha(20, 15, 2026);

        System.out.println("\nFecha 1");
        System.out.println("----------------");
        fecha1.mostrar();

        System.out.println("\nFecha 2");
        System.out.println("----------------");
        fecha2.mostrar();

        System.out.println("\nFecha 3");
        System.out.println("----------------");
        fecha3.mostrar();

        System.out.println("\n================================");
        System.out.println("        FIN Erick Pirir ");
        System.out.println("================================");
    }
}
