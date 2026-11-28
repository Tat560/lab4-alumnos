package edu.ufg.lab4;

import java.io.IOException;
import java.util.Scanner;

/**
 * Menú principal de la aplicación de consola.
 */
public class Main {

    private static final String ARCHIVO_POR_DEFECTO = "Alumnos.xlsx";

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        Scanner teclado = new Scanner(System.in);
        GestionAlumnos gestion = new GestionAlumnos();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(teclado);

            switch (opcion) {
                case 1:
                    importar(teclado, gestion);
                    break;
                case 2:
                    if (hayDatos(gestion)) {
                        gestion.mostrar("ESTUDIANTES IMPORTADOS");
                    }
                    break;
                case 3:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_CARNET,
                                "ORDENADO POR CARNET (ascendente)");
                    }
                    break;
                case 4:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_APELLIDO,
                                "ORDENADO POR APELLIDO (ascendente)");
                    }
                    break;
                case 5:
                    if (hayDatos(gestion)) {
                        gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC,
                                "ORDENADO POR PROMEDIO (descendente)");
                    }
                    break;
                case 6:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida. Elija un número del 1 al 6.");
            }
        } while (opcion != 6);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== GESTIÓN DE ALUMNOS =====");
        System.out.println("1. Importar estudiantes desde Excel");
        System.out.println("2. Mostrar estudiantes importados");
        System.out.println("3. Ordenar por carnet (ascendente)");
        System.out.println("4. Ordenar por apellido (ascendente)");
        System.out.println("5. Ordenar por promedio (descendente)");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion(Scanner teclado) {
        String linea = teclado.nextLine().trim();
        try {
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void importar(Scanner teclado, GestionAlumnos gestion) {
        System.out.print("Ruta del archivo (Enter = " + ARCHIVO_POR_DEFECTO + "): ");
        String ruta = teclado.nextLine().trim();
        // Si el usuario presiona Enter sin escribir ruta, usa el archivo predeterminado
        if (ruta.isEmpty()) {
            ruta = ARCHIVO_POR_DEFECTO;
        }
        try {
            int total = gestion.importar(ruta);
            System.out.println("Importación exitosa: " + total + " alumnos creados.");
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo '" + ruta + "': " + e.getMessage());
        }
    }

    private static boolean hayDatos(GestionAlumnos gestion) {
        // Comprueba si hay alumnos cargados antes de intentar mostrar u ordenar
        if (gestion.estaVacia()) {
            System.out.println("Primero debe importar los estudiantes (opción 1).");
            return false;
        }
        return true;
    }
}
