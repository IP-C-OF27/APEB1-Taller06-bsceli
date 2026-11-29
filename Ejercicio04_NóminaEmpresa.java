import java.util.Scanner;
/**
 *Realizar un programa Java que permita pedir por teclado el nombre de 5 
 empleados. Por cada empleado se debe solicitar el nombre, numero de días 
 trabajados y costo del día trabajo. Calcular el valor a cancelar por la 
 empresa para cada empleado. Presentar un reporte como el siguiente:
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10	$2.5	$25
Nombre 2	11	$2	$22
Nombre 3	9	$3	$27
Nombre 4	5	$4	$20
Nombre 5	12	$2	$24
 * @author Brithany Celi
 */
public class Ejercicio04_NóminaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        int dias;
        double costoDia;
        double cantidadCancelar;

        System.out.println(" NOMINA EMPRESA ");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Empleado " + i);
            System.out.print("Ingrese el nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el numero de dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Ingrese el costo del dia: ");
            costoDia = tcl.nextDouble();
            cantidadCancelar = dias * costoDia;
            System.out.println("Cantidad a cancelar: $" + cantidadCancelar);
            tcl.nextLine();
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
 NOMINA EMPRESA 
Empleado 1
Ingrese el nombre: Juan
Ingrese el numero de dias trabajados: 17
Ingrese el costo del dia: 20
Cantidad a cancelar: $340.0
Empleado 2
Ingrese el nombre: Luis
Ingrese el numero de dias trabajados: 28
Ingrese el costo del dia: 20
Cantidad a cancelar: $560.0
Empleado 3
Ingrese el nombre: 
 */

