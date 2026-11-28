/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero entero: ");
        int numero = sc.nextInt();
        for (int i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + ((long) numero * i));
        }
        sc.close();
    }
}
