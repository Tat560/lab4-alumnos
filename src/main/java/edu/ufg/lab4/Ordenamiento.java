package edu.ufg.lab4;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Implementación manual del algoritmo Selection Sort.
 * No usa Collections.sort ni List.sort.
 */
public class Ordenamiento {

    private Ordenamiento() {
    }

    /**
     * Ordena la lista in situ según el criterio del Comparator.
     * En cada pasada busca el elemento "menor" (según el comparador)
     * del tramo no ordenado y lo intercambia con la posición actual.
     */
    public static void seleccion(ArrayList<Alumno> lista, Comparator<Alumno> criterio) {
        int n = lista.size();

        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;

            for (int j = i + 1; j < n; j++) {
                if (criterio.compare(lista.get(j), lista.get(indiceMenor)) < 0) {
                    indiceMenor = j;
                }
            }

            if (indiceMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temporal);
            }
        }
    }
}
