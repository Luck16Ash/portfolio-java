package Exercícios;
import java.util.Scanner;

/**
 * AULA 07 - Exercício: cálculo de salário (horas trabalhadas x valor/hora)
 */
public class Aula07_ExercicioSalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Funcionário, qual o seu número?");
        int numeroFuncionario = sc.nextInt();

        System.out.println("Funcionário, quanto tempo trabalhou, em horas?");
        int horas = sc.nextInt();

        System.out.println("Funcionário, quanto ganha por hora?");
        double valorHora = sc.nextDouble();

        double salario = valorHora * horas;

        System.out.println("\nSua identificação: " + numeroFuncionario);
        System.out.printf("Seu salário: %.2f%n", salario);

        sc.close();

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
