package edu.ufg.lab4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Administra la colección ArrayList<Alumno> y las operaciones de consulta.
 */
public class GestionAlumnos {

    // Lista dinámica que almacena los alumnos cargados desde el archivo
    private ArrayList<Alumno> Alumnos = new ArrayList<>();
    private final ExcelReader lector = new ExcelReader();

    public int importar(String ruta) throws IOException {
        Alumnos = lector.leer(ruta);
        return Alumnos.size();
    }

    public boolean estaVacia() {
        return Alumnos.isEmpty();
    }

    //Mostramos los datos de 
    public void mostrar(String titulo) {
        System.out.println();
        System.out.println("=== " + titulo + " (" + Alumnos.size() + " registros) ===");
        System.out.println(String.format("%-12s | %-12s | %-12s | %3s | %-28s | %5s | %s",
                "CARNET", "NOMBRE", "APELLIDO", "EDAD", "CARRERA", "PROM.", "INGRESO"));
        System.out.println("-".repeat(100));
        for (Alumno a : Alumnos) {
            System.out.println(a);
        }
    }

    public void ordenar(Comparator<Alumno> criterio, String titulo) {
        Ordenamiento.seleccion(Alumnos, criterio);
        mostrar(titulo);
    }
}
