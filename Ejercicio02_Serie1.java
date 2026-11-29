import java.util.Scanner;
/**
 *Realizar un programa Java que permita presentar en pantalla la siguiente 
 * secuencia:1/10 2/11 3/12 4/13 5/14 6/15
 * @author Brithany Celi 
 */
public class Ejercicio02_Serie1 {
    public static void main(String[] args) {
        int contCiclo = 1; int numerador = 1, denominador = 10;
         do {
            System.out.println(numerador + "/" + denominador);
             int contCiclo = 0;
            contCiclo++;
        } while (contCiclo <= 6);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */

