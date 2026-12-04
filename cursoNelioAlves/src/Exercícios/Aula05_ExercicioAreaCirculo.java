package Exercícios;
import java.util.Scanner;

/**
 * AULA 05 - Exercício: área do círculo (A = pi * r^2)
 */
public class Aula05_ExercicioAreaCirculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double PI = 3.14159; // final faz a variável ser imutável

        System.out.println("Informe o raio do círculo: ");
        double raio = sc.nextDouble();

        double area = Math.pow(raio, 2) * PI;
        System.out.printf("Área total do círculo: %.4f%n", area);

        sc.close();

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
