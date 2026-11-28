package ejercicios;

import java.util.Scanner;

// Operaciones aritméticas
public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primer entero: ");
        int a = sc.nextInt();
        System.out.print("Segundo entero: ");
        int b = sc.nextInt();
        System.out.println("Suma: " + ((long) a + b));
        System.out.println("Resta: " + ((long) a - b));
        System.out.println("Multiplicación: " + ((long) a * b));
        if (b != 0) {
            System.out.println("División: " + ((double) a / b));
            System.out.println("Residuo: " + (a % b));
        } else {
            System.out.println("División y residuo no definidos para divisor cero.");
        }
        sc.close();
    }
}
