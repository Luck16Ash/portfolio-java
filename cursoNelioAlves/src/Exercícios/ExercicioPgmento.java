package Exercícios;
import java.util.Scanner;
public class ExercicioPgmento {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Olá, digite o código do produto que comprará: " + "\n");
        int cod = teclado.nextInt(); // como não declarei a variável "cod" antes, tenho que colocar o tipo antes de declará-la

        System.out.println("Digite o valor do produto: "+ "\n");
        double prod = teclado.nextDouble();

        System.out.println("Digite a quantidade de produtos que você comprará: " + "\n");
        int qtde = teclado.nextInt();
    

        // OUTRO PRODUTO


        System.out.println("Olá, digite o código do produto que comprará: " + "\n");
        int cod2 = teclado.nextInt(); // como não declarei a variável "cod" antes, tenho que colocar o tipo antes de declará-la

        System.out.println("Digite o valor do produto: "+ "\n");
        double prod2 = teclado.nextDouble();

        System.out.println("Digite a quantidade de produtos que você comprará: " + "\n");
        int qtde2 = teclado.nextInt();
    

        // TOTAL A PAGAR
        double total = (prod * qtde) + (prod2 * qtde2);

        System.out.printf("%n Total a pagar: %.2f" , total);
    }
}
