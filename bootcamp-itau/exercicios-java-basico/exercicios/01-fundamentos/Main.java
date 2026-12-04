import java.time.Year;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("1 - Saudação e idade\n2 - Área do quadrado\n3 - Área do retângulo\n4 - Diferença de idade");
        switch (lerInt("Escolha: ")) {
            case 1 -> {
                System.out.print("Nome: "); String nome = sc.nextLine();
                int nascimento = lerInt("Ano de nascimento: ");
                System.out.printf("Olá %s, você tem aproximadamente %d anos.%n", nome, Year.now().getValue()-nascimento);
            }
            case 2 -> { double lado=lerDouble("Lado: "); System.out.println("Área: "+(lado*lado)); }
            case 3 -> { double b=lerDouble("Base: "), h=lerDouble("Altura: "); System.out.println("Área: "+(b*h)); }
            case 4 -> {
                System.out.print("Nome da primeira pessoa: "); String n1=sc.nextLine();
                int i1=lerInt("Idade: ");
                System.out.print("Nome da segunda pessoa: "); String n2=sc.nextLine();
                int i2=lerInt("Idade: ");
                System.out.printf("Diferença entre %s e %s: %d ano(s).%n", n1,n2,Math.abs(i1-i2));
            }
            default -> System.out.println("Opção inválida.");
        }
    }
    static int lerInt(String p){ System.out.print(p); return Integer.parseInt(sc.nextLine()); }
    static double lerDouble(String p){ System.out.print(p); return Double.parseDouble(sc.nextLine().replace(',','.')); }
}
