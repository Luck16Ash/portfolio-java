import java.util.Scanner;
public class Main {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){
        while(true){
            System.out.println("\n1-Somar 2-Subtrair 3-Multiplicar 4-Dividir 5-Potência 0-Sair");
            int op=readInt("Opção: ");if(op==0)return;
            if(op==5){double a=readD("Base: "),b=readD("Expoente: ");System.out.println(Math.pow(a,b));continue;}
            double a=readD("Primeiro número: "),b=readD("Segundo número: ");
            switch(op){case 1->System.out.println(a+b);case 2->System.out.println(a-b);case 3->System.out.println(a*b);case 4->{if(b==0)System.out.println("Divisão por zero.");else System.out.printf("Quociente: %.2f | Resto: %.2f%n",a/b,a%b);}default->System.out.println("Opção inválida.");}
        }
    }
    static int readInt(String p){System.out.print(p);return Integer.parseInt(sc.nextLine());}
    static double readD(String p){System.out.print(p);return Double.parseDouble(sc.nextLine().replace(',','.'));}
}
