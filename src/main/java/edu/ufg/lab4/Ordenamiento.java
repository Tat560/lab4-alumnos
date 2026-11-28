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
// Recorre hasta n - 2 porque el último elemento queda ubicado por descarte
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
// Busca el índice del elemento mínimo en el subarreglo restante [i + 1, n - 1]
            for (int j = i + 1; j < n; j++) {
                if (criterio.compare(lista.get(j), lista.get(indiceMenor)) < 0) {
                    indiceMenor = j;
                }
            }
// Intercambia solo si se encontró un elemento menor en una posición posterior
            if (indiceMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temporal);
            }
        }
    }
}
