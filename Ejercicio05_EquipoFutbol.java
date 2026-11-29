
import java.util.Scanner;

/**
 *Generar una solución que permita ingresar jugadores de fútbol; por cada
 * jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
 * @author Brithany Celi
 */
public class Ejercicio05_EquipoFutbol {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String reporte = "Listado de Jugadores\n";
        String nombre, posicion, respuesta;
        int contador = 0;
        int edad, suma_edades = 0;
        double estatura, suma_estaturas = 0;
        do {
            System.out.print("Nombre: ");
            nombre = sc.nextLine();
            System.out.print("Posicion: ");
            posicion = sc.nextLine();
            System.out.print("Edad: ");
            edad = Integer.parseInt(sc.nextLine());
            System.out.print("Estatura: ");
            estatura = Double.parseDouble(sc.nextLine());
            contador = contador + 1;
            suma_edades = suma_edades + edad;
            suma_estaturas = suma_estaturas + estatura;
            reporte = reporte + contador + ". " + nombre + " -" + posicion + "-, edad " + edad + ", estatura " + estatura + "\n";
            System.out.print("¿Otro jugador? (s/n): ");
            respuesta = sc.nextLine();
        } while (respuesta.equals("s"));
        reporte = reporte + "Promedio de edades: " + (suma_edades / (double) contador) + "\n";
        reporte = reporte + "Promedio de estaturas: " + (suma_estaturas / contador) + "\n";
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Nombre: Alex Torres
Posicion: Arquero
Edad: 26
Estatura: 178
�Otro jugador? (s/n): Juan Velez
Listado de Jugadores
1. Alex Torres -Arquero-, edad 26, estatura 178.0
Promedio de edades: 26.0
Promedio de estaturas: 178.0
BUILD SUCCESSFUL (total time: 1 minute 6 seconds)
 */