package Exercícios;
import java.util.Scanner;

/**
 * AULA 04 - Exercício: soma de dois números
 */
public class Aula04_ExercicioSoma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número");
        int numero1 = sc.nextInt();

        System.out.println("Digite outro número");
        int numero2 = sc.nextInt();

        int soma = numero1 + numero2;
        System.out.println("Soma dos números informados: " + soma);

        sc.close();

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
