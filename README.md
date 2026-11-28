# Laboratorio 4 – POO y Estructuras de Datos (UFG)

Aplicación de consola en Java + Maven que importa estudiantes desde un Excel (.xlsx) con Apache POI,
los guarda en un `ArrayList<Alumno>` y los ordena con **Selection Sort** manual usando `Comparator`.

## Requisitos
- JDK 17 o superior
- Apache Maven 3.8+ (o Apache NetBeans, que ya lo incluye)

## Estructura
| Clase | Función |
|---|---|
| `Alumno` | Datos del estudiante (carnet, nombre, apellido, edad, carrera, promedio, anioIngreso) |
| `ExcelReader` | Lee el .xlsx con Apache POI y crea objetos `Alumno` |
| `ComparadoresAlumno` | Comparators: carnet (asc), apellido (asc), promedio (desc) |
| `Ordenamiento` | Selection Sort manual que recibe lista + `Comparator<Alumno>` |
| `GestionAlumnos` | Administra el `ArrayList` y la visualización |
| `Main` | Menú principal |

## Ejecución
1. Clonar el repositorio y ubicarse en la carpeta del proyecto (donde está `pom.xml`).
2. Verificar que `alumnos.xlsx` esté en la raíz del proyecto (primera fila = encabezados:
   `carnet, nombre, apellido, edad, carrera, promedio, anioIngreso`).
3. Ejecutar:
   ```
   mvn compile exec:java
   ```
   En NetBeans: abrir el proyecto, clic derecho > **Run** (clase principal `edu.ufg.lab4.Main`).
4. En el menú elegir **1** (Enter usa `alumnos.xlsx`), luego **2, 3, 4 y 5**.

## Notas
- La fila de encabezados no se convierte en objeto; las filas vacías o inválidas se omiten con un aviso.
- No se usa `Collections.sort` ni `List.sort`: el ordenamiento es Selection Sort propio.
- Maryorie Lissbeth Villalta Flores implementó comparadores, implementó Selection Sort e implementó Main, menú, pruebas y documentación.
- Tatiana AbigaiL Ascencio Suriano implemenntó configuración de repositorio y GitHub Projects, implementó clase alumno y ExcelReader con Apache POI
