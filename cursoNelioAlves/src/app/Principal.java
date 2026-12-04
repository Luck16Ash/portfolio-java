package app;
import java.util.Scanner;

import app.formas.Triangulo;

public class Principal{
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Triangulo x, y;

        x = new Triangulo();
        y = new Triangulo();
        
        System.out.println("Digite as medidas do triângulo X: ");

        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();
    
        System.out.println("Digite as medidas do triângulo Y: ");

        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areaX = x.Area();
        double areaY = y.Area();
        sc.close();
    }
}
