import java.util.Scanner;
public class Main {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        while(true) {
            System.out.println("\n1-Tabuada  2-IMC  3-Pares/ímpares decrescentes  4-Divisibilidade  0-Sair");
            int op=readInt("Opção: ");
            if(op==0) break;
            switch(op) {
                case 1 -> { int n=readInt("Número: "); for(int i=1;i<=10;i++) System.out.printf("%d x %d = %d%n",n,i,n*i); }
                case 2 -> {
                    double h=readDouble("Altura (m): "), p=readDouble("Peso (kg): ");
                    if(h<=0 || p<=0){System.out.println("Valores devem ser positivos."); break;}
                    double imc=p/(h*h);
                    String faixa= imc<=18.5?"Abaixo do peso":imc<25?"Peso ideal":imc<30?"Levemente acima do peso":imc<35?"Obesidade Grau I":imc<40?"Obesidade Grau II (Severa)":"Obesidade III (Mórbida)";
                    System.out.printf("IMC: %.2f — %s%n",imc,faixa);
                }
                case 3 -> {
                    int a=readInt("Primeiro número: "), b=readInt("Segundo número (maior): ");
                    if(b<a){System.out.println("O segundo deve ser maior.");break;}
                    System.out.print("Pares ou ímpares (P/I): "); String tipo=sc.nextLine().trim().toUpperCase();
                    for(int n=b;n>=a;n--) if((tipo.equals("P")&&n%2==0)||(tipo.equals("I")&&n%2!=0)) System.out.print(n+" ");
                    System.out.println();
                }
                case 4 -> {
                    int base=readInt("Número inicial: ");
                    if(base==0){System.out.println("O número inicial não pode ser zero.");break;}
                    while(true){int n=readInt("Informe outro número (menor que o inicial será ignorado): ");
                        if(n<base){System.out.println("Ignorado.");continue;}
                        if(n%base!=0){System.out.println("Resto diferente de zero. Encerrando.");break;}
                        System.out.println(n+" é divisível por "+base);
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
    static int readInt(String p){System.out.print(p);return Integer.parseInt(sc.nextLine());}
    static double readDouble(String p){System.out.print(p);return Double.parseDouble(sc.nextLine().replace(',','.'));}
}
