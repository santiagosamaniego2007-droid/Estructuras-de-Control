/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Carrera: ");
        String carrera = sc.nextLine();
        System.out.print("Estatura (m): ");
        double estatura = sc.nextDouble();
        System.out.println("Nombre: " + nombre + "\nEdad: " + edad + "\nCarrera: " + carrera + "\nEstatura: " + estatura);
        sc.close();
    }
}
