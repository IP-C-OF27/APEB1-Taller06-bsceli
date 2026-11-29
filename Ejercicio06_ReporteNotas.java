import java.util.Scanner;
/**
 * Generar un programa Java que permita ingresar 4 estudiantes; por cada uno
 * de ellos ingresar el nombre del estudiante, el promedio de ciclo. Presentar
 * el siguiente reporte
 * @author Brithany Celi
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String reporte = "Reporte de Notas\n";
        String nombre;
        double promedio, suma_promedios = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Nombre del estudiante: ");
            nombre = sc.nextLine();
            System.out.print("Promedio de ciclo: ");
            promedio = Double.parseDouble(sc.nextLine());
            suma_promedios = suma_promedios + promedio;
            reporte = reporte + i + ". " + nombre + " - promedio: " + promedio + "\n";
        }
        reporte = reporte + "Promedio general: " + (suma_promedios / 4) + "\n";
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Nombre del estudiante: Alex Torres
Promedio de ciclo: 8
Nombre del estudiante: Ana Juarez
Promedio de ciclo: 7
Nombre del estudiante: Juan Perez
Promedio de ciclo: 9
Nombre del estudiante: Maria Mendez 
Promedio de ciclo: 8
Reporte de Notas
1. Alex Torres - promedio: 8.0
2. Ana Juarez - promedio: 7.0
3. Juan Perez - promedio: 9.0
4. Maria Mendez  - promedio: 8.0
Promedio general: 8.0
BUILD SUCCESSFUL (total time: 1 minute 19 seconds)
 */
