package Exercícios;
import java.util.Scanner;

/**
 * AULA 06 - Exercício: diferença entre produtos de números
 * Fórmula: (num1 * num2) - (num3 * num4)
 */
public class Aula06_ExercicioDiferenca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número");
        int numero1 = sc.nextInt();

        System.out.println("Digite outro número");
        int numero2 = sc.nextInt();

        System.out.println("Digite um número diferente");
        int numero3 = sc.nextInt();

        System.out.println("Digite mais um número");
        int numero4 = sc.nextInt();

        double diferenca = (numero1 * numero2) - (numero3 * numero4);

        System.out.println("Números digitados: \n" + numero1 + "\n" + numero2 + "\n" + numero3 + "\n" + numero4);
        System.out.println("Diferença dos números digitados: " + diferenca);

        sc.close();

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
