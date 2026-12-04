package Exercícios;
import java.util.Scanner;

/**
 * AULA 02 - Entrada de dados com Scanner
 *
 * Conceitos:
 * - sc.nextLine() para String, sc.nextInt() para int, sc.next().charAt(0) para char
 * - Armadilha clássica: nextInt() não consome o "\n" do ENTER, então um nextLine()
 *   logo depois retorna string vazia. (Aqui não ocorre pois a ordem é nextLine -> nextInt -> next)
 * - sc.next armazena qualquer dado
 */
public class Aula02_EntradaDeDados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual o seu nome?");
        String nome = sc.nextLine();

        System.out.println("Olá! " + nome + "\nQuantos anos você tem?");
        int idade = sc.nextInt();

        System.out.println(nome + " você é menino ou menina? (M ou F)");
        char genero = sc.next().charAt(0);

        System.out.println("Nossa! " + nome + ", você tem " + idade + " anos");
        System.out.println("Seu gênero: " + genero);

        sc.close(); // boa prática: fechar o Scanner ao terminar de usá-lo

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
