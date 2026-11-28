package ejercicios;

import java.util.Scanner;

// Clasificación de calificación
public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Calificación entre 0 y 10: ");
        double nota = sc.nextDouble();
        if (nota < 0 || nota > 10) {
            System.out.println("Calificación inválida");
        } else if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 8) {
            System.out.println("Muy Bueno");
        } else if (nota >= 7) {
            System.out.println("Bueno");
        } else if (nota >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
        sc.close();
    }
}
