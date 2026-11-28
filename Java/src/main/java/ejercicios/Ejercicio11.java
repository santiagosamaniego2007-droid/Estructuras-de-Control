package ejercicios;

import java.util.Scanner;

// Mayor y menor
public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número 1: ");
        double mayor = sc.nextDouble();
        double menor = mayor;
        for (int i = 2; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            double numero = sc.nextDouble();
            if (numero > mayor) mayor = numero;
            if (numero < menor) menor = numero;
        }
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        sc.close();
    }
}
