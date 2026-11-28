package edu.ufg.lab4;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/**
 * Lee un archivo .xlsx con Apache POI y convierte cada fila en un Alumno.
 * Columnas esperadas (fila 1 = encabezados):
 * carnet | nombre | apellido | edad | carrera | promedio | anioIngreso
 */
public class ExcelReader {

    private static final int COLUMNAS = 7;
    private final DataFormatter formatter = new DataFormatter();

    public ArrayList<Alumno> leer(String rutaArchivo) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        try (InputStream in = new FileInputStream(rutaArchivo);
             Workbook libro = new XSSFWorkbook(in)) {

            Sheet hoja = libro.getSheetAt(0);

            // Se empieza en 1 para omitir la fila de encabezados (fila 0)
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null || filaVacia(fila)) {
                    continue;
                }
                try {
                    alumnos.add(convertirFila(fila));
                } catch (IllegalArgumentException e) {
                    System.out.println("  [Aviso] Fila " + (i + 1) + " omitida: " + e.getMessage());
                }
            }
        }
        return alumnos;
    }

    private Alumno convertirFila(Row fila) {
        String carnet = texto(fila, 0);
        String nombre = texto(fila, 1);
        String apellido = texto(fila, 2);
        String carrera = texto(fila, 4);

        if (carnet.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
            throw new IllegalArgumentException("faltan carnet, nombre o apellido");
        }

        int edad = entero(fila, 3, "edad");
        double promedio = decimal(fila, 5, "promedio");
        int anioIngreso = entero(fila, 6, "anioIngreso");

        return new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }

    private String texto(Row fila, int columna) {
        Cell celda = fila.getCell(columna);
        return celda == null ? "" : formatter.formatCellValue(celda).trim();
    }

    private int entero(Row fila, int columna, String campo) {
        String valor = texto(fila, columna);
        try {
            return (int) Math.round(Double.parseDouble(valor.replace(',', '.')));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("valor inválido en '" + campo + "': \"" + valor + "\"");
        }
    }

    private double decimal(Row fila, int columna, String campo) {
        String valor = texto(fila, columna);
        try {
            return Double.parseDouble(valor.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("valor inválido en '" + campo + "': \"" + valor + "\"");
        }
    }

    private boolean filaVacia(Row fila) {
        for (int c = 0; c < COLUMNAS; c++) {
            if (!texto(fila, c).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
