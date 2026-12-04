package Exercícios;
import java.util.Locale;

/**
 * AULA 01 - Tipos primitivos e formas de impressão
 *
 * Conceitos:
 * - Tipos primitivos: byte, short, int, long, double
 * - System.out.println() x System.out.printf()
 * - Concatenação de String com "+"
 * - Locale (formatação regional de números decimais)
 */
public class Aula01_TiposPrimitivosEImpressao {
    public static void main(String[] args) {

        byte idade = 14;
        short medida2 = 124;
        int medida3 = 56789;
        long medida4 = 6789123;
        double medida5 = 1234.678111;

        System.out.println("Hello, World!");

        // printf exige um especificador de formato entre aspas:
        // %d -> inteiro | %f -> decimal (ex: %.2f arredonda para 2 casas)
        // %s -> String/char | %n -> quebra de linha (só funciona no printf)
        // \n quebra linha apenas no println
        System.out.printf("%f%n", medida5);

        System.out.println("Você tem " + idade + " anos"); // concatenação no println
        System.out.printf("Total da medida: %d metros %n", medida2); // concatenação no printf

        // Por padrão, printf usa a configuração regional do sistema (aqui, PT-BR -> vírgula decimal).
        // Locale.setDefault(Locale.US) troca o separador decimal de "," para "."
        System.out.println("\n--- Mesmo valor, formatações diferentes ---");
        System.out.printf("Medida com 8 casas decimais (PT-BR): %.8f %n", medida3 / 3.0);
        System.out.printf("Medida com 3 casas decimais (PT-BR): %.3f %n", medida3 / 3.0);

        Locale.setDefault(Locale.US);
        System.out.printf("Medida com 3 casas decimais (US, separador '.'): %.3f %n", medida3 / 3.0);

        System.out.println("\nlong medida4 = " + medida4);

        /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
        */

    }
}
