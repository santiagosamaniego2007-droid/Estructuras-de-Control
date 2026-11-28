package ejercicios;

import java.util.Scanner;

// Mayor de edad
public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }
        sc.close();
    }
}
