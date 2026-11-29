/**
 *Generar e imprimir la siguiente serie y su sumatoria:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Brithany Celi
 */
public class Ejercicio08_SerieNumerica3 {
    public static void main(String[] args) {
        String serie = "";
        double sumatoria = 0;
        double termino;
        for (int i = 1; i <= 10; i++) {
            termino = 1.0 / i;
            if (i % 2 == 1) {
                sumatoria = sumatoria - termino;
                serie = serie + "-(1/" + i + ")";
            } else {
                sumatoria = sumatoria + termino;
                serie = serie + "+(1/" + i + ")";
            }
        }
        System.out.println(serie);
        System.out.println("Sumatoria: " + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
-(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
Sumatoria: -0.6456349206349207
BUILD SUCCESSFUL (total time: 0 seconds)
 */