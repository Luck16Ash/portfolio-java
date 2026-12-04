package Exercícios;
import java.util.Scanner;

public class Geometria {
    public static void main(String[] args) {
        double pi = 3.14159;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A: ");
        double A = sc.nextDouble();

        System.out.println("Digite o valor de B: ");
        double B = sc.nextDouble();

        System.out.println("Digite o valor de C: ");
        double C = sc.nextDouble();

        double aTRretangulo = (A * C) / 2;
        System.out.println("Área do Triângulo: " + aTRretangulo);

        double aCirculo = pi * Math.pow(C, 2);
        System.out.println("Área do círculo: " + aCirculo);

        double aTrapezio = (A + B) * C / 2;
        System.out.println("Área do trapézio: " + aTrapezio);

        double aQuadrado = Math.pow(B, 2);
        System.out.println("Área do quadrado: " + aQuadrado);
        
        double aRetangulo = (A * B);
        System.out.println("Área do retângulo: " + aRetangulo);


    }
}
