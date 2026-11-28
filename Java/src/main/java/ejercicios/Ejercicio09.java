package ejercicios;

import java.util.Scanner;

// Tabla de multiplicar
public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número entero: ");
        int numero = sc.nextInt();
        for (int i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + ((long) numero * i));
        }
        sc.close();
    }
}
