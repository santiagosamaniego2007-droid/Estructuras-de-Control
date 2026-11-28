package ejercicios;

import java.util.Scanner;

// Suma y promedio
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long suma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int numero = sc.nextInt();
            suma += numero;
        }
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + (suma / 10.0));
        sc.close();
    }
}
