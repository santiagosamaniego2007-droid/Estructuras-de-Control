/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String clave;
        do {
            System.out.print("Contrasenia: ");
            clave = sc.nextLine();
        } while (!clave.equals("java2026"));
        System.out.println("Acceso concedido.");
        sc.close();
    }
}
