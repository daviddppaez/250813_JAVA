package MIERCOLES_JAVA;
import java.util.Scanner;

public class ActividadControlFlow {
    public static void EjercicioUno() {
        // Llamado al Scanner
        Scanner scan = new Scanner(System.in);

        // Solicitud de Datos
        System.out.println("Facturación de Supermercado");
        System.out.println("Ingrese el total de la compra");
        double gnTotal = scan.nextDouble();
        scan.nextLine();
        System.out.println("Ingrese la cantidad de productos seleccionados");
        int gnCantidad = scan.nextInt();
        scan.nextLine();
        System.out.println("Confirmar membresía (true/false)");
        boolean gnMembresia = scan.nextBoolean();
        double gnDescuentoCantidad;
        double gnDescuentoMembresia;

        // Descuento por Cantidad
        if (gnCantidad >= 10) {
            gnDescuentoCantidad = gnTotal * 0.05;
            System.out.println("Descuento por cantidad: " + gnDescuentoCantidad);
        } else {
            gnDescuentoCantidad = 0;
        }

        // Descuento por Membresia
        if (gnMembresia) {
            gnDescuentoMembresia = gnTotal * 0.1;
            System.out.println("Descuento por membresía: " + gnDescuentoMembresia);
        } else {
            gnDescuentoMembresia = 0;
        }

        // Visual al usuario
        gnTotal = gnTotal - gnDescuentoCantidad - gnDescuentoMembresia;
        System.out.println("Total real: " + gnTotal);
    }

    public static void EjercicioDos() {
        // Llamado al Scanner
        Scanner scan = new Scanner(System.in);

        // Solicitud de Datos
        System.out.println("Bienvenid@ a la veterinaria");
        System.out.println("Ingrese tipo de animal (perro, gato, ave, otro)");
        String gnTipo = scan.nextLine();
        System.out.println("Ingrese la edad del animal");
        int gnEdad = scan.nextInt();
        scan.nextLine();

        // Determinar Veterinario
        String gnVeterinario;
        switch (gnTipo) {
            case "perro":
                gnVeterinario = "Fred, Especialista en perros";
                break;
            case "gato":
                gnVeterinario = "Amelia, Especialista en gatos";
                break;
            case "ave":
                gnVeterinario = "Parker, Especialista en aves";
                break;
            case "otro":
                gnVeterinario = "David, Especialista en varios animales";
                break;
            default:
                gnVeterinario = "No aplica, valor errado";
        }

        // Determinar vacuna por edad
        String gnVacuna;
        if (gnEdad > 5) {
            if (gnTipo.equals("perro") || gnTipo.equals("gato")) {
                gnVacuna = "Se recomienda una vacuna adicional para la mascota";
            }
            else {
                gnVacuna = "No hay recomendaciones";
            }
        } else {
            gnVacuna = "No hay recomendaciones";
        }

        // Visual al usuario
        System.out.println("Veterinario asignado: " + gnVeterinario);
        System.out.println("Recomendaciones: " + gnVacuna);
    }

    public static void EjercicioTres() {
        // Llamado al Scanner
        Scanner scan = new Scanner(System.in);

        // Solicitud de Datos
        System.out.println("Ingrese tipo de vehiculo (auto, moto, bicicleta)");
        String gnVehiculo = scan.nextLine();
        System.out.println("Ingrese la hora (0-23)");
        int gnHora = scan.nextInt();
        scan.nextLine();

        // Verificación de coste
        // En el ejercicio no nos pide determinar valores de costo ni tampoco hora de salida
        // Por lo que solo se le mostrará al usuario si tiene que pagar recargo
        // Visual del usuario
        if (gnHora == 0 || (gnHora >= 20 && gnHora <= 23)) {
            System.out.println("Recargo del 20%");
        } else if (gnHora >= 1 && gnHora <= 19) {
            System.out.println("Tarifa normal");
        } else {
            System.out.println("Hora no válida. Debe ser entre 0 y 23.");
        }

        }

    public static void EjercicioCuatro() {
        // Llamado al Scanner
        Scanner scan = new Scanner(System.in);

        // Solicitud de Datos
        System.out.println("Tienda de Ropa");
        System.out.println("Ingrese artículo a comprar (camisa, pantalon, chaqueta");
        String gnArticulo = scan.nextLine();
        System.out.println("Ingrese la cantidad a comprar");
        int gnCantidad = scan.nextInt();
        scan.nextLine();
        double gnPrecio;
        switch (gnArticulo) {
            case "camisa":
                gnPrecio = 12.99;
                break;
            case "pantalon":
                gnPrecio = 19.99;
                break;
            case "chaqueta":
                gnPrecio = 26.99;
                break;
            default:
                gnPrecio = 0;
        }
        double gnDescuentoCantidad;

        // Descuento por Cantidad
        if (gnCantidad > 5) {
            gnDescuentoCantidad = (gnPrecio * 0.15) * gnCantidad;
            System.out.println("Descuento por cantidad: " + gnDescuentoCantidad);
        } else {
            gnDescuentoCantidad = 0;
        }

        // Visual al usuario
        gnPrecio = (gnPrecio * gnCantidad) - gnDescuentoCantidad ;
        System.out.println("Total real: " + gnPrecio);
    }

    }
