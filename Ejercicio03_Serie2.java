import java.util.Scanner;
/**
 *Serie numérica 2: Realizar un programa Java que permita presentar en 
 * pantalla la siguiente secuencia: 5/10 10/12	15/1 20/16 25/18 30/20
 * @author Brithany Celi
 */
public class Ejercicio03_Serie2 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int numerador = 5;
        int denominador = 10;
        for (int contCiclo = 1; contCiclo <= 6; contCiclo++) {
             System.out.println(numerador + "/" + denominador);
                   numerador += 5;
                   denominador += 2;
    }
 }
}   
  

