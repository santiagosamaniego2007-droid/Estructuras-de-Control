/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long suma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Numero " + i + ": ");
            int numero = sc.nextInt();
            suma += numero;
        }
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + (suma / 10.0));
        sc.close();
    }
}
