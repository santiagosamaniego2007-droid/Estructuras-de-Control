package ejercicios;

import java.util.Scanner;

// Aprobado o reprobado
public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota: ");
        double nota = sc.nextDouble();
        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
        sc.close();
    }
}
