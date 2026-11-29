import java.util.Scanner;
import java.util.Random;
/**
 *Dada la dinámica de juego computacional, programar una solución que genere 
 * un número entero aleatorio entre 1-N, y solicite al usuario lo adivine; dé 
 * pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar,
 * muestre el mensaje "GAME OVER".
 * @author Brithany Celi
 */
public class Ejercicio01_AdivinaNúmero {
public static void main(String[] args) {
Scanner tcl = new Scanner(System.in);
Random ale = new Random();
int numAle = ale.nextInt (21);
int numAdv = 0, intentos= 1 ; 
System.out.println("Pienso en 1Num (0-21), adivina : ");
while(intentos <=3){
    intentos++; 
    numAdv = tcl.nextInt();
    if (numAdv == numAle)
        System.out.println("BIEN, ADIVINASTE");
    else 
        if (numAle > numAdv)
        System.out.println("MAL, es mayor !!!!");
        else 
            System.out.println("MAL, es menor !!!!");      
intentos++;
        }
        if (numAdv != numAle)
            System.out.println("GAME OVER");
}
}
/***
 * EVIDENCIA DEL RUN:
 * Pienso en 1Num, adivina : 
1
BIEN, ADIVINASTE
Pienso en 1Num, adivina : 
3
MAL, no es ese !!!!
Pienso en 1Num, adivina : 
run:
Pienso en 1Num (0-21), adivina : 
10
MAL, es mayor !!!!
5
MAL, es mayor !!!!
20
BIEN, ADIVINASTE
 */