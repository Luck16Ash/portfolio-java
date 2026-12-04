package Exercícios;
/**
 * AULA 03 - Funções matemáticas e operadores comparativos
 *
 * No arquivo original esses tópicos eram só comentários (sem código executável).
 * Aqui viraram demonstrações reais para fixar o conteúdo.
 *
 * Funções matemáticas (classe Math):
 * - Math.sqrt(x)   -> raiz quadrada de x
 * - Math.pow(b, E) -> b elevado a E
 * - Math.abs(x)    -> valor absoluto (sempre positivo)
 *
 * Operadores comparativos:
 * >  (maior)      <  (menor)
 * >= (maior/igual) <= (menor/igual)
 * == (igual)      != (diferente)
 * && (E)     || (Ou)     ! (NÃO)
 */
public class Aula03_FuncoesMatematicasEComparadores {
    public static void main(String[] args) {

        double x = 81.0;
        System.out.printf("Math.sqrt(%.1f) = %.2f%n", x, Math.sqrt(x));
        System.out.printf("Math.pow(2, 10) = %.1f%n", Math.pow(2, 10));
        System.out.printf("Math.abs(-15) = %.1f%n", Math.abs(-15.0));

        int a = 10, b = 20;
        System.out.println("\n--- Comparações entre a=10 e b=20 ---");
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= 10: " + (a >= 10));
        System.out.println("a <= 5 : " + (a <= 5));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

    /*COMO EXECUTAR:
        javac NomeDaClasse.java
        java NomeDaClasse
    */

    }
}
