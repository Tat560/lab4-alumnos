package edu.ufg.lab4;

import java.util.Comparator;

/**
 * Criterios de comparación para ordenar objetos Alumno.
 */
public class ComparadoresAlumno {

    private ComparadoresAlumno() {
    }

    /** Carnet ascendente. */
    public static final Comparator<Alumno> POR_CARNET = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            return a.getCarnet().compareToIgnoreCase(b.getCarnet());
        }
    };

    /** Apellido ascendente (si empatan, desempata por nombre). */
    public static final Comparator<Alumno> POR_APELLIDO = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            int resultado = a.getApellido().compareToIgnoreCase(b.getApellido());
            if (resultado == 0) {
                resultado = a.getNombre().compareToIgnoreCase(b.getNombre());
            }
            return resultado;
        }
    };

    /** Promedio descendente (el mayor primero). */
    public static final Comparator<Alumno> POR_PROMEDIO_DESC = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno a, Alumno b) {
            return Double.compare(b.getPromedio(), a.getPromedio());
        }
    };
}
