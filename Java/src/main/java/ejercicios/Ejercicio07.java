package ejercicios;

import java.util.Scanner;

// Números positivos
public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad = 0;
        double suma = 0;
        System.out.print("Número positivo (negativo para terminar): ");
        double numero = sc.nextDouble();
        while (numero >= 0) {
            if (numero > 0) {
                cantidad++;
                suma += numero;
            } else {
                System.out.println("El cero no es positivo.");
            }
            System.out.print("Otro número (negativo para terminar): ");
            numero = sc.nextDouble();
        }
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Suma total: " + suma);
        sc.close();
    }
}
