
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *Una empresa de comercialización de computadoras realiza el proceso 
 * de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar 
* los siguiente datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:
Cliente tipo 1, compra computadora con precio $100
 * @author Brithany Celi
 */
public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String reporte = "Factura de compras";
        String nombre;
        double costo, descuento, total;
        int tipo;
        for (int i = 1; i <= 7; i++) {
            System.out.print("Nombre del cliente: ");
            nombre = sc.nextLine();
            System.out.print("Costo de la computadora: ");
            costo = Double.parseDouble(sc.nextLine());
            System.out.print("Tipo de cliente: ");
            tipo = Integer.parseInt(sc.nextLine());
            descuento = 0;
            if (tipo == 1) {
                descuento = costo * 0.10;
            } else if (tipo == 2) {
                descuento = costo * 0.20;
            }
            total = costo - descuento;
            reporte = reporte + i + ". Cliente tipo " + tipo + ", compra computadora con precio $" + costo + " - descuento $" + descuento + " - total a pagar $" + total + "\n";
        }
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Nombre del cliente: Maria J 
Costo de la computadora: 1300
Tipo de cliente: 1
Nombre del cliente: Juan M
Costo de la computadora: 1788
Tipo de cliente: 2
Nombre del cliente: Sonia O
Costo de la computadora: 120
Tipo de cliente: 
 */